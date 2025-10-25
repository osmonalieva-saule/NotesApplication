package com.example.notesapplication.data.local

import android.content.Context
import android.content.SharedPreferences
import com.example.notesapplication.core.AppKey

class Pref(context: Context) {

    private val pref: SharedPreferences =
        context.getSharedPreferences(AppKey.PREF_NAME, Context.MODE_PRIVATE)

    fun isOnBoardShown(): Boolean {
        return pref.getBoolean(AppKey.PREF_IS_ONBOARD_SHOWN, false)
    }

    fun setOnBoardShown(isShown: Boolean) {
        pref.edit().putBoolean(AppKey.PREF_IS_ONBOARD_SHOWN, isShown).apply()
    }
}