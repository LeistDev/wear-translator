package com.leistdev.weartranslator.ui.main

import com.leistdev.weartranslator.data.FakeSettingsRepository
import com.leistdev.weartranslator.data.FakeTranslationEngine
import com.leistdev.weartranslator.data.TranslationOutcome
import com.leistdev.weartranslator.model.AppError
import com.leistdev.weartranslator.model.AppSettings
import com.leistdev.weartranslator.model.LanguageCatalog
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
    private lateinit var engine: FakeTranslationEngine

    @Before
    fun setUp() {
        Dispatchers.setMain(dispatcher)
        repository = FakeSettingsRepository()
        engine = FakeTranslationEngine()
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    private fun createViewModel() = TranslatorViewModel(repository, engine)

    @Test
    fun initialState_usesDefaults() {
        val viewModel = createViewModel()
        val state = viewModel.uiState.value

        assertEquals("ru", state.sourceLanguage.code)
        assertEquals("en", state.targetLanguage.code)
        assertTrue(state.voiceButtonEnabled)
        assertEquals("", state.inputText)
        assertEquals(TranslationState.Idle, state.translationState)
        assertFalse(state.canTranslate)
    }

    @Test
    fun persistedSettings_areLoaded() {
        repository = FakeSettingsRepository(AppSettings("de", "fr", voiceButtonEnabled = false))

        val state = createViewModel().uiState.value

        assertEquals("de", state.sourceLanguage.code)
        assertEquals("fr", state.targetLanguage.code)
        assertFalse(state.voiceButtonEnabled)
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
        assertEquals(
            FakeTranslationEngine.Call("Hello", "ru", "en"),
            engine.calls.single(),
        )

        gate.complete(Unit)

        assertEquals(
            TranslationState.Success("translated"),
            viewModel.uiState.value.translationState,
        )
    }

    @Test
    fun translate_announcesModelDownloading() {
        val gate = CompletableDeferred<Unit>()
        engine.gate = gate
        engine.announcesDownload = true
        val viewModel = createViewModel()

        viewModel.onInputTextChange("Hi")
        viewModel.onTranslate()

        assertEquals(
            TranslationState.DownloadingModel,
            viewModel.uiState.value.translationState,
        )
        assertFalse(viewModel.uiState.value.canTranslate)

        gate.complete(Unit)

        assertEquals(
            TranslationState.Success("translated"),
            viewModel.uiState.value.translationState,
        )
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
    fun voiceResult_putsTextIntoInputAndClearsResult() {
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
}
