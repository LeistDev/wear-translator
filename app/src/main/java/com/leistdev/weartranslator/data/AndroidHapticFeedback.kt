package com.leistdev.weartranslator.data

import android.content.Context
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.VibratorManager
import android.util.Log
import com.leistdev.weartranslator.model.HapticStrength

class AndroidHapticFeedback(context: Context) : HapticFeedback {
    private val appContext = context.applicationContext

    override fun perform(event: HapticEvent, strength: HapticStrength) {
        val vibrator = vibrator() ?: return
        if (!vibrator.hasVibrator()) return
        try {
            val effect =
                if (vibrator.hasAmplitudeControl()) {
                    VibrationEffect.createOneShot(event.durationMillis, strength.amplitude)
                } else {
                    VibrationEffect.createOneShot(
                        event.durationMillis,
                        VibrationEffect.DEFAULT_AMPLITUDE,
                    )
                }
            vibrator.vibrate(effect)
        } catch (error: Exception) {
            Log.w(TAG, "Haptic feedback failed", error)
        }
    }

    private fun vibrator(): Vibrator? =
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            appContext.getSystemService(VibratorManager::class.java)?.defaultVibrator
        } else {
            @Suppress("DEPRECATION")
            appContext.getSystemService(Context.VIBRATOR_SERVICE) as? Vibrator
        }

    private companion object {
        const val TAG = "WearTranslator"
    }
}
