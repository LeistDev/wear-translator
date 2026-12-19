package com.leistdev.weartranslator.data

import com.leistdev.weartranslator.model.AppError
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class FakeTextSpeaker : TextSpeaker {
    data class Call(val text: String, val languageCode: String)

    private val _isSpeaking = MutableStateFlow(false)
    override val isSpeaking: StateFlow<Boolean> = _isSpeaking.asStateFlow()

    val calls = mutableListOf<Call>()
    var speakError: AppError? = null
    var stopCalls = 0
        private set
    var released = false
        private set

    override suspend fun speak(text: String, languageCode: String): AppError? {
        calls += Call(text, languageCode)
        val error = speakError
        if (error == null) {
            _isSpeaking.value = true
        }
        return error
    }

    override fun stop() {
        stopCalls++
        _isSpeaking.value = false
    }

    override fun release() {
        released = true
        _isSpeaking.value = false
    }

    /** Simulates the system engine finishing the current utterance. */
    fun finishSpeaking() {
        _isSpeaking.value = false
    }
}
