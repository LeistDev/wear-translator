package com.leistdev.weartranslator.data

import com.leistdev.weartranslator.model.AppError

sealed interface TranslationOutcome {
    data class Success(val translatedText: String) : TranslationOutcome

    data class Failure(val error: AppError) : TranslationOutcome
}

interface TranslationEngine {
    suspend fun translate(
        text: String,
        sourceLanguageCode: String,
        targetLanguageCode: String,
        onDownloadingModel: () -> Unit,
    ): TranslationOutcome

    fun close() = Unit
}
