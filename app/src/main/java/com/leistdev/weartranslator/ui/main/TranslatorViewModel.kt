package com.leistdev.weartranslator.ui.main

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.leistdev.weartranslator.data.HapticEvent
import com.leistdev.weartranslator.data.HapticFeedback
import com.leistdev.weartranslator.data.HistoryCodec
import com.leistdev.weartranslator.data.HistoryRepository
import com.leistdev.weartranslator.data.LanguageCatalog
import com.leistdev.weartranslator.data.LanguageDetector
import com.leistdev.weartranslator.data.SettingsRepository
import com.leistdev.weartranslator.data.TextSpeaker
import com.leistdev.weartranslator.data.TranslationEngine
import com.leistdev.weartranslator.data.TranslationModels
import com.leistdev.weartranslator.data.TranslationOutcome
import com.leistdev.weartranslator.model.AppError
import com.leistdev.weartranslator.model.AppSettings
import com.leistdev.weartranslator.model.HapticStrength
import com.leistdev.weartranslator.model.HistoryEntry
import com.leistdev.weartranslator.model.Language
import com.leistdev.weartranslator.model.SpeakButtonMode
import com.leistdev.weartranslator.model.UiLanguage
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class TranslatorViewModel(
    private val settingsRepository: SettingsRepository,
    private val historyRepository: HistoryRepository,
    private val translationEngine: TranslationEngine,
    private val textSpeaker: TextSpeaker,
    private val translationModels: TranslationModels,
    private val languageDetector: LanguageDetector,
    private val hapticFeedback: HapticFeedback,
) : ViewModel() {

    private val _uiState = MutableStateFlow(TranslatorUiState())
    val uiState: StateFlow<TranslatorUiState> = _uiState.asStateFlow()

    private var translationJob: Job? = null
    private var speechJob: Job? = null
    private var modelsJob: Job? = null
    private var dialogueJob: Job? = null

    init {
        viewModelScope.launch {
            settingsRepository.settings.collect { settings ->
                val clean = settings.sanitized()
                val source =
                    if (clean.sourceLanguageCode == LanguageCatalog.AUTO_DETECT_CODE) {
                        LanguageCatalog.autoDetectLanguage
                    } else {
                        LanguageCatalog.byCode(clean.sourceLanguageCode)
                            ?: LanguageCatalog.defaultSource
                    }
                val target = LanguageCatalog.byCode(clean.targetLanguageCode) ?: LanguageCatalog.defaultTarget
                _uiState.update { state ->
                    state.copy(
                        sourceLanguage = source,
                        targetLanguage = target,
                        voiceButtonEnabled = clean.voiceButtonEnabled,
                        dialogueButtonEnabled = clean.dialogueButtonEnabled,
                        hapticsEnabled = clean.hapticsEnabled,
                        hapticStrength = clean.hapticStrength,
                        autoTranslateAfterVoice = clean.autoTranslateAfterVoice,
                        speakButtonMode = clean.speakButtonMode,
                        uiLanguage = clean.uiLanguage,
                        recentLanguageCodes = clean.recentLanguageCodes,
                        favoriteLanguageCodes = clean.favoriteLanguageCodes,
                    )
                }
            }
        }
        viewModelScope.launch {
            historyRepository.history.collect { entries ->
                _uiState.update { state -> state.copy(history = entries) }
            }
        }
        viewModelScope.launch {
            textSpeaker.isSpeaking.collect { speaking ->
                if (!speaking) {
                    _uiState.update { state ->
                        val clearMain = state.speakingTarget != null
                        val clearDialogue = state.dialogue.speaking
                        if (clearMain || clearDialogue) {
                            state.copy(
                                speakingTarget =
                                    if (clearMain) null else state.speakingTarget,
                                dialogue =
                                    if (clearDialogue) {
                                        state.dialogue.copy(speaking = false)
                                    } else {
                                        state.dialogue
                                    },
                            )
                        } else {
                            state
                        }
                    }
                }
            }
        }
    }

    fun onInputTextChange(text: String) {
        if (text == _uiState.value.inputText) return
        cancelTranslation()
        clearSpeech()
        _uiState.update { state ->
            state.copy(inputText = text, translationState = TranslationState.Idle)
        }
    }

    fun onClearInput() {
        cancelTranslation()
        clearSpeech()
        haptic()
        _uiState.update { state ->
            state.copy(inputText = "", translationState = TranslationState.Idle)
        }
    }

    fun onLanguageSelected(forSource: Boolean, language: Language) {
        val current = _uiState.value
        if (forSource && language.code == LanguageCatalog.AUTO_DETECT_CODE) {
            val pairChanged = current.sourceLanguage.code != LanguageCatalog.AUTO_DETECT_CODE
            if (pairChanged) {
                cancelTranslation()
                clearSpeech()
            }
            _uiState.update { state ->
                state.copy(
                    sourceLanguage = LanguageCatalog.autoDetectLanguage,
                    translationState =
                        if (pairChanged) TranslationState.Idle else state.translationState,
                )
            }
            haptic()
            if (pairChanged) {
                persistLanguages(LanguageCatalog.AUTO_DETECT_CODE, current.targetLanguage.code)
            }
            return
        }
        val newSource: Language
        val newTarget: Language
        if (forSource) {
            if (language.code == current.targetLanguage.code) {
                if (current.sourceLanguage.code == LanguageCatalog.AUTO_DETECT_CODE) {
                    newSource = language
                    newTarget = defaultPartnerFor(language.code)
                } else {
                    newSource = current.targetLanguage
                    newTarget = current.sourceLanguage
                }
            } else {
                newSource = language
                newTarget = current.targetLanguage
            }
        } else {
            if (language.code == current.sourceLanguage.code) {
                newSource = current.targetLanguage
                newTarget = current.sourceLanguage
            } else {
                newSource = current.sourceLanguage
                newTarget = language
            }
        }
        val pairChanged =
            newSource.code != current.sourceLanguage.code ||
                newTarget.code != current.targetLanguage.code
        if (pairChanged) {
            cancelTranslation()
            clearSpeech()
        }
        val newRecent =
            (listOf(language.code) + current.recentLanguageCodes.filterNot { it == language.code })
                .take(AppSettings.MAX_RECENT_LANGUAGES)
        _uiState.update { state ->
            state.copy(
                sourceLanguage = newSource,
                targetLanguage = newTarget,
                translationState = if (pairChanged) TranslationState.Idle else state.translationState,
                recentLanguageCodes = newRecent,
            )
        }
        haptic()
        if (pairChanged) {
            persistLanguages(newSource.code, newTarget.code)
        }
        persistRecentLanguages(newRecent)
    }

    fun onSwapLanguages() {
        val current = _uiState.value
        if (current.dialogue.isBusy) return
        val success = current.translationState as? TranslationState.Success
        cancelTranslation()
        clearSpeech()
        haptic()
        val newInput = success?.translatedText ?: current.inputText
        val newSource = current.targetLanguage
        val newTarget =
            if (current.sourceLanguage.code == LanguageCatalog.AUTO_DETECT_CODE) {
                val detected =
                    current.lastDetectedSourceCode?.let { LanguageCatalog.byCode(it) }
                        ?: LanguageCatalog.defaultSource
                if (detected.code == newSource.code) defaultPartnerFor(newSource.code)
                else detected
            } else {
                current.sourceLanguage
            }
        _uiState.update { state ->
            state.copy(
                sourceLanguage = newSource,
                targetLanguage = newTarget,
                inputText = newInput,
                translationState = TranslationState.Idle,
            )
        }
        persistLanguages(newSource.code, newTarget.code)
    }

    fun onToggleFavorite(language: Language) {
        val current = _uiState.value.favoriteLanguageCodes
        val newFavorites =
            if (language.code in current) {
                current.filterNot { it == language.code }
            } else {
                current + language.code
            }
        haptic()
        _uiState.update { state -> state.copy(favoriteLanguageCodes = newFavorites) }
        viewModelScope.launch { settingsRepository.setFavoriteLanguageCodes(newFavorites) }
    }

    fun onHistoryEntrySelected(entry: HistoryEntry) {
        val source = LanguageCatalog.byCode(entry.sourceLanguageCode) ?: return
        val target = LanguageCatalog.byCode(entry.targetLanguageCode) ?: return
        cancelTranslation()
        clearSpeech()
        haptic()
        _uiState.update { state ->
            state.copy(
                sourceLanguage = source,
                targetLanguage = target,
                inputText = entry.sourceText,
                translationState = TranslationState.Success(entry.translatedText),
                resultScrollRequest = state.resultScrollRequest + 1,
            )
        }
        persistLanguages(source.code, target.code)
    }

    fun onClearHistory() {
        haptic()
        viewModelScope.launch { historyRepository.clear() }
    }

    fun onToggleHistoryFavorite(entry: HistoryEntry) {
        val newFavorite = !entry.favorite
        haptic()
        _uiState.update { state ->
            state.copy(history = HistoryCodec.setFavorite(state.history, entry, newFavorite))
        }
        viewModelScope.launch { historyRepository.setFavorite(entry, newFavorite) }
    }

    fun onToggleResultFavorite() {
        val state = _uiState.value
        val success = state.translationState as? TranslationState.Success ?: return
        val sourceCode = state.effectiveSourceCode ?: return
        val targetCode = state.targetLanguage.code
        haptic()
        val sourceText = state.inputText.trim()
        val existing =
            state.history.firstOrNull {
                it.sourceLanguageCode == sourceCode &&
                    it.targetLanguageCode == targetCode &&
                    it.sourceText == sourceText &&
                    it.translatedText == success.translatedText
            }
        if (existing != null) {
            onToggleHistoryFavorite(existing)
            return
        }
        val entry =
            HistoryEntry(
                createdAtMillis = System.currentTimeMillis(),
                sourceLanguageCode = sourceCode,
                targetLanguageCode = targetCode,
                sourceText = sourceText,
                translatedText = success.translatedText,
                favorite = true,
            )
        _uiState.update { current ->
            current.copy(history = HistoryCodec.addEntry(current.history, entry))
        }
        viewModelScope.launch { historyRepository.addEntry(entry) }
    }

    fun refreshDownloadedModels() {
        val models = _uiState.value.downloadedModels
        if (models.deletingAll || models.downloadingCode != null) return
        modelsJob?.cancel()
        _uiState.update { state ->
            state.copy(
                downloadedModels = state.downloadedModels.copy(loading = true, error = null),
            )
        }
        modelsJob =
            viewModelScope.launch {
                translationModels.downloadedLanguageCodes().fold(
                    onSuccess = { codes ->
                        val downloaded = LanguageCatalog.languages.filter { it.code in codes }
                        _uiState.update { state ->
                            state.copy(
                                downloadedModels =
                                    state.downloadedModels.copy(
                                        loading = false,
                                        loaded = true,
                                        languages = downloaded,
                                        error = null,
                                    ),
                            )
                        }
                    },
                    onFailure = {
                        _uiState.update { state ->
                            state.copy(
                                downloadedModels =
                                    state.downloadedModels.copy(
                                        loading = false,
                                        error = AppError.MODELS_LOAD_FAILED,
                                    ),
                            )
                        }
                    },
                )
            }
    }

    fun onDownloadModel(language: Language) {
        val models = _uiState.value.downloadedModels
        if (
            models.loading ||
                models.isBusy ||
                language.code == LanguageCatalog.ENGLISH_CODE ||
                models.languages.any { it.code == language.code }
        ) {
            return
        }
        _uiState.update { state ->
            state.copy(
                downloadedModels =
                    state.downloadedModels.copy(
                        downloadingCode = language.code,
                        error = null,
                    ),
            )
        }
        haptic()
        viewModelScope.launch {
            val downloaded = translationModels.downloadLanguageModel(language.code)
            _uiState.update { state ->
                val current = state.downloadedModels
                val updatedLanguages =
                    if (downloaded && current.languages.none { it.code == language.code }) {
                        LanguageCatalog.languages.filter { item ->
                            item.code == language.code ||
                                current.languages.any { it.code == item.code }
                        }
                    } else {
                        current.languages
                    }
                state.copy(
                    downloadedModels =
                        current.copy(
                            downloadingCode =
                                if (current.downloadingCode == language.code) null
                                else current.downloadingCode,
                            languages = updatedLanguages,
                            error = if (downloaded) null else AppError.MODEL_DOWNLOAD_FAILED,
                        ),
                )
            }
        }
    }

    fun onDeleteDownloadedModel(language: Language) {
        val models = _uiState.value.downloadedModels
        if (
            models.loading ||
                models.isBusy ||
                language.code in models.deletingCodes ||
                models.languages.none { it.code == language.code }
        ) {
            return
        }
        _uiState.update { state ->
            state.copy(
                downloadedModels =
                    state.downloadedModels.copy(
                        deletingCodes = state.downloadedModels.deletingCodes + language.code,
                        error = null,
                    ),
            )
        }
        haptic()
        viewModelScope.launch {
            val deleted = translationModels.deleteLanguageModel(language.code)
            _uiState.update { state ->
                val current = state.downloadedModels
                state.copy(
                    downloadedModels =
                        current.copy(
                            languages =
                                if (deleted) {
                                    current.languages.filterNot { it.code == language.code }
                                } else {
                                    current.languages
                                },
                            deletingCodes = current.deletingCodes - language.code,
                            error = if (deleted) null else AppError.MODEL_DELETE_FAILED,
                        ),
                )
            }
        }
    }

    fun onDeleteAllDownloadedModels() {
        val models = _uiState.value.downloadedModels
        if (models.loading || models.isBusy || models.languages.isEmpty()) return
        val languagesToDelete = models.languages
        _uiState.update { state ->
            state.copy(
                downloadedModels =
                    state.downloadedModels.copy(
                        deletingAll = true,
                        deletingCodes = emptySet(),
                        error = null,
                    ),
            )
        }
        haptic()
        viewModelScope.launch {
            val remaining = mutableListOf<Language>()
            var failed = false
            for (language in languagesToDelete) {
                val deleted = translationModels.deleteLanguageModel(language.code)
                if (!deleted) {
                    failed = true
                    remaining += language
                }
            }
            _uiState.update { state ->
                state.copy(
                    downloadedModels =
                        state.downloadedModels.copy(
                            deletingAll = false,
                            languages = remaining,
                            error = if (failed) AppError.MODEL_DELETE_FAILED else null,
                        ),
                )
            }
        }
    }

    fun onSpeakInput() {
        val current = _uiState.value
        if (current.speakingTarget == SpeakTarget.INPUT) {
            haptic()
            stopSpeaking()
            return
        }
        val text = current.inputText.trim()
        if (text.isEmpty()) return
        haptic()
        if (current.sourceLanguage.code == LanguageCatalog.AUTO_DETECT_CODE) {
            speakWithAutoDetect(text)
            return
        }
        speak(text = text, languageCode = current.sourceLanguage.code, target = SpeakTarget.INPUT)
    }

    fun onSpeakResult() {
        val current = _uiState.value
        if (current.speakingTarget == SpeakTarget.OUTPUT) {
            haptic()
            stopSpeaking()
            return
        }
        val translatedText =
            (current.translationState as? TranslationState.Success)?.translatedText?.trim()
        if (translatedText.isNullOrEmpty()) return
        haptic()
        speak(
            text = translatedText,
            languageCode = current.targetLanguage.code,
            target = SpeakTarget.OUTPUT,
        )
    }

    /** Stops any active utterance. Called by the UI when the app leaves the foreground. */
    fun stopSpeaking() {
        speechJob?.cancel()
        speechJob = null
        textSpeaker.stop()
        _uiState.update { state ->
            val clearMain = state.speakingTarget != null
            val clearDialogue = state.dialogue.speaking
            if (clearMain || clearDialogue) {
                state.copy(
                    speakingTarget = if (clearMain) null else state.speakingTarget,
                    dialogue =
                        if (clearDialogue) {
                            state.dialogue.copy(speaking = false)
                        } else {
                            state.dialogue
                        },
                )
            } else {
                state
            }
        }
    }

    /** Prepares the dialogue screen: cancels main work and resolves auto-detect to a real language. */
    fun onDialogueOpened() {
        cancelDialogue()
        cancelTranslation()
        stopSpeaking()
        clearSpeech()
        haptic()
        val current = _uiState.value
        var source = current.sourceLanguage
        var target = current.targetLanguage
        var pairChanged = false
        if (source.code == LanguageCatalog.AUTO_DETECT_CODE) {
            source =
                current.lastDetectedSourceCode?.let { LanguageCatalog.byCode(it) }
                    ?: LanguageCatalog.defaultSource
            if (target.code == source.code) {
                target = defaultPartnerFor(source.code)
            }
            pairChanged = true
        }
        _uiState.update { state ->
            state.copy(
                sourceLanguage = source,
                targetLanguage = target,
                translationState =
                    if (pairChanged || current.isBusy) TranslationState.Idle
                    else state.translationState,
                dialogue =
                    state.dialogue.copy(
                        busySide = null,
                        downloadingModel = false,
                        speaking = false,
                        error = null,
                        speechError = null,
                    ),
            )
        }
        if (pairChanged) {
            persistLanguages(source.code, target.code)
        }
    }

    fun onDialogueVoiceResult(side: DialogueSide, text: String?) {
        val current = _uiState.value
        if (text.isNullOrBlank()) {
            cancelDialogue()
            stopSpeaking()
            haptic(HapticEvent.ERROR)
            _uiState.update { state ->
                state.copy(
                    dialogue =
                        state.dialogue.copy(
                            busySide = null,
                            downloadingModel = false,
                            error = AppError.VOICE_NOT_RECOGNIZED,
                            speechError = null,
                            resultScrollRequest = state.dialogue.resultScrollRequest + 1,
                        ),
                )
            }
            return
        }
        val source =
            if (side == DialogueSide.SOURCE) current.sourceLanguage else current.targetLanguage
        val target =
            if (side == DialogueSide.SOURCE) current.targetLanguage else current.sourceLanguage
        if (
            source.code == LanguageCatalog.AUTO_DETECT_CODE ||
                target.code == LanguageCatalog.AUTO_DETECT_CODE
        ) {
            return
        }
        val trimmedText = text.trim()
        cancelDialogue()
        stopSpeaking()
        _uiState.update { state ->
            state.copy(
                dialogue =
                    state.dialogue.copy(
                        busySide = side,
                        downloadingModel = false,
                        error = null,
                        speechError = null,
                        sourceText = trimmedText,
                        translatedText = "",
                        translatedLanguageCode = null,
                        resultScrollRequest = state.dialogue.resultScrollRequest + 1,
                    ),
            )
        }
        dialogueJob =
            viewModelScope.launch {
                val outcome =
                    translationEngine.translate(
                        text = trimmedText,
                        sourceLanguageCode = source.code,
                        targetLanguageCode = target.code,
                        onDownloadingModel = {
                            _uiState.update { state ->
                                if (state.dialogue.busySide == side) {
                                    state.copy(
                                        dialogue = state.dialogue.copy(downloadingModel = true),
                                    )
                                } else {
                                    state
                                }
                            }
                        },
                    )
                if (_uiState.value.dialogue.busySide != side) return@launch
                when (outcome) {
                    is TranslationOutcome.Success -> {
                        haptic(HapticEvent.SUCCESS)
                        _uiState.update { state ->
                            state.copy(
                                dialogue =
                                    state.dialogue.copy(
                                        busySide = null,
                                        downloadingModel = false,
                                        translatedText = outcome.translatedText,
                                        translatedLanguageCode = target.code,
                                        error = null,
                                        speechError = null,
                                        resultScrollRequest = state.dialogue.resultScrollRequest + 1,
                                    ),
                            )
                        }
                        historyRepository.addEntry(
                            HistoryEntry(
                                createdAtMillis = System.currentTimeMillis(),
                                sourceLanguageCode = source.code,
                                targetLanguageCode = target.code,
                                sourceText = trimmedText,
                                translatedText = outcome.translatedText,
                            ),
                        )
                        speakDialogueTranslation(outcome.translatedText, target.code)
                    }
                    is TranslationOutcome.Failure -> {
                        haptic(HapticEvent.ERROR)
                        _uiState.update { state ->
                            state.copy(
                                dialogue =
                                    state.dialogue.copy(
                                        busySide = null,
                                        downloadingModel = false,
                                        error = outcome.error,
                                        resultScrollRequest = state.dialogue.resultScrollRequest + 1,
                                    ),
                            )
                        }
                    }
                }
            }
    }

    fun onDialogueVoiceUnavailable() {
        cancelDialogue()
        stopSpeaking()
        haptic(HapticEvent.ERROR)
        _uiState.update { state ->
            state.copy(
                dialogue =
                    state.dialogue.copy(
                        busySide = null,
                        downloadingModel = false,
                        error = AppError.VOICE_UNAVAILABLE,
                        speechError = null,
                        resultScrollRequest = state.dialogue.resultScrollRequest + 1,
                    ),
            )
        }
    }

    fun onDialogueSpeakResult() {
        val dialogue = _uiState.value.dialogue
        if (dialogue.speaking) {
            haptic()
            stopSpeaking()
            return
        }
        val text = dialogue.translatedText.trim()
        val languageCode = dialogue.translatedLanguageCode ?: return
        if (text.isEmpty()) return
        haptic()
        speakDialogueTranslation(text, languageCode)
    }

    fun onSpeakButtonModeChange(mode: SpeakButtonMode) {
        val target = _uiState.value.speakingTarget
        val targetStillVisible =
            when (target) {
                SpeakTarget.INPUT -> mode.showsInput
                SpeakTarget.OUTPUT -> mode.showsOutput
                null -> true
            }
        if (!targetStillVisible) {
            clearSpeech()
        }
        haptic()
        _uiState.update { state -> state.copy(speakButtonMode = mode) }
        viewModelScope.launch { settingsRepository.setSpeakButtonMode(mode) }
    }

    fun onTranslate() {
        val current = _uiState.value
        if (!current.canTranslate) return
        val source = current.sourceLanguage
        val target = current.targetLanguage
        val text = current.inputText.trim()
        translationJob?.cancel()
        clearSpeech()
        haptic()
        _uiState.update { state ->
            state.copy(
                translationState = TranslationState.Translating,
                resultScrollRequest = state.resultScrollRequest + 1,
            )
        }
        translationJob =
            viewModelScope.launch {
                val effectiveSourceCode =
                    if (source.code == LanguageCatalog.AUTO_DETECT_CODE) {
                        val detected = detectSourceLanguage(text)
                        if (detected == null || detected == target.code) {
                            _uiState.update { state ->
                                if (
                                    state.sourceLanguage.code == source.code &&
                                        state.targetLanguage.code == target.code
                                ) {
                                    state.copy(
                                        translationState =
                                            TranslationState.Error(
                                                AppError.LANGUAGE_DETECT_FAILED,
                                            ),
                                    )
                                } else {
                                    state
                                }
                            }
                            haptic(HapticEvent.ERROR)
                            return@launch
                        }
                        _uiState.update { state ->
                            state.copy(lastDetectedSourceCode = detected)
                        }
                        detected
                    } else {
                        source.code
                    }
                val outcome =
                    translationEngine.translate(
                        text = text,
                        sourceLanguageCode = effectiveSourceCode,
                        targetLanguageCode = target.code,
                        onDownloadingModel = {
                            _uiState.update { state ->
                                if (
                                    state.sourceLanguage.code == source.code &&
                                        state.targetLanguage.code == target.code
                                ) {
                                    state.copy(translationState = TranslationState.DownloadingModel)
                                } else {
                                    state
                                }
                            }
                        },
                    )
                val latest = _uiState.value
                if (
                    latest.sourceLanguage.code != source.code ||
                        latest.targetLanguage.code != target.code
                ) {
                    return@launch
                }
                when (outcome) {
                    is TranslationOutcome.Success -> {
                        haptic(HapticEvent.SUCCESS)
                        _uiState.update { state ->
                            state.copy(
                                translationState =
                                    TranslationState.Success(outcome.translatedText),
                            )
                        }
                        historyRepository.addEntry(
                            HistoryEntry(
                                createdAtMillis = System.currentTimeMillis(),
                                sourceLanguageCode = effectiveSourceCode,
                                targetLanguageCode = target.code,
                                sourceText = text,
                                translatedText = outcome.translatedText,
                            ),
                        )
                    }
                    is TranslationOutcome.Failure -> {
                        haptic(HapticEvent.ERROR)
                        _uiState.update { state ->
                            state.copy(translationState = TranslationState.Error(outcome.error))
                        }
                    }
                }
            }
    }

    fun onVoiceResult(text: String?) {
        if (text.isNullOrBlank()) {
            cancelTranslation()
            clearSpeech()
            haptic(HapticEvent.ERROR)
            _uiState.update { state ->
                state.copy(
                    translationState = TranslationState.Error(AppError.VOICE_NOT_RECOGNIZED),
                    resultScrollRequest = state.resultScrollRequest + 1,
                )
            }
            return
        }
        cancelTranslation()
        clearSpeech()
        _uiState.update { state ->
            state.copy(inputText = text, translationState = TranslationState.Idle)
        }
        if (_uiState.value.autoTranslateAfterVoice) {
            onTranslate()
        }
    }

    fun onVoiceUnavailable() {
        cancelTranslation()
        clearSpeech()
        haptic(HapticEvent.ERROR)
        _uiState.update { state ->
            state.copy(
                translationState = TranslationState.Error(AppError.VOICE_UNAVAILABLE),
                resultScrollRequest = state.resultScrollRequest + 1,
            )
        }
    }

    fun onVoiceButtonEnabledChange(enabled: Boolean) {
        _uiState.update { state -> state.copy(voiceButtonEnabled = enabled) }
        haptic()
        viewModelScope.launch { settingsRepository.setVoiceButtonEnabled(enabled) }
    }

    fun onDialogueButtonEnabledChange(enabled: Boolean) {
        _uiState.update { state -> state.copy(dialogueButtonEnabled = enabled) }
        haptic()
        viewModelScope.launch { settingsRepository.setDialogueButtonEnabled(enabled) }
    }

    fun onHapticsEnabledChange(enabled: Boolean) {
        _uiState.update { state -> state.copy(hapticsEnabled = enabled) }
        if (enabled) haptic()
        viewModelScope.launch { settingsRepository.setHapticsEnabled(enabled) }
    }

    fun onHapticStrengthChange(strength: HapticStrength) {
        _uiState.update { state -> state.copy(hapticStrength = strength) }
        haptic()
        viewModelScope.launch { settingsRepository.setHapticStrength(strength) }
    }

    fun onAutoTranslateAfterVoiceChange(enabled: Boolean) {
        _uiState.update { state -> state.copy(autoTranslateAfterVoice = enabled) }
        haptic()
        viewModelScope.launch { settingsRepository.setAutoTranslateAfterVoice(enabled) }
    }

    fun onUiLanguageChange(language: UiLanguage) {
        _uiState.update { state -> state.copy(uiLanguage = language) }
        haptic()
        viewModelScope.launch { settingsRepository.setUiLanguage(language) }
    }

    private suspend fun detectSourceLanguage(text: String): String? {
        val detected = languageDetector.detectLanguageCode(text) ?: return null
        return LanguageCatalog.byCode(detected)?.code
    }

    private fun defaultPartnerFor(languageCode: String): Language =
        if (languageCode == LanguageCatalog.DEFAULT_TARGET_CODE) {
            LanguageCatalog.defaultSource
        } else {
            LanguageCatalog.defaultTarget
        }

    private fun speakWithAutoDetect(text: String) {
        speechJob?.cancel()
        textSpeaker.stop()
        _uiState.update { state -> state.copy(speakingTarget = null, speechError = null) }
        speechJob =
            viewModelScope.launch {
                val detected = detectSourceLanguage(text)
                if (detected == null) {
                    haptic(HapticEvent.ERROR)
                    _uiState.update { state ->
                        state.copy(
                            speakingTarget = null,
                            speechError = AppError.LANGUAGE_DETECT_FAILED,
                            resultScrollRequest = state.resultScrollRequest + 1,
                        )
                    }
                    return@launch
                }
                _uiState.update { state -> state.copy(lastDetectedSourceCode = detected) }
                val error = textSpeaker.speak(text, detected)
                if (error != null) {
                    _uiState.update { state ->
                        state.copy(
                            speakingTarget = null,
                            speechError = error,
                            resultScrollRequest = state.resultScrollRequest + 1,
                        )
                    }
                } else if (textSpeaker.isSpeaking.value) {
                    _uiState.update { state ->
                        state.copy(speakingTarget = SpeakTarget.INPUT, speechError = null)
                    }
                }
            }
    }

    private fun haptic(event: HapticEvent = HapticEvent.TAP) {
        val state = _uiState.value
        if (!state.hapticsEnabled) return
        hapticFeedback.perform(event, state.hapticStrength)
    }

    private fun speak(text: String, languageCode: String, target: SpeakTarget) {
        speechJob?.cancel()
        textSpeaker.stop()
        _uiState.update { state -> state.copy(speakingTarget = null, speechError = null) }
        speechJob =
            viewModelScope.launch {
                val error = textSpeaker.speak(text, languageCode)
                if (error != null) {
                    _uiState.update { state ->
                        state.copy(
                            speakingTarget = null,
                            speechError = error,
                            resultScrollRequest = state.resultScrollRequest + 1,
                        )
                    }
                } else if (textSpeaker.isSpeaking.value) {
                    _uiState.update { state ->
                        state.copy(speakingTarget = target, speechError = null)
                    }
                }
            }
    }

    private fun speakDialogueTranslation(text: String, languageCode: String) {
        speechJob?.cancel()
        textSpeaker.stop()
        _uiState.update { state ->
            state.copy(
                speakingTarget = null,
                dialogue = state.dialogue.copy(speaking = false, speechError = null),
            )
        }
        speechJob =
            viewModelScope.launch {
                val error = textSpeaker.speak(text, languageCode)
                if (error != null) {
                    _uiState.update { state ->
                        state.copy(
                            dialogue =
                                state.dialogue.copy(
                                    speaking = false,
                                    speechError = error,
                                    resultScrollRequest = state.dialogue.resultScrollRequest + 1,
                                ),
                        )
                    }
                } else if (textSpeaker.isSpeaking.value) {
                    _uiState.update { state ->
                        state.copy(
                            dialogue = state.dialogue.copy(speaking = true, speechError = null),
                        )
                    }
                }
            }
    }

    private fun cancelDialogue() {
        dialogueJob?.cancel()
        dialogueJob = null
    }

    private fun clearSpeech() {
        stopSpeaking()
        _uiState.update { state ->
            var updated = state
            if (updated.speechError != null) {
                updated = updated.copy(speechError = null)
            }
            if (updated.dialogue.speechError != null) {
                updated =
                    updated.copy(dialogue = updated.dialogue.copy(speechError = null))
            }
            updated
        }
    }

    private fun persistLanguages(sourceCode: String, targetCode: String) {
        viewModelScope.launch { settingsRepository.setLanguages(sourceCode, targetCode) }
    }

    private fun persistRecentLanguages(codes: List<String>) {
        viewModelScope.launch { settingsRepository.setRecentLanguageCodes(codes) }
    }

    private fun cancelTranslation() {
        translationJob?.cancel()
        translationJob = null
    }

    override fun onCleared() {
        cancelTranslation()
        cancelDialogue()
        stopSpeaking()
        modelsJob?.cancel()
        textSpeaker.release()
        translationEngine.close()
        super.onCleared()
    }

    companion object {
        fun factory(
            settingsRepository: SettingsRepository,
            historyRepository: HistoryRepository,
            translationEngine: TranslationEngine,
            textSpeaker: TextSpeaker,
            translationModels: TranslationModels,
            languageDetector: LanguageDetector,
            hapticFeedback: HapticFeedback,
        ): ViewModelProvider.Factory = viewModelFactory {
            initializer {
                TranslatorViewModel(
                    settingsRepository,
                    historyRepository,
                    translationEngine,
                    textSpeaker,
                    translationModels,
                    languageDetector,
                    hapticFeedback,
                )
            }
        }
    }
}
