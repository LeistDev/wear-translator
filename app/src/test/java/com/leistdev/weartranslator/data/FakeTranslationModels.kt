package com.leistdev.weartranslator.data

import kotlinx.coroutines.CompletableDeferred

class FakeTranslationModels(initial: List<String> = emptyList()) : TranslationModels {
    val downloaded = initial.toMutableList()
    val deletedCodes = mutableListOf<String>()
    val downloadRequests = mutableListOf<String>()
    val failDeleteCodes = mutableSetOf<String>()
    val failDownloadCodes = mutableSetOf<String>()
    var failListing = false
    var deleteGate: CompletableDeferred<Unit>? = null
    var downloadGate: CompletableDeferred<Unit>? = null

    override suspend fun downloadedLanguageCodes(): Result<List<String>> {
        if (failListing) return Result.failure(IllegalStateException("list failed"))
        return Result.success(downloaded.toList())
    }

    override suspend fun downloadLanguageModel(languageCode: String): Boolean {
        downloadRequests += languageCode
        downloadGate?.await()
        if (languageCode in failDownloadCodes || languageCode in downloaded) return false
        downloaded += languageCode
        return true
    }

    override suspend fun deleteLanguageModel(languageCode: String): Boolean {
        deleteGate?.await()
        deletedCodes += languageCode
        if (languageCode in failDeleteCodes) return false
        downloaded.remove(languageCode)
        return true
    }
}
