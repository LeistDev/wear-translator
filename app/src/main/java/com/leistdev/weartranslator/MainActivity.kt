package com.leistdev.weartranslator

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.wear.compose.foundation.LocalAmbientModeManager
import androidx.wear.compose.foundation.rememberAmbientModeManager
import com.leistdev.weartranslator.navigation.WearApp
import com.leistdev.weartranslator.ui.ProvideUiLanguage
import com.leistdev.weartranslator.ui.main.TranslatorViewModel
import com.leistdev.weartranslator.ui.theme.TranslatorTheme

class MainActivity : ComponentActivity() {
    private var openDialogueRequest by mutableIntStateOf(0)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        handleIntent(intent)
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
                                container.hapticFeedback,
                            ),
                    )
                val state by viewModel.uiState.collectAsStateWithLifecycle()
                CompositionLocalProvider(
                    LocalAmbientModeManager provides rememberAmbientModeManager(),
                ) {
                    ProvideUiLanguage(state.uiLanguage) {
                        WearApp(viewModel, openDialogueRequest)
                    }
                }
            }
        }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        setIntent(intent)
        handleIntent(intent)
    }

    private fun handleIntent(intent: Intent?) {
        if (intent?.getBooleanExtra(EXTRA_OPEN_DIALOGUE, false) == true) {
            intent.removeExtra(EXTRA_OPEN_DIALOGUE)
            openDialogueRequest += 1
        }
    }

    companion object {
        const val EXTRA_OPEN_DIALOGUE = "com.leistdev.weartranslator.extra.OPEN_DIALOGUE"
    }
}
