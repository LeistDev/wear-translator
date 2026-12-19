package com.leistdev.weartranslator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.wear.compose.foundation.LocalAmbientModeManager
import androidx.wear.compose.foundation.rememberAmbientModeManager
import com.leistdev.weartranslator.navigation.WearApp
import com.leistdev.weartranslator.ui.ProvideUiLanguage
import com.leistdev.weartranslator.ui.main.TranslatorViewModel
import com.leistdev.weartranslator.ui.theme.TranslatorTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val container = (application as TranslatorApp).container
        setContent {
            TranslatorTheme {
                val viewModel: TranslatorViewModel =
                    viewModel(
                        factory =
                            TranslatorViewModel.factory(
                                container.settingsRepository,
                                container.historyRepository,
                                container.translationEngine,
                                container.textSpeaker,
                                container.translationModels,
                                container.languageDetector,
                            ),
                    )
                val state by viewModel.uiState.collectAsStateWithLifecycle()
                CompositionLocalProvider(
                    LocalAmbientModeManager provides rememberAmbientModeManager(),
                ) {
                    ProvideUiLanguage(state.uiLanguage) { WearApp(viewModel) }
                }
            }
        }
    }
}
