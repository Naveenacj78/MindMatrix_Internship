package com.example.shale_nammapride.utils

import android.content.Context
import android.content.res.Configuration
import java.util.*

object LanguageUtil {

    private const val PREFS_NAME = "language_prefs"
    private const val KEY_LANG = "language"

    fun setLocale(context: Context, language: String): Context {
        val locale = Locale(language)
        Locale.setDefault(locale)
        val config = Configuration(context.resources.configuration)
        config.setLocale(locale)
        
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        prefs.edit().putString(KEY_LANG, language).apply()
        
        return context.createConfigurationContext(config)
    }

    fun getLocale(context: Context): String {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        return prefs.getString(KEY_LANG, "en") ?: "en"
    }

    fun applyLocale(context: Context): Context {
        return setLocale(context, getLocale(context))
    }
}
