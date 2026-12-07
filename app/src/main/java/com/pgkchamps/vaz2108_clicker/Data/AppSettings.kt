package com.pgkchamps.vaz2108_clicker.Data

import android.content.Context
import android.content.SharedPreferences
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

enum class AppLanguage(val code: String) {
    RU("ru"),
    EN("en")
}

object AppSettings {
    private var prefs: SharedPreferences? = null

    var isDarkTheme by mutableStateOf(true)
        private set

    var language by mutableStateOf(AppLanguage.RU)
        private set

    fun initStorage(context: Context) {
        prefs = context.getSharedPreferences("vaz_settings", Context.MODE_PRIVATE)
        isDarkTheme = prefs?.getBoolean("is_dark_theme", true) ?: true
        val savedLang = prefs?.getString("app_language", AppLanguage.RU.code)
        language = if (savedLang == AppLanguage.EN.code) AppLanguage.EN else AppLanguage.RU
    }

    @JvmName("updateTheme")
    fun setTheme(dark: Boolean) {
        isDarkTheme = dark
        prefs?.edit()?.putBoolean("is_dark_theme", dark)?.apply()
    }

    @JvmName("updateLanguage")
    fun setLanguage(lang: AppLanguage) {
        language = lang
        prefs?.edit()?.putString("app_language", lang.code)?.apply()
    }
}