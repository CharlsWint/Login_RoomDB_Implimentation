package com.example.starducks.utils

import android.content.Context
import android.content.SharedPreferences


class SessionManager(context: Context) {
    private var prefs: SharedPreferences =
        context.getSharedPreferences("user_session", Context.MODE_PRIVATE)

    fun saveUserId(userId: Int){
    prefs.edit().putInt("USER_ID", userId).apply()
    }

    fun getUserId(): Int {
        return prefs.getInt("USER_ID", -1)
    }

    fun logout() {
        prefs.edit().remove("USER_ID").apply()
    }
}