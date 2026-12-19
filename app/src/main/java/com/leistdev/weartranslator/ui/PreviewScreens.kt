package com.leistdev.weartranslator.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.wear.compose.material3.AppScaffold
import androidx.wear.compose.material3.MaterialTheme
import androidx.wear.compose.ui.tooling.preview.WearPreviewDevices
import androidx.wear.compose.ui.tooling.preview.WearPreviewFontScales
import com.leistdev.weartranslator.data.LanguageCatalog
import com.leistdev.weartranslator.model.AppError
import com.leistdev.weartranslator.ui.about.AboutScreen
import com.leistdev.weartranslator.ui.about.LicenseScreen
import com.leistdev.weartranslator.ui.languages.LanguagePickerScreen
import com.leistdev.weartranslator.ui.main.MainScreenContent
import com.leistdev.weartranslator.ui.main.TranslationState
import com.leistdev.weartranslator.ui.main.TranslatorUiState
import com.leistdev.weartranslator.ui.settings.SettingsScreen
import com.leistdev.weartranslator.ui.theme.TranslatorTheme

@WearPreviewDevices
@WearPreviewFontScales
@Composable
fun MainScreenIdlePreview() {
    PreviewScaffold {
        MainScreenContent(
            state = TranslatorUiState(inputText = "Hello"),
            onInputTextChange = {},
            onClearInput = {},
            onPickLanguage = {},
            onSwapLanguages = {},
            onTranslate = {},
            onVoiceClick = {},
            onSettingsClick = {},
            modifier = Modifier.fillMaxSize(),
        )
    }
}

@WearPreviewDevices
@WearPreviewFontScales
@Composable
fun MainScreenResultPreview() {
    PreviewScaffold {
        MainScreenContent(
            state =
                TranslatorUiState(
                    inputText = "Привет, как дела?",
                    translationState = TranslationState.Success("Hi, how are you?"),
                ),
            onInputTextChange = {},
            onClearInput = {},
            onPickLanguage = {},
            onSwapLanguages = {},
            onTranslate = {},
            onVoiceClick = {},
            onSettingsClick = {},
            modifier = Modifier.fillMaxSize(),
        )
    }
}

@WearPreviewDevices
@WearPreviewFontScales
@Composable
fun MainScreenErrorPreview() {
    PreviewScaffold {
        MainScreenContent(
            state =
                TranslatorUiState(
                    inputText = "Hello",
                    translationState = TranslationState.Error(AppError.NO_INTERNET),
                ),
            onInputTextChange = {},
            onClearInput = {},
            onPickLanguage = {},
            onSwapLanguages = {},
            onTranslate = {},
            onVoiceClick = {},
            onSettingsClick = {},
            modifier = Modifier.fillMaxSize(),
        )
    }
}

@WearPreviewDevices
@WearPreviewFontScales
@Composable
fun LanguagePickerPreview() {
    PreviewScaffold {
        LanguagePickerScreen(
            forSource = true,
            selectedLanguage = LanguageCatalog.defaultSource,
            onLanguageSelected = {},
            modifier = Modifier.fillMaxSize(),
        )
    }
}

@WearPreviewDevices
@WearPreviewFontScales
@Composable
fun SettingsPreview() {
    PreviewScaffold {
        SettingsScreen(
            voiceButtonEnabled = true,
            onVoiceButtonEnabledChange = {},
            modifier = Modifier.fillMaxSize(),
        )
    }
}

@WearPreviewDevices
@WearPreviewFontScales
@Composable
fun AboutPreview() {
    PreviewScaffold {
        AboutScreen(
            onOpenSource = {},
            onOpenLicense = {},
            modifier = Modifier.fillMaxSize(),
        )
    }
}

@WearPreviewDevices
@WearPreviewFontScales
@Composable
fun LicensePreview() {
    PreviewScaffold {
        LicenseScreen(modifier = Modifier.fillMaxSize())
    }
}

@Composable
private fun PreviewScaffold(content: @Composable () -> Unit) {
    TranslatorTheme {
        AppScaffold(
            modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background),
        ) {
            content()
        }
    }
}
