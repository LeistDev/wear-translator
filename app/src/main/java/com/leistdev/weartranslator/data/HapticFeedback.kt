package com.leistdev.weartranslator.data

import com.leistdev.weartranslator.model.HapticStrength

/** Duration of a haptic pattern in milliseconds. */
enum class HapticEvent(val durationMillis: Long) {
    TAP(15L),
    SUCCESS(30L),
    ERROR(45L),
}

/** Plays short haptic feedback patterns using the watch vibrator. */
interface HapticFeedback {
    fun perform(event: HapticEvent, strength: HapticStrength)
}
