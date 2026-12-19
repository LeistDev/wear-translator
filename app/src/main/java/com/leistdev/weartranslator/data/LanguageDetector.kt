package com.leistdev.weartranslator.data

/** Detects the source language of a text on device using ML Kit Language Identification. */
interface LanguageDetector {
    /** Returns a BCP-47 code from [LanguageCatalog], or null when it cannot be determined. */
    suspend fun detectLanguageCode(text: String): String?
}

/** Maps raw ML Kit language identification tags to codes supported by the translation catalog. */
fun normalizeDetectedLanguageCode(raw: String?): String? {
    if (raw.isNullOrBlank()) return null
    val primary = raw.trim().substringBefore('-').lowercase()
    if (primary == "und") return null
    val mapped =
        when (primary) {
            "fil" -> "tl"
            "iw" -> "he"
            "in" -> "id"
            "nb" -> "no"
            "cmn" -> "zh"
            else -> primary
        }
    return LanguageCatalog.byCode(mapped)?.code
}
