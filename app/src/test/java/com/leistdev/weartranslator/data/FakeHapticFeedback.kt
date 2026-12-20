package com.leistdev.weartranslator.data

import com.leistdev.weartranslator.model.HapticStrength

class FakeHapticFeedback : HapticFeedback {
    data class Call(val event: HapticEvent, val strength: HapticStrength)

    val calls = mutableListOf<Call>()

    override fun perform(event: HapticEvent, strength: HapticStrength) {
        calls += Call(event, strength)
    }

    fun clear() {
        calls.clear()
    }
}
