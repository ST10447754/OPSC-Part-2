package com.example.budgetapp.data

import android.content.Context

class SessionManager(context: Context) {
    private val prefs = context.getSharedPreferences("budget_session", Context.MODE_PRIVATE)

    fun saveLogin(userId: Long, username: String) {
        prefs.edit()
            .putLong(KEY_USER_ID, userId)
            .putString(KEY_USERNAME, username)
            .apply()
    }

    fun getUserId(): Long = prefs.getLong(KEY_USER_ID, -1L)

    fun getUsername(): String = prefs.getString(KEY_USERNAME, "") ?: ""

    fun isLoggedIn(): Boolean = getUserId() != -1L

    fun clear() {
        prefs.edit().clear().apply()
    }

    companion object {
        private const val KEY_USER_ID = "user_id"
        private const val KEY_USERNAME = "username"
    }
}
