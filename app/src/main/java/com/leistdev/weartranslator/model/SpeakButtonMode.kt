package com.leistdev.weartranslator.model

/** Controls where the text-to-speech buttons are shown. */
enum class SpeakButtonMode(val storageKey: String) {
    BOTH("both"),
    INPUT_ONLY("input"),
    OUTPUT_ONLY("output"),
    OFF("off");

    val showsInput: Boolean
        get() = this == BOTH || this == INPUT_ONLY

    val showsOutput: Boolean
        get() = this == BOTH || this == OUTPUT_ONLY

    companion object {
        val DEFAULT = BOTH

        fun fromStorageKey(value: String?): SpeakButtonMode =
            entries.firstOrNull { it.storageKey == value } ?: DEFAULT
    }
}
