package com.leistdev.weartranslator.navigation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import androidx.wear.compose.material3.AppScaffold
import androidx.wear.compose.material3.MaterialTheme
import androidx.wear.compose.navigation3.rememberSwipeDismissableSceneStrategy
import com.leistdev.weartranslator.ui.languages.LanguagePickerScreen
import com.leistdev.weartranslator.ui.main.MainScreen
import com.leistdev.weartranslator.ui.main.TranslatorViewModel
import com.leistdev.weartranslator.ui.settings.SettingsScreen

@Composable
fun WearApp(viewModel: TranslatorViewModel) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val backStack = rememberNavBackStack(MainRoute)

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
                            onLanguageSelected = { language ->
                                viewModel.onLanguageSelected(route.forSource, language)
                                backStack.removeLastOrNull()
                            },
                            modifier = Modifier.fillMaxSize(),
                        )
                    }
                    entry<SettingsRoute> {
                        SettingsScreen(
                            voiceButtonEnabled = state.voiceButtonEnabled,
                            onVoiceButtonEnabledChange =
                                viewModel::onVoiceButtonEnabledChange,
                            modifier = Modifier.fillMaxSize(),
                        )
                    }
                },
        )
    }
}
