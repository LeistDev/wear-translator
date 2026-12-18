package com.leistdev.weartranslator.model

import com.leistdev.weartranslator.data.LanguageCatalog

data class AppSettings(
    val sourceLanguageCode: String = LanguageCatalog.DEFAULT_SOURCE_CODE,
    val targetLanguageCode: String = LanguageCatalog.DEFAULT_TARGET_CODE,
    val voiceButtonEnabled: Boolean = true,
) {
    /** Replaces unknown codes and removes equal source/target languages. */
    fun sanitized(): AppSettings {
        val source = LanguageCatalog.byCode(sourceLanguageCode)?.code ?: LanguageCatalog.DEFAULT_SOURCE_CODE
        var target = LanguageCatalog.byCode(targetLanguageCode)?.code
        if (target == null) {
            target =
                if (source == LanguageCatalog.DEFAULT_TARGET_CODE) {
                    LanguageCatalog.DEFAULT_SOURCE_CODE
                } else {
                    LanguageCatalog.DEFAULT_TARGET_CODE
                }
        } else if (target == source) {
            target =
                if (source == LanguageCatalog.DEFAULT_TARGET_CODE) {
                    LanguageCatalog.DEFAULT_SOURCE_CODE
                } else {
                    LanguageCatalog.DEFAULT_TARGET_CODE
                }
        }
        return copy(sourceLanguageCode = source, targetLanguageCode = target)
    }
}
