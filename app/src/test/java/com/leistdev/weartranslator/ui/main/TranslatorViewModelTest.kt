package com.leistdev.weartranslator.ui.main

import com.leistdev.weartranslator.data.FakeHapticFeedback
import com.leistdev.weartranslator.data.FakeHistoryRepository
import com.leistdev.weartranslator.data.FakeLanguageDetector
import com.leistdev.weartranslator.data.FakeSettingsRepository
import com.leistdev.weartranslator.data.FakeTextSpeaker
import com.leistdev.weartranslator.data.FakeTranslationEngine
import com.leistdev.weartranslator.data.FakeTranslationModels
import com.leistdev.weartranslator.data.HapticEvent
import com.leistdev.weartranslator.data.LanguageCatalog
import com.leistdev.weartranslator.data.TranslationOutcome
import com.leistdev.weartranslator.model.AppError
import com.leistdev.weartranslator.model.AppSettings
import com.leistdev.weartranslator.model.HapticStrength
import com.leistdev.weartranslator.model.HistoryEntry
import com.leistdev.weartranslator.model.SpeakButtonMode
import com.leistdev.weartranslator.model.UiLanguage
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class TranslatorViewModelTest {
    private val dispatcher = UnconfinedTestDispatcher()
    private lateinit var repository: FakeSettingsRepository
    private lateinit var historyRepository: FakeHistoryRepository
    private lateinit var engine: FakeTranslationEngine
    private lateinit var speaker: FakeTextSpeaker
    private lateinit var models: FakeTranslationModels
    private lateinit var detector: FakeLanguageDetector
    private lateinit var haptics: FakeHapticFeedback

    @Before
    fun setUp() {
        Dispatchers.setMain(dispatcher)
        repository = FakeSettingsRepository()
        historyRepository = FakeHistoryRepository()
        engine = FakeTranslationEngine()
        speaker = FakeTextSpeaker()
        models = FakeTranslationModels()
        detector = FakeLanguageDetector()
        haptics = FakeHapticFeedback()
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    private fun createViewModel() =
        TranslatorViewModel(
            repository,
            historyRepository,
            engine,
            speaker,
            models,
            detector,
            haptics,
        )

    @Test
    fun initialState_usesDefaults() {
        val viewModel = createViewModel()
        val state = viewModel.uiState.value

        assertEquals("ru", state.sourceLanguage.code)
        assertEquals("en", state.targetLanguage.code)
        assertTrue(state.voiceButtonEnabled)
        assertTrue(state.dialogueButtonEnabled)
        assertTrue(state.hapticsEnabled)
        assertEquals(HapticStrength.MEDIUM, state.hapticStrength)
        assertFalse(state.autoTranslateAfterVoice)
        assertEquals(SpeakButtonMode.BOTH, state.speakButtonMode)
        assertEquals(UiLanguage.SYSTEM, state.uiLanguage)
        assertEquals(emptyList<String>(), state.recentLanguageCodes)
        assertEquals(emptyList<String>(), state.favoriteLanguageCodes)
        assertEquals(emptyList<HistoryEntry>(), state.history)
        assertEquals("", state.inputText)
        assertEquals(TranslationState.Idle, state.translationState)
        assertEquals(null, state.speechError)
        assertEquals(null, state.speakingTarget)
        assertFalse(state.showInputSpeakButton)
        assertFalse(state.showResultSpeakButton)
        assertFalse(state.canTranslate)
        assertEquals(DownloadedModelsState(), state.downloadedModels)
    }

    @Test
    fun persistedSettingsAndHistory_areLoaded() {
        repository =
            FakeSettingsRepository(
                AppSettings(
                    "de",
                    "fr",
                    voiceButtonEnabled = false,
                    dialogueButtonEnabled = false,
                    hapticsEnabled = false,
                    hapticStrength = HapticStrength.STRONG,
                    autoTranslateAfterVoice = true,
                    speakButtonMode = SpeakButtonMode.INPUT_ONLY,
                    uiLanguage = UiLanguage.GERMAN,
                    recentLanguageCodes = listOf("de", "fr"),
                    favoriteLanguageCodes = listOf("fr"),
                ),
            )
        historyRepository = FakeHistoryRepository(listOf(HistoryEntry(1L, "de", "fr", "Hallo", "Bonjour")))

        val state = createViewModel().uiState.value

        assertEquals("de", state.sourceLanguage.code)
        assertEquals("fr", state.targetLanguage.code)
        assertFalse(state.voiceButtonEnabled)
        assertFalse(state.dialogueButtonEnabled)
        assertFalse(state.hapticsEnabled)
        assertEquals(HapticStrength.STRONG, state.hapticStrength)
        assertTrue(state.autoTranslateAfterVoice)
        assertEquals(SpeakButtonMode.INPUT_ONLY, state.speakButtonMode)
        assertEquals(UiLanguage.GERMAN, state.uiLanguage)
        assertEquals(listOf("de", "fr"), state.recentLanguageCodes)
        assertEquals(listOf("fr"), state.favoriteLanguageCodes)
        assertEquals(1, state.history.size)
    }

    @Test
    fun translate_blankInput_doesNothing() {
        val viewModel = createViewModel()

        viewModel.onInputTextChange("   ")
        viewModel.onTranslate()

        assertTrue(engine.calls.isEmpty())
        assertEquals(TranslationState.Idle, viewModel.uiState.value.translationState)
        assertFalse(viewModel.uiState.value.canTranslate)
    }

    @Test
    fun translate_trimsText_andShowsTranslatingThenSuccess() {
        val gate = CompletableDeferred<Unit>()
        engine.gate = gate
        val viewModel = createViewModel()

        viewModel.onInputTextChange("  Hello  ")
        assertTrue(viewModel.uiState.value.canTranslate)
        viewModel.onTranslate()

        assertEquals(TranslationState.Translating, viewModel.uiState.value.translationState)
        assertEquals(FakeTranslationEngine.Call("Hello", "ru", "en"), engine.calls.single())

        gate.complete(Unit)

        assertEquals(TranslationState.Success("translated"), viewModel.uiState.value.translationState)
    }

    @Test
    fun successfulTranslation_isAddedToHistory() {
        engine.outcome = TranslationOutcome.Success("Hello")
        val viewModel = createViewModel()

        viewModel.onInputTextChange("Привет")
        viewModel.onTranslate()

        val entry = historyRepository.entries.single()
        assertEquals("ru", entry.sourceLanguageCode)
        assertEquals("en", entry.targetLanguageCode)
        assertEquals("Привет", entry.sourceText)
        assertEquals("Hello", entry.translatedText)
        assertEquals(1, viewModel.uiState.value.history.size)
    }

    @Test
    fun failedTranslation_isNotAddedToHistory() {
        engine.outcome = TranslationOutcome.Failure(AppError.TRANSLATION_FAILED)
        val viewModel = createViewModel()

        viewModel.onInputTextChange("Привет")
        viewModel.onTranslate()

        assertTrue(historyRepository.entries.isEmpty())
    }

    @Test
    fun historyEntrySelected_restoresPairInputAndResult() {
        val viewModel = createViewModel()
        val entry = HistoryEntry(10L, "de", "fr", "Hallo", "Bonjour")

        viewModel.onHistoryEntrySelected(entry)

        val state = viewModel.uiState.value
        assertEquals("de", state.sourceLanguage.code)
        assertEquals("fr", state.targetLanguage.code)
        assertEquals("Hallo", state.inputText)
        assertEquals(TranslationState.Success("Bonjour"), state.translationState)
        assertEquals("de" to "fr", repository.lastSavedLanguages)
    }

    @Test
    fun toggleHistoryFavorite_updatesStateAndRepository() {
        val entry = HistoryEntry(10L, "de", "fr", "Hallo", "Bonjour")
        historyRepository = FakeHistoryRepository(listOf(entry))
        val viewModel = createViewModel()

        viewModel.onToggleHistoryFavorite(entry)

        assertTrue(viewModel.uiState.value.history.single().favorite)
        assertTrue(historyRepository.entries.single().favorite)
        assertEquals(1, viewModel.uiState.value.favoriteTranslations.size)

        viewModel.onToggleHistoryFavorite(viewModel.uiState.value.history.single())

        assertFalse(viewModel.uiState.value.history.single().favorite)
        assertFalse(historyRepository.entries.single().favorite)
        assertTrue(viewModel.uiState.value.favoriteTranslations.isEmpty())
    }

    @Test
    fun toggleResultFavorite_marksResultAndHistory() {
        engine.outcome = TranslationOutcome.Success("Hello")
        val viewModel = createViewModel()
        viewModel.onInputTextChange("Привет")
        viewModel.onTranslate()

        assertFalse(viewModel.uiState.value.isResultFavorite)

        viewModel.onToggleResultFavorite()

        assertTrue(viewModel.uiState.value.isResultFavorite)
        assertTrue(historyRepository.entries.single().favorite)
        assertEquals(1, viewModel.uiState.value.favoriteTranslations.size)

        viewModel.onToggleResultFavorite()

        assertFalse(viewModel.uiState.value.isResultFavorite)
        assertFalse(historyRepository.entries.single().favorite)
    }

    @Test
    fun historyFavorite_restoresFavoriteStateOnMainScreen() {
        val entry = HistoryEntry(10L, "de", "fr", "Hallo", "Bonjour", favorite = true)
        historyRepository = FakeHistoryRepository(listOf(entry))
        val viewModel = createViewModel()

        viewModel.onHistoryEntrySelected(entry)

        assertTrue(viewModel.uiState.value.isResultFavorite)
        assertEquals(listOf(entry), viewModel.uiState.value.favoriteTranslations)
    }

    @Test
    fun clearHistory_removesAllEntries() {
        engine.outcome = TranslationOutcome.Success("Hello")
        val viewModel = createViewModel()
        viewModel.onInputTextChange("Привет")
        viewModel.onTranslate()
        assertEquals(1, viewModel.uiState.value.history.size)

        viewModel.onClearHistory()

        assertTrue(viewModel.uiState.value.history.isEmpty())
        assertTrue(historyRepository.entries.isEmpty())
    }

    @Test
    fun translate_announcesModelDownloading() {
        val gate = CompletableDeferred<Unit>()
        engine.gate = gate
        engine.announcesDownload = true
        val viewModel = createViewModel()

        viewModel.onInputTextChange("Hi")
        viewModel.onTranslate()

        assertEquals(TranslationState.DownloadingModel, viewModel.uiState.value.translationState)
        assertFalse(viewModel.uiState.value.canTranslate)

        gate.complete(Unit)

        assertEquals(TranslationState.Success("translated"), viewModel.uiState.value.translationState)
    }

    @Test
    fun translate_failureStoresError() {
        engine.outcome = TranslationOutcome.Failure(AppError.DOWNLOAD_FAILED)
        val viewModel = createViewModel()

        viewModel.onInputTextChange("Hi")
        viewModel.onTranslate()

        assertEquals(
            TranslationState.Error(AppError.DOWNLOAD_FAILED),
            viewModel.uiState.value.translationState,
        )
    }

    @Test
    fun editingInput_clearsResult() {
        val viewModel = createViewModel()
        viewModel.onInputTextChange("Hello")
        viewModel.onTranslate()
        assertEquals(TranslationState.Success("translated"), viewModel.uiState.value.translationState)

        viewModel.onInputTextChange("Hello!")

        assertEquals(TranslationState.Idle, viewModel.uiState.value.translationState)
        assertEquals("Hello!", viewModel.uiState.value.inputText)
    }

    @Test
    fun editingInput_cancelsPendingTranslation() {
        val gate = CompletableDeferred<Unit>()
        engine.gate = gate
        val viewModel = createViewModel()

        viewModel.onInputTextChange("Hello")
        viewModel.onTranslate()
        assertEquals(TranslationState.Translating, viewModel.uiState.value.translationState)

        viewModel.onInputTextChange("Bye")
        gate.complete(Unit)

        assertEquals(TranslationState.Idle, viewModel.uiState.value.translationState)
        assertEquals("Bye", viewModel.uiState.value.inputText)
    }

    @Test
    fun clearInput_resetsTextAndTranslation() {
        val viewModel = createViewModel()
        viewModel.onInputTextChange("Hello")
        viewModel.onTranslate()

        viewModel.onClearInput()

        assertEquals("", viewModel.uiState.value.inputText)
        assertEquals(TranslationState.Idle, viewModel.uiState.value.translationState)
    }

    @Test
    fun selectingTargetEqualToSource_swapsPairAndPersists() {
        val viewModel = createViewModel()

        viewModel.onLanguageSelected(forSource = false, language = LanguageCatalog.byCode("ru")!!)

        val state = viewModel.uiState.value
        assertEquals("en", state.sourceLanguage.code)
        assertEquals("ru", state.targetLanguage.code)
        assertEquals("en" to "ru", repository.lastSavedLanguages)
        assertEquals(listOf("ru"), state.recentLanguageCodes)
        assertEquals(listOf("ru"), repository.lastSavedRecentLanguageCodes)
    }

    @Test
    fun selectingNewLanguage_clearsResultAndPersists() {
        val viewModel = createViewModel()
        viewModel.onInputTextChange("Hello")
        viewModel.onTranslate()
        assertTrue(viewModel.uiState.value.translationState is TranslationState.Success)

        viewModel.onLanguageSelected(forSource = false, language = LanguageCatalog.byCode("fr")!!)

        val state = viewModel.uiState.value
        assertEquals("ru", state.sourceLanguage.code)
        assertEquals("fr", state.targetLanguage.code)
        assertEquals(TranslationState.Idle, state.translationState)
        assertEquals("ru" to "fr", repository.lastSavedLanguages)
    }

    @Test
    fun selectingLanguages_updatesRecentOrderWithoutDuplicates() {
        val viewModel = createViewModel()
        val fr = LanguageCatalog.byCode("fr")!!
        val de = LanguageCatalog.byCode("de")!!

        viewModel.onLanguageSelected(forSource = false, language = fr)
        viewModel.onLanguageSelected(forSource = true, language = de)
        viewModel.onLanguageSelected(forSource = false, language = fr)

        val state = viewModel.uiState.value
        assertEquals(listOf("fr", "de"), state.recentLanguageCodes)
        assertEquals(listOf("fr", "de"), repository.lastSavedRecentLanguageCodes)
    }

    @Test
    fun favoriteLanguage_togglesAndPersists() {
        val viewModel = createViewModel()
        val de = LanguageCatalog.byCode("de")!!

        viewModel.onToggleFavorite(de)
        assertEquals(listOf("de"), viewModel.uiState.value.favoriteLanguageCodes)
        assertEquals(listOf("de"), repository.lastSavedFavoriteLanguageCodes)

        viewModel.onToggleFavorite(de)
        assertTrue(viewModel.uiState.value.favoriteLanguageCodes.isEmpty())
        assertTrue(repository.lastSavedFavoriteLanguageCodes!!.isEmpty())
    }

    @Test
    fun swap_withoutResult_swapsLanguagesAndKeepsInput() {
        val viewModel = createViewModel()
        viewModel.onInputTextChange("Привет")

        viewModel.onSwapLanguages()

        val state = viewModel.uiState.value
        assertEquals("en", state.sourceLanguage.code)
        assertEquals("ru", state.targetLanguage.code)
        assertEquals("Привет", state.inputText)
        assertEquals(TranslationState.Idle, state.translationState)
        assertEquals("en" to "ru", repository.lastSavedLanguages)
    }

    @Test
    fun swap_withResult_movesTranslationToInput() {
        engine.outcome = TranslationOutcome.Success("Hello")
        val viewModel = createViewModel()
        viewModel.onInputTextChange("Привет")
        viewModel.onTranslate()

        viewModel.onSwapLanguages()

        val state = viewModel.uiState.value
        assertEquals("en", state.sourceLanguage.code)
        assertEquals("ru", state.targetLanguage.code)
        assertEquals("Hello", state.inputText)
        assertEquals(TranslationState.Idle, state.translationState)
    }

    @Test
    fun voiceResult_withoutAutoTranslate_putsTextIntoInputAndClearsResult() {
        val viewModel = createViewModel()
        viewModel.onInputTextChange("Hello")
        viewModel.onTranslate()
        assertTrue(viewModel.uiState.value.translationState is TranslationState.Success)

        viewModel.onVoiceResult("How are you")

        val state = viewModel.uiState.value
        assertEquals("How are you", state.inputText)
        assertEquals(TranslationState.Idle, state.translationState)
    }

    @Test
    fun voiceResult_withAutoTranslate_translatesRecognizedText() {
        repository = FakeSettingsRepository(AppSettings(autoTranslateAfterVoice = true))
        engine.outcome = TranslationOutcome.Success("Hello")
        val viewModel = createViewModel()

        viewModel.onVoiceResult("Привет")

        val state = viewModel.uiState.value
        assertEquals("Привет", state.inputText)
        assertEquals(TranslationState.Success("Hello"), state.translationState)
        assertEquals(FakeTranslationEngine.Call("Привет", "ru", "en"), engine.calls.single())
        assertEquals(1, historyRepository.entries.size)
    }

    @Test
    fun voiceResult_blankShowsNotRecognizedError() {
        val viewModel = createViewModel()

        viewModel.onVoiceResult("   ")

        assertEquals(
            TranslationState.Error(AppError.VOICE_NOT_RECOGNIZED),
            viewModel.uiState.value.translationState,
        )
    }

    @Test
    fun voiceUnavailable_showsError() {
        val viewModel = createViewModel()

        viewModel.onVoiceUnavailable()

        assertEquals(
            TranslationState.Error(AppError.VOICE_UNAVAILABLE),
            viewModel.uiState.value.translationState,
        )
    }

    @Test
    fun voiceButtonToggle_updatesStateAndPersists() {
        val viewModel = createViewModel()

        viewModel.onVoiceButtonEnabledChange(false)

        assertFalse(viewModel.uiState.value.voiceButtonEnabled)
        assertEquals(false, repository.lastSavedVoiceButtonEnabled)
    }

    @Test
    fun dialogueButtonToggle_updatesStateAndPersists() {
        val viewModel = createViewModel()

        viewModel.onDialogueButtonEnabledChange(false)

        assertFalse(viewModel.uiState.value.dialogueButtonEnabled)
        assertEquals(false, repository.lastSavedDialogueButtonEnabled)

        viewModel.onDialogueButtonEnabledChange(true)

        assertTrue(viewModel.uiState.value.dialogueButtonEnabled)
        assertEquals(true, repository.lastSavedDialogueButtonEnabled)
    }

    @Test
    fun hapticsEnabledToggle_updatesStateAndPersists() {
        val viewModel = createViewModel()

        viewModel.onHapticsEnabledChange(false)

        assertFalse(viewModel.uiState.value.hapticsEnabled)
        assertEquals(false, repository.lastSavedHapticsEnabled)
        assertTrue(haptics.calls.isEmpty())

        viewModel.onHapticsEnabledChange(true)

        assertTrue(viewModel.uiState.value.hapticsEnabled)
        assertEquals(true, repository.lastSavedHapticsEnabled)
        assertEquals(
            FakeHapticFeedback.Call(HapticEvent.TAP, HapticStrength.MEDIUM),
            haptics.calls.single(),
        )
    }

    @Test
    fun hapticStrengthChange_updatesPersistsAndPreviewsStrength() {
        val viewModel = createViewModel()

        viewModel.onHapticStrengthChange(HapticStrength.STRONG)

        assertEquals(HapticStrength.STRONG, viewModel.uiState.value.hapticStrength)
        assertEquals(HapticStrength.STRONG, repository.lastSavedHapticStrength)
        assertEquals(
            FakeHapticFeedback.Call(HapticEvent.TAP, HapticStrength.STRONG),
            haptics.calls.single(),
        )
    }

    @Test
    fun translate_triggersTapThenSuccessFeedbackWithConfiguredStrength() {
        repository =
            FakeSettingsRepository(
                AppSettings(hapticStrength = HapticStrength.STRONG),
            )
        engine.outcome = TranslationOutcome.Success("Hello")
        val viewModel = createViewModel()

        viewModel.onInputTextChange("Привет")
        viewModel.onTranslate()

        assertEquals(
            listOf(
                FakeHapticFeedback.Call(HapticEvent.TAP, HapticStrength.STRONG),
                FakeHapticFeedback.Call(HapticEvent.SUCCESS, HapticStrength.STRONG),
            ),
            haptics.calls,
        )
    }

    @Test
    fun failedTranslationAndVoiceErrors_triggerErrorFeedback() {
        engine.outcome = TranslationOutcome.Failure(AppError.TRANSLATION_FAILED)
        val viewModel = createViewModel()

        viewModel.onInputTextChange("Привет")
        viewModel.onTranslate()
        assertEquals(HapticEvent.ERROR, haptics.calls.last().event)

        haptics.clear()
        viewModel.onVoiceUnavailable()
        assertEquals(HapticEvent.ERROR, haptics.calls.last().event)
    }

    @Test
    fun hapticsDisabled_suppressesAllFeedback() {
        repository = FakeSettingsRepository(AppSettings(hapticsEnabled = false))
        engine.outcome = TranslationOutcome.Success("Hello")
        val viewModel = createViewModel()

        viewModel.onInputTextChange("Привет")
        viewModel.onTranslate()
        viewModel.onSwapLanguages()
        viewModel.onSpeakResult()

        assertTrue(haptics.calls.isEmpty())
    }

    @Test
    fun coreActions_triggerHapticFeedback() {
        val viewModel = createViewModel()

        viewModel.onLanguageSelected(
            forSource = false,
            language = LanguageCatalog.byCode("fr")!!,
        )
        viewModel.onToggleFavorite(LanguageCatalog.byCode("fr")!!)
        viewModel.onSwapLanguages()

        assertTrue(haptics.calls.all { it.event == HapticEvent.TAP })
        assertEquals(3, haptics.calls.size)
    }

    @Test
    fun dialogueSourceVoiceResult_translatesSpeaksAndAddsHistory() {
        engine.outcome = TranslationOutcome.Success("Hello")
        val viewModel = createViewModel()

        viewModel.onDialogueVoiceResult(DialogueSide.SOURCE, "  Привет  ")

        assertEquals(
            FakeTranslationEngine.Call("Привет", "ru", "en"),
            engine.calls.single(),
        )
        assertEquals(FakeTextSpeaker.Call("Hello", "en"), speaker.calls.single())
        var state = viewModel.uiState.value.dialogue
        assertEquals(null, state.busySide)
        assertEquals("Привет", state.sourceText)
        assertEquals("Hello", state.translatedText)
        assertEquals("en", state.translatedLanguageCode)
        assertTrue(state.speaking)
        assertEquals(null, state.error)
        val entry = historyRepository.entries.single()
        assertEquals("ru", entry.sourceLanguageCode)
        assertEquals("en", entry.targetLanguageCode)
        assertEquals("Привет", entry.sourceText)
        assertEquals("Hello", entry.translatedText)

        speaker.finishSpeaking()
        state = viewModel.uiState.value.dialogue
        assertFalse(state.speaking)
    }

    @Test
    fun dialogueTargetVoiceResult_translatesBackAndSpeaksSourceLanguage() {
        engine.outcome = TranslationOutcome.Success("Привет")
        val viewModel = createViewModel()

        viewModel.onDialogueVoiceResult(DialogueSide.TARGET, "Hello")

        assertEquals(
            FakeTranslationEngine.Call("Hello", "en", "ru"),
            engine.calls.single(),
        )
        assertEquals(FakeTextSpeaker.Call("Привет", "ru"), speaker.calls.single())
        val state = viewModel.uiState.value.dialogue
        assertEquals("Hello", state.sourceText)
        assertEquals("Привет", state.translatedText)
        assertEquals("ru", state.translatedLanguageCode)
        assertTrue(state.speaking)
    }

    @Test
    fun dialogueVoiceNotRecognized_showsError() {
        val viewModel = createViewModel()

        viewModel.onDialogueVoiceResult(DialogueSide.SOURCE, "   ")

        assertEquals(AppError.VOICE_NOT_RECOGNIZED, viewModel.uiState.value.dialogue.error)
        assertTrue(engine.calls.isEmpty())
        assertTrue(speaker.calls.isEmpty())
    }

    @Test
    fun dialogueVoiceUnavailable_showsError() {
        val viewModel = createViewModel()

        viewModel.onDialogueVoiceUnavailable()

        assertEquals(AppError.VOICE_UNAVAILABLE, viewModel.uiState.value.dialogue.error)
    }

    @Test
    fun dialogueTranslationFailure_showsErrorAndDoesNotSpeakOrSaveHistory() {
        engine.outcome = TranslationOutcome.Failure(AppError.TRANSLATION_FAILED)
        val viewModel = createViewModel()

        viewModel.onDialogueVoiceResult(DialogueSide.SOURCE, "Привет")

        val state = viewModel.uiState.value.dialogue
        assertEquals(AppError.TRANSLATION_FAILED, state.error)
        assertFalse(state.hasResult)
        assertFalse(state.isBusy)
        assertTrue(speaker.calls.isEmpty())
        assertTrue(historyRepository.entries.isEmpty())
    }

    @Test
    fun dialogueDownloadingModel_setsDownloadingFlagUntilReady() {
        val gate = CompletableDeferred<Unit>()
        engine.gate = gate
        engine.announcesDownload = true
        engine.outcome = TranslationOutcome.Success("Hello")
        val viewModel = createViewModel()

        viewModel.onDialogueVoiceResult(DialogueSide.SOURCE, "Привет")

        var state = viewModel.uiState.value.dialogue
        assertEquals(DialogueSide.SOURCE, state.busySide)
        assertTrue(state.downloadingModel)
        assertTrue(state.isBusy)

        gate.complete(Unit)

        state = viewModel.uiState.value.dialogue
        assertEquals(null, state.busySide)
        assertFalse(state.downloadingModel)
        assertEquals("Hello", state.translatedText)
    }

    @Test
    fun dialogueSpeechError_preservesTranslation() {
        speaker.speakError = AppError.SPEECH_UNAVAILABLE
        engine.outcome = TranslationOutcome.Success("Hello")
        val viewModel = createViewModel()

        viewModel.onDialogueVoiceResult(DialogueSide.SOURCE, "Привет")

        val state = viewModel.uiState.value.dialogue
        assertEquals("Hello", state.translatedText)
        assertEquals(AppError.SPEECH_UNAVAILABLE, state.speechError)
        assertFalse(state.speaking)
    }

    @Test
    fun dialogueSpeakResult_togglesReplay() {
        engine.outcome = TranslationOutcome.Success("Hello")
        val viewModel = createViewModel()
        viewModel.onDialogueVoiceResult(DialogueSide.SOURCE, "Привет")
        assertTrue(viewModel.uiState.value.dialogue.speaking)
        assertEquals(1, speaker.calls.size)

        viewModel.onDialogueSpeakResult()
        assertFalse(viewModel.uiState.value.dialogue.speaking)

        viewModel.onDialogueSpeakResult()
        assertTrue(viewModel.uiState.value.dialogue.speaking)
        assertEquals(2, speaker.calls.size)
        assertEquals(FakeTextSpeaker.Call("Hello", "en"), speaker.calls.last())
    }

    @Test
    fun dialogueOpened_resolvesAutoDetectSourceToConcreteLanguage() {
        repository =
            FakeSettingsRepository(
                AppSettings(sourceLanguageCode = "auto", targetLanguageCode = "en"),
            )
        detector.detectedCode = "de"
        engine.outcome = TranslationOutcome.Success("Hello")
        val viewModel = createViewModel()
        viewModel.onInputTextChange("Hallo")
        viewModel.onTranslate()

        viewModel.onDialogueOpened()

        val state = viewModel.uiState.value
        assertEquals("de", state.sourceLanguage.code)
        assertEquals("en", state.targetLanguage.code)
        assertEquals("de" to "en", repository.lastSavedLanguages)
    }

    @Test
    fun autoTranslateToggle_updatesStateAndPersists() {
        val viewModel = createViewModel()

        viewModel.onAutoTranslateAfterVoiceChange(true)

        assertTrue(viewModel.uiState.value.autoTranslateAfterVoice)
        assertEquals(true, repository.lastSavedAutoTranslateAfterVoice)
    }

    @Test
    fun speakInput_speaksTrimmedTextInSourceLanguage() {
        val viewModel = createViewModel()
        viewModel.onInputTextChange("  Привет  ")

        viewModel.onSpeakInput()

        assertEquals(FakeTextSpeaker.Call("Привет", "ru"), speaker.calls.single())
        assertEquals(SpeakTarget.INPUT, viewModel.uiState.value.speakingTarget)
        assertEquals(null, viewModel.uiState.value.speechError)
        assertTrue(viewModel.uiState.value.showInputSpeakButton)
    }

    @Test
    fun speakInput_blankInputDoesNothing() {
        val viewModel = createViewModel()
        viewModel.onInputTextChange("   ")

        viewModel.onSpeakInput()

        assertTrue(speaker.calls.isEmpty())
        assertEquals(null, viewModel.uiState.value.speakingTarget)
    }

    @Test
    fun speakResult_speaksTranslationInTargetLanguage() {
        engine.outcome = TranslationOutcome.Success("Hello")
        val viewModel = createViewModel()
        viewModel.onInputTextChange("Привет")
        viewModel.onTranslate()

        viewModel.onSpeakResult()

        assertEquals(FakeTextSpeaker.Call("Hello", "en"), speaker.calls.single())
        assertEquals(SpeakTarget.OUTPUT, viewModel.uiState.value.speakingTarget)
        assertTrue(viewModel.uiState.value.showResultSpeakButton)
    }

    @Test
    fun speakResult_withoutSuccessDoesNothing() {
        val viewModel = createViewModel()
        viewModel.onInputTextChange("Привет")

        viewModel.onSpeakResult()

        assertTrue(speaker.calls.isEmpty())
        assertEquals(null, viewModel.uiState.value.speakingTarget)
    }

    @Test
    fun speakingSameButtonTwice_stopsPlayback() {
        val viewModel = createViewModel()
        viewModel.onInputTextChange("Привет")
        viewModel.onSpeakInput()

        viewModel.onSpeakInput()

        assertEquals(1, speaker.calls.size)
        assertEquals(null, viewModel.uiState.value.speakingTarget)
        assertTrue(speaker.stopCalls > 0)
    }

    @Test
    fun speakingOtherButton_replacesPlayback() {
        engine.outcome = TranslationOutcome.Success("Hello")
        val viewModel = createViewModel()
        viewModel.onInputTextChange("Привет")
        viewModel.onTranslate()
        viewModel.onSpeakInput()

        viewModel.onSpeakResult()

        assertEquals(
            listOf(FakeTextSpeaker.Call("Привет", "ru"), FakeTextSpeaker.Call("Hello", "en")),
            speaker.calls,
        )
        assertEquals(SpeakTarget.OUTPUT, viewModel.uiState.value.speakingTarget)
    }

    @Test
    fun speechFinished_clearsSpeakingTarget() {
        val viewModel = createViewModel()
        viewModel.onInputTextChange("Привет")
        viewModel.onSpeakInput()
        assertEquals(SpeakTarget.INPUT, viewModel.uiState.value.speakingTarget)

        speaker.finishSpeaking()

        assertEquals(null, viewModel.uiState.value.speakingTarget)
    }

    @Test
    fun speechError_isShownAndDoesNotReplaceTranslationResult() {
        engine.outcome = TranslationOutcome.Success("Hello")
        speaker.speakError = AppError.SPEECH_UNAVAILABLE
        val viewModel = createViewModel()
        viewModel.onInputTextChange("Привет")
        viewModel.onTranslate()
        val scrollBefore = viewModel.uiState.value.resultScrollRequest

        viewModel.onSpeakResult()

        val state = viewModel.uiState.value
        assertEquals(AppError.SPEECH_UNAVAILABLE, state.speechError)
        assertEquals(TranslationState.Success("Hello"), state.translationState)
        assertEquals(null, state.speakingTarget)
        assertEquals(scrollBefore + 1, state.resultScrollRequest)
    }

    @Test
    fun changingText_stopsSpeakingAndClearsSpeechError() {
        val viewModel = createViewModel()
        viewModel.onInputTextChange("Привет")
        viewModel.onSpeakInput()
        assertEquals(SpeakTarget.INPUT, viewModel.uiState.value.speakingTarget)

        viewModel.onInputTextChange("Пока")

        assertEquals(null, viewModel.uiState.value.speakingTarget)
        assertTrue(speaker.stopCalls > 0)

        speaker.speakError = AppError.SPEECH_FAILED
        viewModel.onSpeakInput()
        assertEquals(AppError.SPEECH_FAILED, viewModel.uiState.value.speechError)

        viewModel.onClearInput()
        assertEquals(null, viewModel.uiState.value.speechError)
    }

    @Test
    fun changingLanguages_stopsSpeaking() {
        val viewModel = createViewModel()
        viewModel.onInputTextChange("Привет")
        viewModel.onSpeakInput()
        assertEquals(SpeakTarget.INPUT, viewModel.uiState.value.speakingTarget)

        viewModel.onLanguageSelected(forSource = false, language = LanguageCatalog.byCode("fr")!!)

        assertEquals(null, viewModel.uiState.value.speakingTarget)
    }

    @Test
    fun swap_stopsSpeaking() {
        engine.outcome = TranslationOutcome.Success("Hello")
        val viewModel = createViewModel()
        viewModel.onInputTextChange("Привет")
        viewModel.onTranslate()
        viewModel.onSpeakResult()

        viewModel.onSwapLanguages()

        assertEquals(null, viewModel.uiState.value.speakingTarget)
    }

    @Test
    fun translate_stopsSpeaking() {
        val viewModel = createViewModel()
        viewModel.onInputTextChange("Привет")
        viewModel.onSpeakInput()

        viewModel.onTranslate()

        assertEquals(null, viewModel.uiState.value.speakingTarget)
        assertTrue(speaker.stopCalls > 0)
    }

    @Test
    fun historyEntrySelected_stopsSpeaking() {
        val viewModel = createViewModel()
        viewModel.onInputTextChange("Привет")
        viewModel.onSpeakInput()

        viewModel.onHistoryEntrySelected(HistoryEntry(10L, "de", "fr", "Hallo", "Bonjour"))

        assertEquals(null, viewModel.uiState.value.speakingTarget)
    }

    @Test
    fun speakButtonModeChange_updatesStateAndPersists() {
        val viewModel = createViewModel()

        viewModel.onSpeakButtonModeChange(SpeakButtonMode.OUTPUT_ONLY)

        assertEquals(SpeakButtonMode.OUTPUT_ONLY, viewModel.uiState.value.speakButtonMode)
        assertEquals(SpeakButtonMode.OUTPUT_ONLY, repository.lastSavedSpeakButtonMode)
        viewModel.onInputTextChange("Привет")
        assertFalse(viewModel.uiState.value.showInputSpeakButton)
        assertEquals(SpeakButtonMode.OUTPUT_ONLY, viewModel.uiState.value.speakButtonMode)
    }

    @Test
    fun hidingActiveSpeakButton_stopsSpeaking() {
        val viewModel = createViewModel()
        viewModel.onInputTextChange("Привет")
        viewModel.onSpeakInput()
        assertEquals(SpeakTarget.INPUT, viewModel.uiState.value.speakingTarget)

        viewModel.onSpeakButtonModeChange(SpeakButtonMode.OUTPUT_ONLY)

        assertEquals(null, viewModel.uiState.value.speakingTarget)
        assertFalse(viewModel.uiState.value.showInputSpeakButton)
    }

    @Test
    fun speakButtons_areVisibleOnlyWhenModeAndContentAllow() {
        engine.outcome = TranslationOutcome.Success("Hello")
        val viewModel = createViewModel()
        viewModel.onInputTextChange("Привет")
        viewModel.onTranslate()

        assertTrue(viewModel.uiState.value.showInputSpeakButton)
        assertTrue(viewModel.uiState.value.showResultSpeakButton)

        viewModel.onSpeakButtonModeChange(SpeakButtonMode.INPUT_ONLY)
        assertTrue(viewModel.uiState.value.showInputSpeakButton)
        assertFalse(viewModel.uiState.value.showResultSpeakButton)

        viewModel.onSpeakButtonModeChange(SpeakButtonMode.OFF)
        assertFalse(viewModel.uiState.value.showInputSpeakButton)
        assertFalse(viewModel.uiState.value.showResultSpeakButton)
    }

    @Test
    fun uiLanguageChange_updatesStateAndPersists() {
        val viewModel = createViewModel()

        viewModel.onUiLanguageChange(UiLanguage.JAPANESE)

        assertEquals(UiLanguage.JAPANESE, viewModel.uiState.value.uiLanguage)
        assertEquals(UiLanguage.JAPANESE, repository.lastSavedUiLanguage)

        viewModel.onUiLanguageChange(UiLanguage.SYSTEM)

        assertEquals(UiLanguage.SYSTEM, viewModel.uiState.value.uiLanguage)
        assertEquals(UiLanguage.SYSTEM, repository.lastSavedUiLanguage)
    }

    @Test
    fun autoDetectSource_detectsLanguageAndTranslates() {
        repository =
            FakeSettingsRepository(
                AppSettings(sourceLanguageCode = "auto", targetLanguageCode = "en"),
            )
        detector.detectedCode = "de"
        engine.outcome = TranslationOutcome.Success("Hello")
        val viewModel = createViewModel()

        viewModel.onInputTextChange("Hallo")
        viewModel.onTranslate()

        assertEquals(listOf("Hallo"), detector.calls)
        assertEquals(FakeTranslationEngine.Call("Hallo", "de", "en"), engine.calls.single())
        val state = viewModel.uiState.value
        assertEquals("auto", state.sourceLanguage.code)
        assertEquals("de", state.lastDetectedSourceCode)
        assertEquals("de", state.effectiveSourceCode)
        assertEquals(TranslationState.Success("Hello"), state.translationState)
        val entry = historyRepository.entries.single()
        assertEquals("de", entry.sourceLanguageCode)
        assertEquals("en", entry.targetLanguageCode)
    }

    @Test
    fun autoDetectSource_failureShowsDetectError() {
        repository =
            FakeSettingsRepository(
                AppSettings(sourceLanguageCode = "auto", targetLanguageCode = "en"),
            )
        detector.detectedCode = null
        val viewModel = createViewModel()

        viewModel.onInputTextChange("???")
        viewModel.onTranslate()

        assertTrue(engine.calls.isEmpty())
        assertEquals(
            TranslationState.Error(AppError.LANGUAGE_DETECT_FAILED),
            viewModel.uiState.value.translationState,
        )
    }

    @Test
    fun autoDetectSource_sameAsTargetShowsDetectError() {
        repository =
            FakeSettingsRepository(
                AppSettings(sourceLanguageCode = "auto", targetLanguageCode = "en"),
            )
        detector.detectedCode = "en"
        val viewModel = createViewModel()

        viewModel.onInputTextChange("Hello")
        viewModel.onTranslate()

        assertTrue(engine.calls.isEmpty())
        assertEquals(
            TranslationState.Error(AppError.LANGUAGE_DETECT_FAILED),
            viewModel.uiState.value.translationState,
        )
    }

    @Test
    fun autoDetectSpeakInput_usesDetectedLanguage() {
        repository =
            FakeSettingsRepository(
                AppSettings(sourceLanguageCode = "auto", targetLanguageCode = "en"),
            )
        detector.detectedCode = "fr"
        val viewModel = createViewModel()

        viewModel.onInputTextChange("Bonjour")
        viewModel.onSpeakInput()

        assertEquals(listOf("Bonjour"), detector.calls)
        assertEquals(FakeTextSpeaker.Call("Bonjour", "fr"), speaker.calls.single())
        assertEquals(SpeakTarget.INPUT, viewModel.uiState.value.speakingTarget)
        assertEquals("fr", viewModel.uiState.value.lastDetectedSourceCode)
    }

    @Test
    fun autoDetectSpeakInput_failureShowsDetectError() {
        repository =
            FakeSettingsRepository(
                AppSettings(sourceLanguageCode = "auto", targetLanguageCode = "en"),
            )
        detector.detectedCode = null
        val viewModel = createViewModel()

        viewModel.onInputTextChange("???")
        viewModel.onSpeakInput()

        assertTrue(speaker.calls.isEmpty())
        assertEquals(AppError.LANGUAGE_DETECT_FAILED, viewModel.uiState.value.speechError)
    }

    @Test
    fun selectingAutoDetectSource_persistsAutoAndSkipsRecent() {
        val viewModel = createViewModel()

        viewModel.onLanguageSelected(
            forSource = true,
            language = LanguageCatalog.autoDetectLanguage,
        )

        val state = viewModel.uiState.value
        assertEquals("auto", state.sourceLanguage.code)
        assertEquals("en", state.targetLanguage.code)
        assertEquals("auto" to "en", repository.lastSavedLanguages)
        assertTrue(state.recentLanguageCodes.isEmpty())
        assertTrue(repository.lastSavedRecentLanguageCodes == null)
    }

    @Test
    fun selectingSourceEqualToTargetWhenAutoSource_picksOtherTarget() {
        repository =
            FakeSettingsRepository(
                AppSettings(sourceLanguageCode = "auto", targetLanguageCode = "en"),
            )
        val viewModel = createViewModel()

        viewModel.onLanguageSelected(forSource = true, language = LanguageCatalog.defaultTarget)

        val state = viewModel.uiState.value
        assertEquals("en", state.sourceLanguage.code)
        assertEquals("ru", state.targetLanguage.code)
        assertEquals("en" to "ru", repository.lastSavedLanguages)
    }

    @Test
    fun swapWithAutoSource_usesDetectedLanguageAsTarget() {
        repository =
            FakeSettingsRepository(
                AppSettings(sourceLanguageCode = "auto", targetLanguageCode = "en"),
            )
        detector.detectedCode = "de"
        val viewModel = createViewModel()
        viewModel.onInputTextChange("Hallo")
        viewModel.onTranslate()

        viewModel.onSwapLanguages()

        val state = viewModel.uiState.value
        assertEquals("en", state.sourceLanguage.code)
        assertEquals("de", state.targetLanguage.code)
        assertEquals("en" to "de", repository.lastSavedLanguages)
    }

    @Test
    fun refreshDownloadedModels_loadsKnownLanguagesInCatalogOrder() {
        models.downloaded += listOf("ru", "fr", "xx")
        val viewModel = createViewModel()

        viewModel.refreshDownloadedModels()

        val state = viewModel.uiState.value.downloadedModels
        assertFalse(state.loading)
        assertTrue(state.loaded)
        assertEquals(null, state.error)
        assertEquals(listOf("fr", "ru"), state.languages.map { it.code })
    }

    @Test
    fun refreshDownloadedModels_failureShowsErrorAndKeepsRetryPossible() {
        models.failListing = true
        val viewModel = createViewModel()

        viewModel.refreshDownloadedModels()

        var state = viewModel.uiState.value.downloadedModels
        assertFalse(state.loading)
        assertFalse(state.loaded)
        assertEquals(AppError.MODELS_LOAD_FAILED, state.error)

        models.failListing = false
        models.downloaded += "de"
        viewModel.refreshDownloadedModels()

        state = viewModel.uiState.value.downloadedModels
        assertTrue(state.loaded)
        assertEquals(null, state.error)
        assertEquals(listOf("de"), state.languages.map { it.code })
    }

    @Test
    fun deleteDownloadedModel_removesLanguageOnSuccess() {
        models.downloaded += listOf("ru", "de")
        val viewModel = createViewModel()
        viewModel.refreshDownloadedModels()
        val german = viewModel.uiState.value.downloadedModels.languages.first { it.code == "de" }

        viewModel.onDeleteDownloadedModel(german)

        val state = viewModel.uiState.value.downloadedModels
        assertEquals(listOf("de"), models.deletedCodes)
        assertEquals(listOf("ru"), state.languages.map { it.code })
        assertTrue(state.deletingCodes.isEmpty())
        assertEquals(null, state.error)
    }

    @Test
    fun deleteDownloadedModel_failureShowsErrorAndKeepsLanguage() {
        models.downloaded += "ru"
        models.failDeleteCodes += "ru"
        val viewModel = createViewModel()
        viewModel.refreshDownloadedModels()
        val russian = viewModel.uiState.value.downloadedModels.languages.single()

        viewModel.onDeleteDownloadedModel(russian)

        val state = viewModel.uiState.value.downloadedModels
        assertEquals(listOf("ru"), state.languages.map { it.code })
        assertTrue(state.deletingCodes.isEmpty())
        assertEquals(AppError.MODEL_DELETE_FAILED, state.error)
    }

    @Test
    fun deleteDownloadedModel_marksLanguageWhileDeleting() {
        models.downloaded += "ru"
        val gate = CompletableDeferred<Unit>()
        models.deleteGate = gate
        val viewModel = createViewModel()
        viewModel.refreshDownloadedModels()
        val russian = viewModel.uiState.value.downloadedModels.languages.single()

        viewModel.onDeleteDownloadedModel(russian)

        var state = viewModel.uiState.value.downloadedModels
        assertEquals(setOf("ru"), state.deletingCodes)
        assertTrue(state.isDeleting)
        assertEquals(listOf("ru"), state.languages.map { it.code })

        gate.complete(Unit)

        state = viewModel.uiState.value.downloadedModels
        assertTrue(state.deletingCodes.isEmpty())
        assertTrue(state.languages.isEmpty())
    }

    @Test
    fun deleteAllDownloadedModels_removesAllAndKeepsFailedOnes() {
        models.downloaded += listOf("ru", "de", "fr")
        models.failDeleteCodes += "de"
        val viewModel = createViewModel()
        viewModel.refreshDownloadedModels()

        viewModel.onDeleteAllDownloadedModels()

        val state = viewModel.uiState.value.downloadedModels
        assertFalse(state.deletingAll)
        assertEquals(setOf("ru", "de", "fr"), models.deletedCodes.toSet())
        assertEquals(listOf("de"), state.languages.map { it.code })
        assertEquals(AppError.MODEL_DELETE_FAILED, state.error)
    }

    @Test
    fun downloadModel_addsLanguageOnSuccess() {
        models.downloaded += "ru"
        val viewModel = createViewModel()
        viewModel.refreshDownloadedModels()
        val german = LanguageCatalog.byCode("de")!!

        viewModel.onDownloadModel(german)

        val state = viewModel.uiState.value.downloadedModels
        assertEquals(listOf("de"), models.downloadRequests)
        assertEquals(listOf("de", "ru"), state.languages.map { it.code })
        assertEquals(null, state.downloadingCode)
        assertEquals(null, state.error)
    }

    @Test
    fun downloadModel_failureSetsErrorAndKeepsList() {
        models.failDownloadCodes += "fr"
        val viewModel = createViewModel()
        viewModel.refreshDownloadedModels()
        val french = LanguageCatalog.byCode("fr")!!

        viewModel.onDownloadModel(french)

        val state = viewModel.uiState.value.downloadedModels
        assertTrue(state.languages.isEmpty())
        assertEquals(null, state.downloadingCode)
        assertEquals(AppError.MODEL_DOWNLOAD_FAILED, state.error)
    }

    @Test
    fun downloadModel_marksLanguageWhileDownloadingAndBlocksOtherActions() {
        models.downloaded += "ru"
        val gate = CompletableDeferred<Unit>()
        models.downloadGate = gate
        val viewModel = createViewModel()
        viewModel.refreshDownloadedModels()
        val french = LanguageCatalog.byCode("fr")!!
        val russian = LanguageCatalog.byCode("ru")!!

        viewModel.onDownloadModel(french)

        var state = viewModel.uiState.value.downloadedModels
        assertEquals("fr", state.downloadingCode)
        assertTrue(state.isBusy)
        assertTrue(state.languages.none { it.code == "fr" })

        viewModel.onDeleteDownloadedModel(russian)
        assertTrue(viewModel.uiState.value.downloadedModels.deletingCodes.isEmpty())

        gate.complete(Unit)

        state = viewModel.uiState.value.downloadedModels
        assertEquals(null, state.downloadingCode)
        assertFalse(state.isBusy)
        assertEquals(listOf("fr", "ru"), state.languages.map { it.code })
    }

    @Test
    fun downloadModel_ignoresEnglishBuiltInLanguage() {
        val viewModel = createViewModel()
        viewModel.refreshDownloadedModels()

        viewModel.onDownloadModel(LanguageCatalog.defaultTarget)

        assertTrue(models.downloadRequests.isEmpty())
        assertEquals(null, viewModel.uiState.value.downloadedModels.downloadingCode)
    }

    @Test
    fun deleteAllDownloadedModels_successClearsList() {
        models.downloaded += listOf("ru", "de")
        val viewModel = createViewModel()
        viewModel.refreshDownloadedModels()

        viewModel.onDeleteAllDownloadedModels()

        val state = viewModel.uiState.value.downloadedModels
        assertTrue(state.languages.isEmpty())
        assertFalse(state.deletingAll)
        assertEquals(null, state.error)
    }
}
