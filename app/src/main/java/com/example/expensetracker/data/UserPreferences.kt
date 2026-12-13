package com.example.expensetracker.data

import android.content.Context

enum class UiSize(val label: String, val scale: Float) {
    SMALL("کوچک", 0.85f),
    MEDIUM("متوسط", 1f),
    LARGE("بزرگ", 1.2f)
}

/**
 * Theme and size preferences. This file is separate from the memory store.
 * A missing theme value preserves the caller's current default.
 */
class UserPreferences(context: Context) {

    private val preferences = context.applicationContext
        .getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun loadDarkTheme(): Boolean? {
        if (!preferences.contains(KEY_DARK_THEME)) return null
        return preferences.getBoolean(KEY_DARK_THEME, false)
    }

    fun saveDarkTheme(enabled: Boolean): Boolean {
        return preferences.edit().putBoolean(KEY_DARK_THEME, enabled).commit()
    }

    fun loadUiSize(): UiSize {
        val stored = preferences.getString(KEY_UI_SIZE, null) ?: return UiSize.MEDIUM
        return runCatching { UiSize.valueOf(stored) }.getOrDefault(UiSize.MEDIUM)
    }

    fun saveUiSize(size: UiSize): Boolean {
        return preferences.edit().putString(KEY_UI_SIZE, size.name).commit()
    }

    private companion object {
        const val PREFS_NAME = "diary_user_preferences"
        const val KEY_DARK_THEME = "dark_theme"
        const val KEY_UI_SIZE = "ui_size"
    }
}
