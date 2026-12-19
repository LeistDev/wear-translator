package com.leistdev.weartranslator.data

import android.content.Context
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import android.util.Log
import com.leistdev.weartranslator.model.AppError
import java.util.Locale
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.withTimeoutOrNull

/**
 * System [TextToSpeech] implementation.
 *
 * The engine is created lazily on the first request and can be reused after [release], because
 * the app container outlives a single ViewModel instance.
 */
class AndroidTextSpeaker(context: Context) : TextSpeaker {
    private val appContext = context.applicationContext
    private val _isSpeaking = MutableStateFlow(false)
    override val isSpeaking: StateFlow<Boolean> = _isSpeaking.asStateFlow()

    private var engine: TextToSpeech? = null
    private var engineReady = false
    private var engineRequested = false
    private var initDeferred: CompletableDeferred<Boolean>? = null

    @Volatile private var currentUtteranceId: String? = null
    private var utteranceCounter = 0L

    private val progressListener =
        object : UtteranceProgressListener() {
            override fun onStart(utteranceId: String?) {
                if (utteranceId == currentUtteranceId) {
                    _isSpeaking.value = true
                }
            }

            override fun onDone(utteranceId: String?) {
                finishUtterance(utteranceId)
            }

            override fun onStop(utteranceId: String?, interrupted: Boolean) {
                finishUtterance(utteranceId)
            }

            @Deprecated("Deprecated in Java")
            override fun onError(utteranceId: String?) {
                finishUtterance(utteranceId)
            }

            override fun onError(utteranceId: String?, errorCode: Int) {
                Log.w(TAG, "TextToSpeech utterance failed: $errorCode")
                finishUtterance(utteranceId)
            }
        }

    override suspend fun speak(text: String, languageCode: String): AppError? {
        val tts = ensureEngine() ?: return AppError.SPEECH_UNAVAILABLE
        if (!selectLanguage(tts, languageCode)) {
            return AppError.SPEECH_UNAVAILABLE
        }
        val utteranceId = "wear-translator-${++utteranceCounter}"
        currentUtteranceId = utteranceId
        _isSpeaking.value = true
        val result =
            try {
                tts.speak(text, TextToSpeech.QUEUE_FLUSH, null, utteranceId)
            } catch (error: Exception) {
                Log.w(TAG, "TextToSpeech speak failed", error)
                TextToSpeech.ERROR
            }
        if (result != TextToSpeech.SUCCESS) {
            if (currentUtteranceId == utteranceId) {
                currentUtteranceId = null
                _isSpeaking.value = false
            }
            return AppError.SPEECH_FAILED
        }
        return null
    }

    override fun stop() {
        currentUtteranceId = null
        try {
            engine?.stop()
        } catch (error: Exception) {
            Log.w(TAG, "TextToSpeech stop failed", error)
        }
        _isSpeaking.value = false
    }

    override fun release() {
        stop()
        try {
            engine?.shutdown()
        } catch (error: Exception) {
            Log.w(TAG, "TextToSpeech shutdown failed", error)
        }
        engine = null
        engineReady = false
        engineRequested = false
        initDeferred = null
    }

    private suspend fun ensureEngine(): TextToSpeech? {
        engine?.takeIf { engineReady }?.let { return it }
        val deferred = initDeferred ?: CompletableDeferred<Boolean>().also { initDeferred = it }
        if (!engineRequested) {
            engineRequested = true
            val listener =
                TextToSpeech.OnInitListener { status ->
                    if (initDeferred === deferred) {
                        engineReady = status == TextToSpeech.SUCCESS
                        deferred.complete(engineReady)
                    }
                }
            try {
                val created = TextToSpeech(appContext, listener)
                engine = created
                created.setOnUtteranceProgressListener(progressListener)
            } catch (error: Exception) {
                Log.w(TAG, "TextToSpeech init failed", error)
                if (initDeferred === deferred) {
                    engineReady = false
                    deferred.complete(false)
                }
            }
        }
        val ready = withTimeoutOrNull(ENGINE_INIT_TIMEOUT_MS) { deferred.await() } ?: false
        if (ready && engineReady) {
            engine?.let { return it }
        }
        // Failed or timed out: reset so a later request can try a fresh engine.
        resetEngine()
        return null
    }

    private fun resetEngine() {
        try {
            engine?.shutdown()
        } catch (_: Exception) {
            // Ignore shutdown errors while cleaning up a failed engine.
        }
        engine = null
        engineReady = false
        engineRequested = false
        initDeferred = null
    }

    private fun selectLanguage(tts: TextToSpeech, languageCode: String): Boolean {
        for (locale in localeCandidates(languageCode)) {
            val availability =
                try {
                    tts.setLanguage(locale)
                } catch (error: Exception) {
                    Log.w(TAG, "TextToSpeech setLanguage failed for $locale", error)
                    continue
                }
            if (availability >= TextToSpeech.LANG_AVAILABLE) {
                return true
            }
        }
        return false
    }

    private fun finishUtterance(utteranceId: String?) {
        if (utteranceId != null && utteranceId == currentUtteranceId) {
            currentUtteranceId = null
            _isSpeaking.value = false
        }
    }

    private companion object {
        const val TAG = "WearTranslator"
        const val ENGINE_INIT_TIMEOUT_MS = 8_000L

        // A few languages have several common tags; try the most likely ones first.
        fun localeCandidates(languageCode: String): List<Locale> =
            when (languageCode) {
                "zh" ->
                    listOf(
                        Locale.SIMPLIFIED_CHINESE,
                        Locale.CHINESE,
                        Locale.forLanguageTag("zh"),
                    )
                "tl" ->
                    listOf(
                        Locale.forLanguageTag("fil"),
                        Locale.forLanguageTag("tl-PH"),
                        Locale.forLanguageTag("tl"),
                    )
                "he" -> listOf(Locale.forLanguageTag("he"), Locale.forLanguageTag("iw"))
                "no" -> listOf(Locale.forLanguageTag("no"), Locale.forLanguageTag("nb"))
                else -> listOf(Locale.forLanguageTag(languageCode))
            }.distinct()
    }
}
