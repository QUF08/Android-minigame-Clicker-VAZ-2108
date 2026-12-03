package com.pgkchamps.vaz2108_clicker.Data

import android.content.Context
import android.content.SharedPreferences
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

object SignUp {
    private var prefs: SharedPreferences? = null
    var currentUser by mutableStateOf<String?>(null)

    fun initStorage(context: Context) {
        prefs = context.getSharedPreferences("vaz_users", Context.MODE_PRIVATE)
        prefs!!.edit().putString("user_VAZ", "2108").apply()
        currentUser = prefs!!.getString("current_user", null)
    }

    fun login(login: String, pass: String): Boolean {
        val savedPass = prefs?.getString("user_$login", null)
        if (savedPass != null && savedPass == pass) {
            currentUser = login
            prefs?.edit()?.putString("current_user", login)?.apply()
            GameState.loadProgress() // подгружаем статистику этого аккаунта
            return true
        }
        return false
    }

    fun register(login: String, pass: String): Boolean {
        if (login.isBlank() || pass.isBlank() || prefs?.contains("user_$login") == true) {
            return false
        }
        prefs?.edit()?.apply {
            putString("user_$login", pass)
            putString("current_user", login)
            apply()
        }
        currentUser = login
        GameState.loadProgress() // создаём чистый сейв для нового игрока
        return true
    }

    fun logout() {
        currentUser = null
        prefs?.edit()?.remove("current_user")?.apply()
        GameState.loadProgress() // сбрасываем игру в начальное состояние (гость)
    }
}
