package com.elmoshy.aetoolbox.core.ui

import android.content.Context
import android.content.res.Configuration
import java.util.Locale

object AeLocale {
    const val SYSTEM = "system"
    const val ENGLISH = "en"
    const val ARABIC = "ar"
    private const val PREFS_NAME = "ae_locale"
    private const val KEY_CODE = "code"

    fun readSavedLanguage(context: Context): String {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        return prefs.getString(KEY_CODE, SYSTEM) ?: SYSTEM
    }

    fun saveLanguage(context: Context, code: String) {
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .edit()
            .putString(KEY_CODE, code)
            .apply()
    }

    fun wrap(context: Context, code: String): Context {
        if (code == SYSTEM) return context
        val locale = Locale(code)
        Locale.setDefault(locale)
        val config = Configuration(context.resources.configuration)
        config.setLocale(locale)
        config.setLayoutDirection(locale)
        return context.createConfigurationContext(config)
    }
}
