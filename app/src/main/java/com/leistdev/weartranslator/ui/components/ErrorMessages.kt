package com.leistdev.weartranslator.ui.components

import androidx.annotation.StringRes
import com.leistdev.weartranslator.R
import com.leistdev.weartranslator.model.AppError

@StringRes
fun AppError.messageRes(): Int =
    when (this) {
        AppError.NO_INTERNET -> R.string.error_no_internet
        AppError.DOWNLOAD_FAILED -> R.string.error_download_failed
        AppError.TRANSLATION_FAILED -> R.string.error_translation_failed
        AppError.VOICE_UNAVAILABLE -> R.string.error_voice_unavailable
        AppError.VOICE_NOT_RECOGNIZED -> R.string.error_voice_not_recognized
        AppError.SPEECH_UNAVAILABLE -> R.string.error_speech_unavailable
        AppError.SPEECH_FAILED -> R.string.error_speech_failed
        AppError.MODELS_LOAD_FAILED -> R.string.error_models_load_failed
        AppError.MODEL_DELETE_FAILED -> R.string.error_model_delete_failed
        AppError.MODEL_DOWNLOAD_FAILED -> R.string.error_model_download_failed
        AppError.LANGUAGE_DETECT_FAILED -> R.string.error_language_detect_failed
    }
