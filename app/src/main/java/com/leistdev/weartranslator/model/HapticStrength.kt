package com.leistdev.weartranslator.model

/** Strength of haptic feedback; [amplitude] is used when the watch supports amplitude control. */
enum class HapticStrength(val storageKey: String, val amplitude: Int) {
    LIGHT("light", 70),
    MEDIUM("medium", 140),
    STRONG("strong", 255);

    companion object {
        val DEFAULT = MEDIUM

        fun fromStorageKey(value: String?): HapticStrength =
            entries.firstOrNull { it.storageKey == value } ?: DEFAULT
    }
}
