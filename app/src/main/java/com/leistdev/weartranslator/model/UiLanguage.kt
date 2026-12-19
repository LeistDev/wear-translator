package com.leistdev.weartranslator.model

/**
 * Interface language override. [SYSTEM] follows the watch locale; every other entry matches a
 * `values-<storageKey>` resource directory.
 */
enum class UiLanguage(val storageKey: String, val nativeName: String) {
    SYSTEM("system", ""),
    ENGLISH("en", "English"),
    RUSSIAN("ru", "Русский"),
    SPANISH("es", "Español"),
    GERMAN("de", "Deutsch"),
    FRENCH("fr", "Français"),
    ITALIAN("it", "Italiano"),
    PORTUGUESE("pt", "Português"),
    CHINESE("zh", "中文"),
    JAPANESE("ja", "日本語"),
    KOREAN("ko", "한국어"),
    TURKISH("tr", "Türkçe"),
    UKRAINIAN("uk", "Українська"),
    POLISH("pl", "Polski"),
    INDONESIAN("id", "Bahasa Indonesia");

    companion object {
        val DEFAULT = SYSTEM

        fun fromStorageKey(value: String?): UiLanguage =
            entries.firstOrNull { it.storageKey == value } ?: DEFAULT
    }
}
