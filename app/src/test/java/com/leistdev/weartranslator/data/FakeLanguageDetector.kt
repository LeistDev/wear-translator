package com.leistdev.weartranslator.data

class FakeLanguageDetector : LanguageDetector {
    var detectedCode: String? = null
    val calls = mutableListOf<String>()

    override suspend fun detectLanguageCode(text: String): String? {
        calls += text
        return detectedCode
    }
}
