package com.leistdev.weartranslator.ui.main

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.leistdev.weartranslator.data.HistoryRepository
import com.leistdev.weartranslator.data.LanguageCatalog
import com.leistdev.weartranslator.data.SettingsRepository
import com.leistdev.weartranslator.data.TranslationEngine
import com.leistdev.weartranslator.data.TranslationOutcome
import com.leistdev.weartranslator.model.AppError
import com.leistdev.weartranslator.model.AppSettings
import com.leistdev.weartranslator.model.HistoryEntry
import com.leistdev.weartranslator.model.Language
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
) : ViewModel() {

    private val _uiState = MutableStateFlow(TranslatorUiState())
    val uiState: StateFlow<TranslatorUiState> = _uiState.asStateFlow()

    private var translationJob: Job? = null

    init {
        viewModelScope.launch {
            settingsRepository.settings.collect { settings ->
                val clean = settings.sanitized()
                val source = LanguageCatalog.byCode(clean.sourceLanguageCode) ?: LanguageCatalog.defaultSource
                val target = LanguageCatalog.byCode(clean.targetLanguageCode) ?: LanguageCatalog.defaultTarget
                _uiState.update { state ->
                    state.copy(
                        sourceLanguage = source,
                        targetLanguage = target,
                        voiceButtonEnabled = clean.voiceButtonEnabled,
                        autoTranslateAfterVoice = clean.autoTranslateAfterVoice,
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
    }

    fun onInputTextChange(text: String) {
        if (text == _uiState.value.inputText) return
        cancelTranslation()
        _uiState.update { state ->
            state.copy(inputText = text, translationState = TranslationState.Idle)
        }
    }

    fun onClearInput() {
        cancelTranslation()
        _uiState.update { state ->
            state.copy(inputText = "", translationState = TranslationState.Idle)
        }
    }

    fun onLanguageSelected(forSource: Boolean, language: Language) {
        val current = _uiState.value
        val newSource: Language
        val newTarget: Language
        if (forSource) {
            if (language.code == current.targetLanguage.code) {
                newSource = current.targetLanguage
                newTarget = current.sourceLanguage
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
        if (pairChanged) {
            persistLanguages(newSource.code, newTarget.code)
        }
        persistRecentLanguages(newRecent)
    }

    fun onSwapLanguages() {
        val current = _uiState.value
        val success = current.translationState as? TranslationState.Success
        cancelTranslation()
        val newInput = success?.translatedText ?: current.inputText
        val newSource = current.targetLanguage
        val newTarget = current.sourceLanguage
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
        _uiState.update { state -> state.copy(favoriteLanguageCodes = newFavorites) }
        viewModelScope.launch { settingsRepository.setFavoriteLanguageCodes(newFavorites) }
    }

    fun onHistoryEntrySelected(entry: HistoryEntry) {
        val source = LanguageCatalog.byCode(entry.sourceLanguageCode) ?: return
        val target = LanguageCatalog.byCode(entry.targetLanguageCode) ?: return
        cancelTranslation()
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
        viewModelScope.launch { historyRepository.clear() }
    }

    fun onTranslate() {
        val current = _uiState.value
        if (!current.canTranslate) return
        val source = current.sourceLanguage
        val target = current.targetLanguage
        val text = current.inputText.trim()
        translationJob?.cancel()
        _uiState.update { state ->
            state.copy(
                translationState = TranslationState.Translating,
                resultScrollRequest = state.resultScrollRequest + 1,
            )
        }
        translationJob =
            viewModelScope.launch {
                val outcome =
                    translationEngine.translate(
                        text = text,
                        sourceLanguageCode = source.code,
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
                        _uiState.update { state ->
                            state.copy(
                                translationState =
                                    TranslationState.Success(outcome.translatedText),
                            )
                        }
                        historyRepository.addEntry(
                            HistoryEntry(
                                createdAtMillis = System.currentTimeMillis(),
                                sourceLanguageCode = source.code,
                                targetLanguageCode = target.code,
                                sourceText = text,
                                translatedText = outcome.translatedText,
                            ),
                        )
                    }
                    is TranslationOutcome.Failure -> {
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
            _uiState.update { state ->
                state.copy(
                    translationState = TranslationState.Error(AppError.VOICE_NOT_RECOGNIZED),
                    resultScrollRequest = state.resultScrollRequest + 1,
                )
            }
            return
        }
        cancelTranslation()
        _uiState.update { state ->
            state.copy(inputText = text, translationState = TranslationState.Idle)
        }
        if (_uiState.value.autoTranslateAfterVoice) {
            onTranslate()
        }
    }

    fun onVoiceUnavailable() {
        cancelTranslation()
        _uiState.update { state ->
            state.copy(
                translationState = TranslationState.Error(AppError.VOICE_UNAVAILABLE),
                resultScrollRequest = state.resultScrollRequest + 1,
            )
        }
    }

    fun onVoiceButtonEnabledChange(enabled: Boolean) {
        _uiState.update { state -> state.copy(voiceButtonEnabled = enabled) }
        viewModelScope.launch { settingsRepository.setVoiceButtonEnabled(enabled) }
    }

    fun onAutoTranslateAfterVoiceChange(enabled: Boolean) {
        _uiState.update { state -> state.copy(autoTranslateAfterVoice = enabled) }
        viewModelScope.launch { settingsRepository.setAutoTranslateAfterVoice(enabled) }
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
        translationEngine.close()
        super.onCleared()
    }

    companion object {
        fun factory(
            settingsRepository: SettingsRepository,
            historyRepository: HistoryRepository,
            translationEngine: TranslationEngine,
        ): ViewModelProvider.Factory = viewModelFactory {
            initializer {
                TranslatorViewModel(settingsRepository, historyRepository, translationEngine)
            }
        }
    }
}
