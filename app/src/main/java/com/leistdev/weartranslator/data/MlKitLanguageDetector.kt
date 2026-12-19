package com.leistdev.weartranslator.data

import android.util.Log
import com.google.android.gms.tasks.Task
import com.google.mlkit.nl.languageid.LanguageIdentification
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.suspendCancellableCoroutine

class MlKitLanguageDetector : LanguageDetector {
    private val client by lazy { LanguageIdentification.getClient() }

    override suspend fun detectLanguageCode(text: String): String? {
        if (text.isBlank()) return null
        return try {
            normalizeDetectedLanguageCode(client.identifyLanguage(text).awaitResult())
        } catch (cancellation: CancellationException) {
            throw cancellation
        } catch (error: Exception) {
            Log.w(TAG, "Language identification failed", error)
            null
        }
    }

    private suspend fun <T> Task<T>.awaitResult(): T =
        suspendCancellableCoroutine { continuation ->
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

    private companion object {
        const val TAG = "WearTranslator"
    }
}
