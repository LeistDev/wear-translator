package com.leistdev.weartranslator.model

import kotlinx.serialization.Serializable

@Serializable
data class HistoryEntry(
    val createdAtMillis: Long,
    val sourceLanguageCode: String,
    val targetLanguageCode: String,
    val sourceText: String,
    val translatedText: String,
    val favorite: Boolean = false,
)
