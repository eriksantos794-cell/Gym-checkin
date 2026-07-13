package com.gymcheckin.app.auth

import android.content.Context

class SessionManager(context: Context) {

    private val prefs = context.getSharedPreferences("gym_checkin_session", Context.MODE_PRIVATE)

    fun saveSession(email: String, nome: String) {
        prefs.edit()
            .putBoolean("logged_in", true)
            .putString("email", email)
            .putString("nome", nome)
            .apply()
    }

    fun clearSession() {
        prefs.edit()
            .putBoolean("logged_in", false)
            .remove("email")
            .remove("nome")
            .apply()
    }

    fun isLoggedIn(): Boolean = prefs.getBoolean("logged_in", false)

    fun getEmail(): String? = prefs.getString("email", null)

    fun getNome(): String? = prefs.getString("nome", null)

    fun hasSavedUser(): Boolean = !getEmail().isNullOrBlank()
}
