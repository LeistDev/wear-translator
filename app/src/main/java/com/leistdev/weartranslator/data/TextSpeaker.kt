package com.leistdev.weartranslator.data

import com.leistdev.weartranslator.model.AppError
import kotlinx.coroutines.flow.StateFlow

/** Speaks text aloud using the watch's system text-to-speech engine. */
interface TextSpeaker {
    /** True while an utterance is being spoken. */
    val isSpeaking: StateFlow<Boolean>

    /**
     * Speaks [text] in [languageCode] (a BCP-47 code from [LanguageCatalog]), replacing any
     * utterance already in progress. Returns null when playback starts, or a user-facing error.
     */
    suspend fun speak(text: String, languageCode: String): AppError?

    /** Stops the current utterance, if any. */
    fun stop()

    /** Releases the engine; the speaker can still be used again afterwards. */
    fun release()
}
