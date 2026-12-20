package com.leistdev.weartranslator.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.wear.compose.material3.AppScaffold
import androidx.wear.compose.material3.MaterialTheme
import androidx.wear.compose.ui.tooling.preview.WearPreviewDevices
import androidx.wear.compose.ui.tooling.preview.WearPreviewFontScales
import com.leistdev.weartranslator.R
import com.leistdev.weartranslator.data.LanguageCatalog
import com.leistdev.weartranslator.model.AppError
import com.leistdev.weartranslator.model.HapticStrength
import com.leistdev.weartranslator.model.HistoryEntry
import com.leistdev.weartranslator.model.SpeakButtonMode
import com.leistdev.weartranslator.model.UiLanguage
import com.leistdev.weartranslator.ui.about.AboutScreen
import com.leistdev.weartranslator.ui.about.LicenseScreen
import com.leistdev.weartranslator.ui.dialogue.DialogueScreen
import com.leistdev.weartranslator.ui.history.FavoritesScreen
import com.leistdev.weartranslator.ui.history.HistoryScreen
import com.leistdev.weartranslator.ui.languages.LanguagePickerScreen
import com.leistdev.weartranslator.ui.main.DialogueState
import com.leistdev.weartranslator.ui.main.DownloadedModelsState
import com.leistdev.weartranslator.ui.main.FullscreenResultScreen
import com.leistdev.weartranslator.ui.main.MainScreenContent
import com.leistdev.weartranslator.ui.main.TranslationState
import com.leistdev.weartranslator.ui.main.TranslatorUiState
import com.leistdev.weartranslator.ui.models.ConfirmModelDeletionDialog
import com.leistdev.weartranslator.ui.models.ModelsScreen
import com.leistdev.weartranslator.ui.settings.HapticStrengthDialog
import com.leistdev.weartranslator.ui.settings.SettingsScreen
import com.leistdev.weartranslator.ui.settings.SpeakButtonModeDialog
import com.leistdev.weartranslator.ui.settings.UiLanguageDialog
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
            onSpeakInput = {},
            onSpeakResult = {},
            onToggleResultFavorite = {},
            onExpandResult = {},
            onDialogueClick = {},
            onHistoryClick = {},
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
            onSpeakInput = {},
            onSpeakResult = {},
            onToggleResultFavorite = {},
            onExpandResult = {},
            onDialogueClick = {},
            onHistoryClick = {},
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
            onSpeakInput = {},
            onSpeakResult = {},
            onToggleResultFavorite = {},
            onExpandResult = {},
            onDialogueClick = {},
            onHistoryClick = {},
            onSettingsClick = {},
            modifier = Modifier.fillMaxSize(),
        )
    }
}

@WearPreviewDevices
@WearPreviewFontScales
@Composable
fun MainScreenSpeechErrorPreview() {
    PreviewScaffold {
        MainScreenContent(
            state =
                TranslatorUiState(
                    inputText = "Привет, как дела?",
                    translationState = TranslationState.Success("Hi, how are you?"),
                    speechError = AppError.SPEECH_UNAVAILABLE,
                ),
            onInputTextChange = {},
            onClearInput = {},
            onPickLanguage = {},
            onSwapLanguages = {},
            onTranslate = {},
            onVoiceClick = {},
            onSpeakInput = {},
            onSpeakResult = {},
            onToggleResultFavorite = {},
            onExpandResult = {},
            onDialogueClick = {},
            onHistoryClick = {},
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
            recentLanguages =
                listOfNotNull(
                    LanguageCatalog.byCode("fr"),
                    LanguageCatalog.byCode("de"),
                ),
            favoriteLanguages = listOfNotNull(LanguageCatalog.byCode("en")),
            onLanguageSelected = {},
            onToggleFavorite = {},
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
            autoTranslateAfterVoice = false,
            onAutoTranslateAfterVoiceChange = {},
            modifier = Modifier.fillMaxSize(),
        )
    }
}

@WearPreviewDevices
@WearPreviewFontScales
@Composable
fun SettingsSpeakModeDialogPreview() {
    PreviewScaffold {
        SpeakButtonModeDialog(
            selectedMode = SpeakButtonMode.BOTH,
            onModeSelected = {},
            onDismiss = {},
        )
    }
}

@WearPreviewDevices
@WearPreviewFontScales
@Composable
fun SettingsUiLanguageDialogPreview() {
    PreviewScaffold {
        UiLanguageDialog(
            selectedLanguage = UiLanguage.SYSTEM,
            onLanguageSelected = {},
            onDismiss = {},
        )
    }
}

@WearPreviewDevices
@WearPreviewFontScales
@Composable
fun SettingsHapticStrengthDialogPreview() {
    PreviewScaffold {
        HapticStrengthDialog(
            selectedStrength = HapticStrength.MEDIUM,
            onStrengthSelected = {},
            onDismiss = {},
        )
    }
}

