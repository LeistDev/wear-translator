package com.leistdev.weartranslator.data

import kotlinx.coroutines.CompletableDeferred

class FakeTranslationEngine : TranslationEngine {
    data class Call(
        val text: String,
        val sourceLanguageCode: String,
        val targetLanguageCode: String,
    )

    val calls = mutableListOf<Call>()
    var outcome: TranslationOutcome = TranslationOutcome.Success("translated")
    var announcesDownload: Boolean = false
    var gate: CompletableDeferred<Unit>? = null
    var closed: Boolean = false
        private set

    override suspend fun translate(
        text: String,
        sourceLanguageCode: String,
        targetLanguageCode: String,
        onDownloadingModel: () -> Unit,
    ): TranslationOutcome {
        calls += Call(text, sourceLanguageCode, targetLanguageCode)
        if (announcesDownload) {
            onDownloadingModel()
        }
        gate?.await()
        return outcome
    }

    override fun close() {
        closed = true
    }
}
