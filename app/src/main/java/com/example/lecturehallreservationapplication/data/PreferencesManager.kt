package com.example.lecturehallreservationapplication.data

import android.content.Context
import android.content.SharedPreferences

class PreferencesManager(context: Context) {
    private val prefs: SharedPreferences = context.getSharedPreferences("app_prefs", Context.MODE_PRIVATE)

    var rememberMe: Boolean
        get() = prefs.getBoolean("remember_me", false)
        set(value) = prefs.edit().putBoolean("remember_me", value).apply()

    var loggedInUserId: String?
        get() = prefs.getString("logged_in_user", null)
        set(value) = prefs.edit().putString("logged_in_user", value).apply()

    var isDarkMode: Boolean
        get() = prefs.getBoolean("dark_mode", false)
        set(value) = prefs.edit().putBoolean("dark_mode", value).apply()

    fun clear() {
        prefs.edit().clear().apply()
    }
}