@WearPreviewDevices
@WearPreviewFontScales
@Composable
fun DialoguePreview() {
    PreviewScaffold {
        DialogueScreen(
            state =
                DialogueState(
                    sourceText = "Привет, как дела?",
                    translatedText = "Hi, how are you?",
                    translatedLanguageCode = "en",
                ),
            sourceLanguage = LanguageCatalog.defaultSource,
            targetLanguage = LanguageCatalog.defaultTarget,
            onVoiceResult = { _, _ -> },
            onVoiceUnavailable = {},
            onSpeakResult = {},
            onSwapLanguages = {},
            modifier = Modifier.fillMaxSize(),
        )
    }
}

@WearPreviewDevices
@WearPreviewFontScales
@Composable
fun FullscreenTranslationPreview() {
    PreviewScaffold {
        FullscreenResultScreen(
            translatedText = "Hi, how are you?",
            isSpeaking = false,
            showSpeakButton = true,
            onSpeakClick = {},
            modifier = Modifier.fillMaxSize(),
        )
    }
}

@WearPreviewDevices
@WearPreviewFontScales
@Composable
fun ModelsEmptyPreview() {
    PreviewScaffold {
        ModelsScreen(
            state = DownloadedModelsState(loaded = true),
            onRefresh = {},
            onDownloadLanguage = {},
            onDeleteLanguage = {},
            onDeleteAll = {},
            modifier = Modifier.fillMaxSize(),
        )
    }
}

@WearPreviewDevices
@WearPreviewFontScales
@Composable
fun ModelsListPreview() {
    PreviewScaffold {
        ModelsScreen(
            state =
                DownloadedModelsState(
                    loaded = true,
                    languages =
                        listOfNotNull(
                            LanguageCatalog.byCode("ru"),
                            LanguageCatalog.byCode("de"),
                        ),
                ),
            onRefresh = {},
            onDownloadLanguage = {},
            onDeleteLanguage = {},
            onDeleteAll = {},
            modifier = Modifier.fillMaxSize(),
        )
    }
}

@WearPreviewDevices
@WearPreviewFontScales
@Composable
fun ModelsDeleteDialogPreview() {
    PreviewScaffold {
        ConfirmModelDeletionDialog(
            title = stringResource(R.string.delete_model_title, "Русский"),
            text = stringResource(R.string.delete_model_text),
            onConfirm = {},
            onDismiss = {},
        )
    }
}

@WearPreviewDevices
@WearPreviewFontScales
@Composable
fun HistoryEmptyPreview() {
    PreviewScaffold {
        HistoryScreen(
            history = emptyList(),
            onEntryClick = {},
            onClearHistory = {},
            onToggleFavorite = {},
            onFavoritesClick = {},
            modifier = Modifier.fillMaxSize(),
        )
    }
}

@WearPreviewDevices
@WearPreviewFontScales
@Composable
fun HistoryListPreview() {
    PreviewScaffold {
        HistoryScreen(
            history =
                listOf(
                    HistoryEntry(
                        createdAtMillis = 2L,
                        sourceLanguageCode = "ru",
                        targetLanguageCode = "en",
                        sourceText = "Привет, как дела?",
                        translatedText = "Hi, how are you?",
                    ),
                    HistoryEntry(
                        createdAtMillis = 1L,
                        sourceLanguageCode = "en",
                        targetLanguageCode = "ru",
                        sourceText = "Thank you",
                        translatedText = "Спасибо",
                    ),
                ),
            onEntryClick = {},
            onClearHistory = {},
            onToggleFavorite = {},
            onFavoritesClick = {},
            modifier = Modifier.fillMaxSize(),
        )
    }
}

@WearPreviewDevices
@WearPreviewFontScales
@Composable
fun FavoritesEmptyPreview() {
    PreviewScaffold {
        FavoritesScreen(
            favorites = emptyList(),
            onEntryClick = {},
            onToggleFavorite = {},
            modifier = Modifier.fillMaxSize(),
        )
    }
}

@WearPreviewDevices
@WearPreviewFontScales
@Composable
fun FavoritesListPreview() {
    PreviewScaffold {
        FavoritesScreen(
            favorites =
                listOf(
                    HistoryEntry(
                        createdAtMillis = 2L,
                        sourceLanguageCode = "ru",
                        targetLanguageCode = "en",
                        sourceText = "Привет, как дела?",
                        translatedText = "Hi, how are you?",
                        favorite = true,
                    ),
                    HistoryEntry(
                        createdAtMillis = 1L,
                        sourceLanguageCode = "en",
                        targetLanguageCode = "ru",
                        sourceText = "Thank you",
                        translatedText = "Спасибо",
                        favorite = true,
                    ),
                ),
            onEntryClick = {},
            onToggleFavorite = {},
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
