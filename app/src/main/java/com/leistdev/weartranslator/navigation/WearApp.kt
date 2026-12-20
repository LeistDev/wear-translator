package com.leistdev.weartranslator.navigation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalUriHandler
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LifecycleEventEffect
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import androidx.wear.compose.material3.AppScaffold
import androidx.wear.compose.material3.MaterialTheme
import androidx.wear.compose.navigation3.rememberSwipeDismissableSceneStrategy
import com.leistdev.weartranslator.data.LanguageCatalog
import com.leistdev.weartranslator.ui.about.AboutScreen
import com.leistdev.weartranslator.ui.about.LicenseScreen
import com.leistdev.weartranslator.ui.dialogue.DialogueScreen
import com.leistdev.weartranslator.ui.history.FavoritesScreen
import com.leistdev.weartranslator.ui.history.HistoryScreen
import com.leistdev.weartranslator.ui.languages.LanguagePickerScreen
import com.leistdev.weartranslator.ui.main.FullscreenResultScreen
import com.leistdev.weartranslator.ui.main.MainScreen
import com.leistdev.weartranslator.ui.main.SpeakTarget
import com.leistdev.weartranslator.ui.main.TranslationState
import com.leistdev.weartranslator.ui.main.TranslatorViewModel
import com.leistdev.weartranslator.ui.models.ModelsScreen
import com.leistdev.weartranslator.ui.settings.SettingsScreen

private const val GITHUB_URL = "https://github.com/LeistDev/wear-translator"

