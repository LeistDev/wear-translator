package com.leistdev.weartranslator

import android.app.Application

class TranslatorApp : Application() {
    val container: AppContainer by lazy { AppContainer(this) }
}
