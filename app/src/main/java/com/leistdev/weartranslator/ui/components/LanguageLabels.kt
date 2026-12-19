package com.leistdev.weartranslator.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.leistdev.weartranslator.R
import com.leistdev.weartranslator.data.LanguageCatalog
import com.leistdev.weartranslator.model.Language

/** Native language name, or the localized "Detect language" label for the auto-detect pseudo-language. */
@Composable
fun Language.displayName(): String =
    if (code == LanguageCatalog.AUTO_DETECT_CODE) {
        stringResource(R.string.detect_language_title)
    } else {
        nativeName
    }