@Composable
fun WearApp(viewModel: TranslatorViewModel, openDialogueRequest: Int = 0) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val backStack = rememberNavBackStack(MainRoute)
    val uriHandler = LocalUriHandler.current
    val recentLanguages = state.recentLanguageCodes.mapNotNull { LanguageCatalog.byCode(it) }
    val favoriteLanguages = state.favoriteLanguageCodes.mapNotNull { LanguageCatalog.byCode(it) }

    fun returnToMain() {
        while (backStack.size > 1) {
            backStack.removeLastOrNull()
        }
    }

    LifecycleEventEffect(Lifecycle.Event.ON_STOP) { viewModel.stopSpeaking() }

    LaunchedEffect(openDialogueRequest) {
        if (openDialogueRequest > 0 && backStack.lastOrNull() != DialogueRoute) {
            viewModel.onDialogueOpened()
            backStack.add(DialogueRoute)
        }
    }

    AppScaffold(
        modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background),
    ) {
        NavDisplay(
            backStack = backStack,
            onBack = { backStack.removeLastOrNull() },
            sceneStrategies = listOf(rememberSwipeDismissableSceneStrategy()),
            entryProvider =
                entryProvider {
                    entry<MainRoute> {
                        MainScreen(
                            state = state,
                            onInputTextChange = viewModel::onInputTextChange,
                            onClearInput = viewModel::onClearInput,
                            onPickLanguage = { forSource ->
                                backStack.add(LanguagePickerRoute(forSource))
                            },
                            onSwapLanguages = viewModel::onSwapLanguages,
                            onTranslate = viewModel::onTranslate,
                            onVoiceResult = viewModel::onVoiceResult,
                            onVoiceUnavailable = viewModel::onVoiceUnavailable,
                            onSpeakInput = viewModel::onSpeakInput,
                            onSpeakResult = viewModel::onSpeakResult,
                            onToggleResultFavorite = viewModel::onToggleResultFavorite,
                            onExpandResult = { backStack.add(FullscreenResultRoute) },
                            onDialogueClick = {
                                viewModel.onDialogueOpened()
                                backStack.add(DialogueRoute)
                            },
                            onHistoryClick = { backStack.add(HistoryRoute) },
                            onSettingsClick = { backStack.add(SettingsRoute) },
                            modifier = Modifier.fillMaxSize(),
                        )
                    }
                    entry<LanguagePickerRoute> { route ->
                        LanguagePickerScreen(
                            forSource = route.forSource,
                            selectedLanguage =
                                if (route.forSource) state.sourceLanguage
                                else state.targetLanguage,
                            recentLanguages = recentLanguages,
                            favoriteLanguages = favoriteLanguages,
                            onLanguageSelected = { language ->
                                viewModel.onLanguageSelected(route.forSource, language)
                                backStack.removeLastOrNull()
                            },
                            onToggleFavorite = viewModel::onToggleFavorite,
                            modifier = Modifier.fillMaxSize(),
                        )
                    }
                    entry<DialogueRoute> {
                        DialogueScreen(
                            state = state.dialogue,
                            sourceLanguage = state.sourceLanguage,
                            targetLanguage = state.targetLanguage,
                            onVoiceResult = viewModel::onDialogueVoiceResult,
                            onVoiceUnavailable = viewModel::onDialogueVoiceUnavailable,
                            onSpeakResult = viewModel::onDialogueSpeakResult,
                            onSwapLanguages = viewModel::onSwapLanguages,
                            modifier = Modifier.fillMaxSize(),
                        )
                    }
                    entry<HistoryRoute> {
                        HistoryScreen(
                            history = state.history,
                            onEntryClick = { entry ->
                                viewModel.onHistoryEntrySelected(entry)
                                returnToMain()
                            },
                            onClearHistory = viewModel::onClearHistory,
                            onToggleFavorite = viewModel::onToggleHistoryFavorite,
                            onFavoritesClick = { backStack.add(FavoritesRoute) },
                            modifier = Modifier.fillMaxSize(),
                        )
                    }
                    entry<FavoritesRoute> {
                        FavoritesScreen(
                            favorites = state.favoriteTranslations,
                            onEntryClick = { entry ->
                                viewModel.onHistoryEntrySelected(entry)
                                returnToMain()
                            },
                            onToggleFavorite = viewModel::onToggleHistoryFavorite,
                            modifier = Modifier.fillMaxSize(),
                        )
                    }
                    entry<FullscreenResultRoute> {
                        val translatedText =
                            (state.translationState as? TranslationState.Success)
                                ?.translatedText
                                .orEmpty()
                        FullscreenResultScreen(
                            translatedText = translatedText,
                            isSpeaking = state.speakingTarget == SpeakTarget.OUTPUT,
                            showSpeakButton = state.showResultSpeakButton,
                            onSpeakClick = viewModel::onSpeakResult,
                            modifier = Modifier.fillMaxSize(),
                        )
                    }
                    entry<SettingsRoute> {
                        SettingsScreen(
                            voiceButtonEnabled = state.voiceButtonEnabled,
                            onVoiceButtonEnabledChange =
                                viewModel::onVoiceButtonEnabledChange,
                            dialogueButtonEnabled = state.dialogueButtonEnabled,
                            onDialogueButtonEnabledChange =
                                viewModel::onDialogueButtonEnabledChange,
                            hapticsEnabled = state.hapticsEnabled,
                            onHapticsEnabledChange = viewModel::onHapticsEnabledChange,
                            hapticStrength = state.hapticStrength,
                            onHapticStrengthChange = viewModel::onHapticStrengthChange,
                            autoTranslateAfterVoice = state.autoTranslateAfterVoice,
                            onAutoTranslateAfterVoiceChange =
                                viewModel::onAutoTranslateAfterVoiceChange,
                            speakButtonMode = state.speakButtonMode,
                            onSpeakButtonModeChange = viewModel::onSpeakButtonModeChange,
                            uiLanguage = state.uiLanguage,
                            onUiLanguageChange = viewModel::onUiLanguageChange,
                            onModelsClick = {
                                viewModel.refreshDownloadedModels()
                                backStack.add(ModelsRoute)
                            },
                            onAboutClick = { backStack.add(AboutRoute) },
                            modifier = Modifier.fillMaxSize(),
                        )
                    }
                    entry<ModelsRoute> {
                        ModelsScreen(
                            state = state.downloadedModels,
                            onRefresh = viewModel::refreshDownloadedModels,
                            onDownloadLanguage = viewModel::onDownloadModel,
                            onDeleteLanguage = viewModel::onDeleteDownloadedModel,
                            onDeleteAll = viewModel::onDeleteAllDownloadedModels,
                            modifier = Modifier.fillMaxSize(),
                        )
                    }
                    entry<AboutRoute> {
                        AboutScreen(
                            onOpenSource = {
                                try {
                                    uriHandler.openUri(GITHUB_URL)
                                } catch (_: Exception) {
                                    // No browser on the watch; the link is only a convenience.
                                }
                            },
                            onOpenLicense = { backStack.add(LicenseRoute) },
                            modifier = Modifier.fillMaxSize(),
                        )
                    }
                    entry<LicenseRoute> {
                        LicenseScreen(modifier = Modifier.fillMaxSize())
                    }
                },
        )
    }
}
