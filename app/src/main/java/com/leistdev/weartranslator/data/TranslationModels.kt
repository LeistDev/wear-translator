package com.leistdev.weartranslator.data

/** Manages on-device ML Kit translation models downloaded by the app. */
interface TranslationModels {
    /** Returns BCP-47 codes of downloaded translation models, or a failure if listing fails. */
    suspend fun downloadedLanguageCodes(): Result<List<String>>

    /** Downloads the translation model for [languageCode]. Returns true on success. */
    suspend fun downloadLanguageModel(languageCode: String): Boolean

    /** Deletes the downloaded translation model for [languageCode]. Returns true on success. */
    suspend fun deleteLanguageModel(languageCode: String): Boolean
}
