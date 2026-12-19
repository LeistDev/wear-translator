package com.leistdev.weartranslator.data

import com.leistdev.weartranslator.model.Language

object LanguageCatalog {
    const val DEFAULT_SOURCE_CODE = "ru"
    const val DEFAULT_TARGET_CODE = "en"
    const val ENGLISH_CODE = "en"
    const val AUTO_DETECT_CODE = "auto"

    val languages: List<Language> =
        listOf(
            Language("af", "Afrikaans", "Afrikaans"),
            Language("sq", "Albanian", "Shqip"),
            Language("ar", "Arabic", "العربية"),
            Language("be", "Belarusian", "Беларуская"),
            Language("bn", "Bengali", "বাংলা"),
            Language("bg", "Bulgarian", "Български"),
            Language("ca", "Catalan", "Català"),
            Language("zh", "Chinese", "中文"),
            Language("hr", "Croatian", "Hrvatski"),
            Language("cs", "Czech", "Čeština"),
            Language("da", "Danish", "Dansk"),
            Language("nl", "Dutch", "Nederlands"),
            Language("en", "English", "English"),
            Language("eo", "Esperanto", "Esperanto"),
            Language("et", "Estonian", "Eesti"),
            Language("fi", "Finnish", "Suomi"),
            Language("fr", "French", "Français"),
            Language("gl", "Galician", "Galego"),
            Language("ka", "Georgian", "ქართული"),
            Language("de", "German", "Deutsch"),
            Language("el", "Greek", "Ελληνικά"),
            Language("gu", "Gujarati", "ગુજરાતી"),
            Language("ht", "Haitian", "Kreyòl ayisyen"),
            Language("he", "Hebrew", "עברית"),
            Language("hi", "Hindi", "हिन्दी"),
            Language("hu", "Hungarian", "Magyar"),
            Language("is", "Icelandic", "Íslenska"),
            Language("id", "Indonesian", "Bahasa Indonesia"),
            Language("ga", "Irish", "Gaeilge"),
            Language("it", "Italian", "Italiano"),
            Language("ja", "Japanese", "日本語"),
            Language("kn", "Kannada", "ಕನ್ನಡ"),
            Language("ko", "Korean", "한국어"),
            Language("lv", "Latvian", "Latviešu"),
            Language("lt", "Lithuanian", "Lietuvių"),
            Language("mk", "Macedonian", "Македонски"),
            Language("ms", "Malay", "Bahasa Melayu"),
            Language("mt", "Maltese", "Malti"),
            Language("mr", "Marathi", "मराठी"),
            Language("no", "Norwegian", "Norsk"),
            Language("fa", "Persian", "فارسی"),
            Language("pl", "Polish", "Polski"),
            Language("pt", "Portuguese", "Português"),
            Language("ro", "Romanian", "Română"),
            Language("ru", "Russian", "Русский"),
            Language("sk", "Slovak", "Slovenčina"),
            Language("sl", "Slovenian", "Slovenščina"),
            Language("es", "Spanish", "Español"),
            Language("sw", "Swahili", "Kiswahili"),
            Language("sv", "Swedish", "Svenska"),
            Language("tl", "Tagalog", "Tagalog"),
            Language("ta", "Tamil", "தமிழ்"),
            Language("te", "Telugu", "తెలుగు"),
            Language("th", "Thai", "ไทย"),
            Language("tr", "Turkish", "Türkçe"),
            Language("uk", "Ukrainian", "Українська"),
            Language("ur", "Urdu", "اردو"),
            Language("vi", "Vietnamese", "Tiếng Việt"),
            Language("cy", "Welsh", "Cymraeg"),
        ).sortedBy { it.englishName }

    private val languagesByCode: Map<String, Language> = languages.associateBy { it.code }

    val defaultSource: Language = requireNotNull(byCode(DEFAULT_SOURCE_CODE))
    val defaultTarget: Language = requireNotNull(byCode(DEFAULT_TARGET_CODE))
    val autoDetectLanguage = Language(AUTO_DETECT_CODE, "Auto-detect", "")

    fun byCode(code: String): Language? = languagesByCode[code]
}
