package com.pgkchamps.vaz2108_clicker.Data

import android.content.Context
import android.content.SharedPreferences
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

enum class AuthError {
    EMPTY_LOGIN,
    INVALID_LOGIN,
    EMPTY_PASSWORD,
    PASSWORD_SPACES,
    INVALID_PASSWORD,
    WRONG_CREDS,
    USER_EXISTS
}

object SignUp {
    private var prefs: SharedPreferences? = null

    var currentUser by mutableStateOf<String?>(null)
    var errorType by mutableStateOf<AuthError?>(null)

    fun initStorage(context: Context) {
        prefs = context.getSharedPreferences("vaz_users", Context.MODE_PRIVATE)
        prefs!!.edit()
            .putString("user_VAZ", "2108")
            .remove("user_admin")
            .apply()
        currentUser = prefs!!.getString("current_user", null)
    }

    fun clearError() {
        errorType = null
    }

    fun getErrorText(s: AppStrings): String = when (errorType) {
        AuthError.EMPTY_LOGIN -> s.errEmptyLogin
        AuthError.INVALID_LOGIN -> s.errInvalidLogin
        AuthError.EMPTY_PASSWORD -> s.errEmptyPassword
        AuthError.PASSWORD_SPACES -> s.errPasswordSpaces
        AuthError.INVALID_PASSWORD -> s.errInvalidPassword
        AuthError.WRONG_CREDS -> s.errWrongCreds
        AuthError.USER_EXISTS -> s.errUserExists
        null -> ""
    }

    private fun isLoginValid(login: String): Boolean {
        val clean = login.trim()
        if (clean.length < 3) return false
        if (clean.any { it.isWhitespace() }) return false
        return true
    }

    private fun isPasswordValid(pass: String): Boolean {
        if (pass.length < 4) return false
        if (pass.any { it.isWhitespace() }) return false
        return true
    }

    fun login(login: String, pass: String): Boolean {
        val cleanLogin = login.trim()
        errorType = when {
            cleanLogin.isBlank() -> AuthError.EMPTY_LOGIN
            pass.isBlank() -> AuthError.EMPTY_PASSWORD
            pass.any { it.isWhitespace() } -> AuthError.PASSWORD_SPACES
            else -> null
        }
        if (errorType != null) return false

        val savedPass = prefs?.getString("user_$cleanLogin", null)
        return if (savedPass != null && savedPass == pass) {
            currentUser = cleanLogin
            prefs?.edit()?.putString("current_user", cleanLogin)?.apply()
            GameState.loadProgress()
            true
        } else {
            errorType = AuthError.WRONG_CREDS
            false
        }
    }

    fun register(login: String, pass: String): Boolean {
        val cleanLogin = login.trim()
        errorType = when {
            cleanLogin.isBlank() -> AuthError.EMPTY_LOGIN
            !isLoginValid(cleanLogin) -> AuthError.INVALID_LOGIN
            pass.isBlank() -> AuthError.EMPTY_PASSWORD
            !isPasswordValid(pass) -> AuthError.INVALID_PASSWORD
            prefs?.contains("user_$cleanLogin") == true -> AuthError.USER_EXISTS
            else -> null
        }
        if (errorType != null) return false

        prefs?.edit()?.apply {
            putString("user_$cleanLogin", pass)
            putString("current_user", cleanLogin)
            apply()
        }
        currentUser = cleanLogin
        GameState.loadProgress()
        return true
    }

    fun logout() {
        currentUser = null
        prefs?.edit()?.remove("current_user")?.apply()
        GameState.loadProgress()
    }
}