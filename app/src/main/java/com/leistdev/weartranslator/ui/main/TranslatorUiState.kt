package com.leistdev.weartranslator.ui.main

import com.leistdev.weartranslator.data.LanguageCatalog
import com.leistdev.weartranslator.model.AppError
import com.leistdev.weartranslator.model.HapticStrength
import com.leistdev.weartranslator.model.HistoryEntry
import com.leistdev.weartranslator.model.Language
import com.leistdev.weartranslator.model.SpeakButtonMode
import com.leistdev.weartranslator.model.UiLanguage

sealed interface TranslationState {
    data object Idle : TranslationState

    data object DownloadingModel : TranslationState

    data object Translating : TranslationState

    data class Success(val translatedText: String) : TranslationState

    data class Error(val error: AppError) : TranslationState
}

/** Which speak button is currently playing. */
enum class SpeakTarget {
    INPUT,
    OUTPUT,
}

/** Which language button is used in the dialogue screen. */
enum class DialogueSide {
    SOURCE,
    TARGET,
}

/** State of the two-way dialogue screen. */
data class DialogueState(
    val busySide: DialogueSide? = null,
    val downloadingModel: Boolean = false,
    val speaking: Boolean = false,
    val sourceText: String = "",
    val translatedText: String = "",
    val translatedLanguageCode: String? = null,
    val error: AppError? = null,
    val speechError: AppError? = null,
    val resultScrollRequest: Int = 0,
) {
    val isBusy: Boolean
        get() = busySide != null

    val hasResult: Boolean
        get() = translatedText.isNotBlank()
}

/** State of the downloaded-models management screen. */
data class DownloadedModelsState(
    val loading: Boolean = false,
    val loaded: Boolean = false,
    val languages: List<Language> = emptyList(),
    val deletingCodes: Set<String> = emptySet(),
    val deletingAll: Boolean = false,
    val downloadingCode: String? = null,
    val error: AppError? = null,
) {
    val isDeleting: Boolean
        get() = deletingAll || deletingCodes.isNotEmpty()

    val isBusy: Boolean
        get() = isDeleting || downloadingCode != null
}

data class TranslatorUiState(
    val sourceLanguage: Language = LanguageCatalog.defaultSource,
    val targetLanguage: Language = LanguageCatalog.defaultTarget,
    val voiceButtonEnabled: Boolean = true,
    val dialogueButtonEnabled: Boolean = true,
    val hapticsEnabled: Boolean = true,
    val hapticStrength: HapticStrength = HapticStrength.DEFAULT,
    val autoTranslateAfterVoice: Boolean = false,
    val speakButtonMode: SpeakButtonMode = SpeakButtonMode.DEFAULT,
    val uiLanguage: UiLanguage = UiLanguage.DEFAULT,
    val recentLanguageCodes: List<String> = emptyList(),
    val favoriteLanguageCodes: List<String> = emptyList(),
    val history: List<HistoryEntry> = emptyList(),
    val inputText: String = "",
    val translationState: TranslationState = TranslationState.Idle,
    val speechError: AppError? = null,
    val speakingTarget: SpeakTarget? = null,
    val lastDetectedSourceCode: String? = null,
    val dialogue: DialogueState = DialogueState(),
    val downloadedModels: DownloadedModelsState = DownloadedModelsState(),
    val resultScrollRequest: Int = 0,
) {
    val isBusy: Boolean
        get() =
            translationState is TranslationState.DownloadingModel ||
                translationState is TranslationState.Translating

    val canTranslate: Boolean
        get() = inputText.isNotBlank() && !isBusy

    val showInputSpeakButton: Boolean
        get() = speakButtonMode.showsInput && inputText.isNotBlank()

    val showResultSpeakButton: Boolean
        get() =
            speakButtonMode.showsOutput &&
                (translationState as? TranslationState.Success)?.translatedText?.isNotBlank() == true

    /** Concrete source language used for the last result, resolving auto-detect when needed. */
    val effectiveSourceCode: String?
        get() =
            if (sourceLanguage.code == LanguageCatalog.AUTO_DETECT_CODE) {
                lastDetectedSourceCode
            } else {
                sourceLanguage.code
            }

    /** History record matching the currently displayed successful translation, if any. */
    val currentResultEntry: HistoryEntry?
        get() {
            val success = translationState as? TranslationState.Success ?: return null
            val sourceCode = effectiveSourceCode ?: return null
            val sourceText = inputText.trim()
            return history.firstOrNull {
                it.sourceLanguageCode == sourceCode &&
                    it.targetLanguageCode == targetLanguage.code &&
                    it.sourceText == sourceText &&
                    it.translatedText == success.translatedText
            }
        }

    val isResultFavorite: Boolean
        get() = currentResultEntry?.favorite == true

    val favoriteTranslations: List<HistoryEntry>
        get() = history.filter { it.favorite }
}
