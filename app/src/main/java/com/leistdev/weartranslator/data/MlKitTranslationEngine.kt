package com.leistdev.weartranslator.data

import android.util.Log
import com.google.android.gms.tasks.Task
import com.google.mlkit.common.model.DownloadConditions
import com.google.mlkit.common.model.RemoteModelManager
import com.google.mlkit.nl.translate.TranslateLanguage
import com.google.mlkit.nl.translate.TranslateRemoteModel
import com.google.mlkit.nl.translate.Translation
import com.google.mlkit.nl.translate.Translator
import com.google.mlkit.nl.translate.TranslatorOptions
import com.leistdev.weartranslator.model.AppError
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.suspendCancellableCoroutine

/**
 * On-device ML Kit translation engine.
 *
 * English is built into ML Kit, so only non-English languages need a downloaded model.
 */
class MlKitTranslationEngine(private val isNetworkAvailable: () -> Boolean) :
    TranslationEngine, TranslationModels {
    private var currentPair: Pair<String, String>? = null
    private var currentTranslator: Translator? = null

    override suspend fun translate(
        text: String,
        sourceLanguageCode: String,
        targetLanguageCode: String,
        onDownloadingModel: () -> Unit,
    ): TranslationOutcome {
        val sourceLanguageTag = mlKitLanguageTags[sourceLanguageCode]
        val targetLanguageTag = mlKitLanguageTags[targetLanguageCode]
        if (sourceLanguageTag == null || targetLanguageTag == null) {
            return TranslationOutcome.Failure(AppError.TRANSLATION_FAILED)
        }

        return try {
            val translator = translatorFor(sourceLanguageCode, targetLanguageCode, sourceLanguageTag, targetLanguageTag)
            if (!modelsAreDownloaded(sourceLanguageCode, targetLanguageCode)) {
                if (!isNetworkAvailable()) {
                    return TranslationOutcome.Failure(AppError.NO_INTERNET)
                }
                onDownloadingModel()
                try {
                    translator
                        .downloadModelIfNeeded(DownloadConditions.Builder().build())
                        .awaitCompletion()
                } catch (cancellation: CancellationException) {
                    throw cancellation
                } catch (error: Exception) {
                    Log.w(TAG, "Model download failed", error)
                    return TranslationOutcome.Failure(
                        if (!isNetworkAvailable()) {
                            AppError.NO_INTERNET
                        } else {
                            AppError.DOWNLOAD_FAILED
                        },
                    )
                }
            }

            val translated =
                try {
                    translator.translate(text).awaitResult()
                } catch (cancellation: CancellationException) {
                    throw cancellation
                } catch (error: Exception) {
                    Log.w(TAG, "Translation failed", error)
                    return TranslationOutcome.Failure(AppError.TRANSLATION_FAILED)
                }
            TranslationOutcome.Success(translated)
        } catch (cancellation: CancellationException) {
            throw cancellation
        } catch (error: Exception) {
            Log.w(TAG, "Translation engine failure", error)
            TranslationOutcome.Failure(AppError.TRANSLATION_FAILED)
        }
    }

    private suspend fun modelsAreDownloaded(sourceCode: String, targetCode: String): Boolean {
        val needed =
            listOf(sourceCode, targetCode)
                .filter { it != ENGLISH_CODE }
                .mapNotNull { mlKitLanguageTags[it] }
                .toSet()
        if (needed.isEmpty()) return true
        val downloaded =
            try {
                RemoteModelManager.getInstance()
                    .getDownloadedModels(TranslateRemoteModel::class.java)
                    .awaitResult()
                    .map { it.language }
                    .toSet()
            } catch (cancellation: CancellationException) {
                throw cancellation
            } catch (error: Exception) {
                Log.w(TAG, "Failed to list downloaded ML Kit models", error)
                return false
            }
        return downloaded.containsAll(needed)
    }

    override suspend fun downloadedLanguageCodes(): Result<List<String>> {
        return try {
            val downloadedTags =
                RemoteModelManager.getInstance()
                    .getDownloadedModels(TranslateRemoteModel::class.java)
                    .awaitResult()
                    .map { it.language }
                    .toSet()
            val codes =
                LanguageCatalog.languages
                    .map { it.code }
                    .filter { it != ENGLISH_CODE && mlKitLanguageTags[it] in downloadedTags }
            Result.success(codes)
        } catch (cancellation: CancellationException) {
            throw cancellation
        } catch (error: Exception) {
            Log.w(TAG, "Failed to list downloaded ML Kit models", error)
            Result.failure(error)
        }
    }

    override suspend fun downloadLanguageModel(languageCode: String): Boolean {
        val languageTag = mlKitLanguageTags[languageCode] ?: return false
        if (languageTag == TranslateLanguage.ENGLISH) return false
        return try {
            RemoteModelManager.getInstance()
                .download(
                    TranslateRemoteModel.Builder(languageTag).build(),
                    DownloadConditions.Builder().build(),
                )
                .awaitCompletion()
            true
        } catch (cancellation: CancellationException) {
            throw cancellation
        } catch (error: Exception) {
            Log.w(TAG, "Failed to download ML Kit model for $languageCode", error)
            false
        }
    }

    override suspend fun deleteLanguageModel(languageCode: String): Boolean {
        val languageTag = mlKitLanguageTags[languageCode] ?: return false
        if (languageTag == TranslateLanguage.ENGLISH) return false
        // Close a translator that uses this model so ML Kit releases the file before deletion.
        if (currentPair?.let { it.first == languageCode || it.second == languageCode } == true) {
            close()
        }
        return try {
            RemoteModelManager.getInstance()
                .deleteDownloadedModel(TranslateRemoteModel.Builder(languageTag).build())
                .awaitResult()
            true
        } catch (cancellation: CancellationException) {
            throw cancellation
        } catch (error: Exception) {
            Log.w(TAG, "Failed to delete ML Kit model for $languageCode", error)
            false
        }
    }

    private fun translatorFor(
        sourceCode: String,
        targetCode: String,
        sourceLanguageTag: String,
        targetLanguageTag: String,
    ): Translator {
        val pair = sourceCode to targetCode
        val existing = currentTranslator
        if (pair == currentPair && existing != null) {
            return existing
        }
        existing?.close()
        val options =
            TranslatorOptions.Builder()
                .setSourceLanguage(sourceLanguageTag)
                .setTargetLanguage(targetLanguageTag)
                .build()
        return Translation.getClient(options).also {
            currentTranslator = it
            currentPair = pair
        }
    }

    override fun close() {
        currentTranslator?.close()
        currentTranslator = null
        currentPair = null
    }

    private suspend fun Task<*>.awaitCompletion() {
        return suspendCancellableCoroutine { continuation ->
            addOnCompleteListener { task ->
                if (!continuation.isActive) return@addOnCompleteListener
                if (task.isSuccessful) {
                    continuation.resume(Unit)
                } else {
                    continuation.resumeWithException(
                        task.exception ?: IllegalStateException("ML Kit task failed"),
                    )
                }
            }
        }
    }

    private suspend fun <T> Task<T>.awaitResult(): T {
        return suspendCancellableCoroutine { continuation ->
            addOnCompleteListener { task ->
                if (!continuation.isActive) return@addOnCompleteListener
                if (task.isSuccessful) {
                    @Suppress("UNCHECKED_CAST")
                    continuation.resume(task.result as T)
                } else {
                    continuation.resumeWithException(
                        task.exception ?: IllegalStateException("ML Kit task failed"),
                    )
                }
            }
        }
    }

    private companion object {
        const val TAG = "WearTranslator"
        const val ENGLISH_CODE = "en"

        // BCP-47 code -> ML Kit TranslateLanguage constant.
        val mlKitLanguageTags: Map<String, String> =
            mapOf(
                "af" to TranslateLanguage.AFRIKAANS,
                "sq" to TranslateLanguage.ALBANIAN,
                "ar" to TranslateLanguage.ARABIC,
                "be" to TranslateLanguage.BELARUSIAN,
                "bn" to TranslateLanguage.BENGALI,
                "bg" to TranslateLanguage.BULGARIAN,
                "ca" to TranslateLanguage.CATALAN,
                "zh" to TranslateLanguage.CHINESE,
                "hr" to TranslateLanguage.CROATIAN,
                "cs" to TranslateLanguage.CZECH,
                "da" to TranslateLanguage.DANISH,
                "nl" to TranslateLanguage.DUTCH,
                "en" to TranslateLanguage.ENGLISH,
                "eo" to TranslateLanguage.ESPERANTO,
                "et" to TranslateLanguage.ESTONIAN,
                "fi" to TranslateLanguage.FINNISH,
                "fr" to TranslateLanguage.FRENCH,
                "gl" to TranslateLanguage.GALICIAN,
                "ka" to TranslateLanguage.GEORGIAN,
                "de" to TranslateLanguage.GERMAN,
                "el" to TranslateLanguage.GREEK,
                "gu" to TranslateLanguage.GUJARATI,
                "ht" to TranslateLanguage.HAITIAN_CREOLE,
                "he" to TranslateLanguage.HEBREW,
                "hi" to TranslateLanguage.HINDI,
                "hu" to TranslateLanguage.HUNGARIAN,
                "is" to TranslateLanguage.ICELANDIC,
                "id" to TranslateLanguage.INDONESIAN,
                "ga" to TranslateLanguage.IRISH,
                "it" to TranslateLanguage.ITALIAN,
                "ja" to TranslateLanguage.JAPANESE,
                "kn" to TranslateLanguage.KANNADA,
                "ko" to TranslateLanguage.KOREAN,
                "lv" to TranslateLanguage.LATVIAN,
                "lt" to TranslateLanguage.LITHUANIAN,
                "mk" to TranslateLanguage.MACEDONIAN,
                "ms" to TranslateLanguage.MALAY,
                "mt" to TranslateLanguage.MALTESE,
                "mr" to TranslateLanguage.MARATHI,
                "no" to TranslateLanguage.NORWEGIAN,
                "fa" to TranslateLanguage.PERSIAN,
                "pl" to TranslateLanguage.POLISH,
                "pt" to TranslateLanguage.PORTUGUESE,
                "ro" to TranslateLanguage.ROMANIAN,
                "ru" to TranslateLanguage.RUSSIAN,
                "sk" to TranslateLanguage.SLOVAK,
                "sl" to TranslateLanguage.SLOVENIAN,
                "es" to TranslateLanguage.SPANISH,
                "sw" to TranslateLanguage.SWAHILI,
                "sv" to TranslateLanguage.SWEDISH,
                "tl" to TranslateLanguage.TAGALOG,
                "ta" to TranslateLanguage.TAMIL,
                "te" to TranslateLanguage.TELUGU,
                "th" to TranslateLanguage.THAI,
                "tr" to TranslateLanguage.TURKISH,
                "uk" to TranslateLanguage.UKRAINIAN,
                "ur" to TranslateLanguage.URDU,
                "vi" to TranslateLanguage.VIETNAMESE,
                "cy" to TranslateLanguage.WELSH,
            )
    }
}
