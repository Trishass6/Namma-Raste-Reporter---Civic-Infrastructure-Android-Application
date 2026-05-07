package com.nammaraste.reporter.util

import android.content.Context

class SessionManager(context: Context) {
    private val prefs = context.getSharedPreferences("namma_raste_prefs", Context.MODE_PRIVATE)

    fun saveLoginSession(userId: Long) {
        prefs.edit()
            .putBoolean("is_logged_in", true)
            .putLong("user_id", userId)
            .apply()
    }

    fun isLoggedIn(): Boolean = prefs.getBoolean("is_logged_in", false)
    fun getUserId(): Long = prefs.getLong("user_id", -1L)

    fun logout() = prefs.edit().clear().apply()
}
