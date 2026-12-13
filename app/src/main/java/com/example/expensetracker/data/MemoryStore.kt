package com.example.expensetracker.data

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject

/**
 * Loads and saves memories with SharedPreferences and org.json.
 * Empty or unreadable storage returns an empty list.
 * Stored order is preserved; this class does not sort.
 */
class MemoryStore(context: Context) {

    private val preferences = context.applicationContext
        .getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun load(): List<Memory> {
        val raw = preferences.getString(KEY_MEMORIES, null) ?: return emptyList()
        if (raw.isBlank()) return emptyList()
        return try {
            val array = JSONArray(raw)
            val memories = ArrayList<Memory>(array.length())
            for (index in 0 until array.length()) {
                val item = array.optJSONObject(index) ?: return emptyList()
                memories += item.toMemory() ?: return emptyList()
            }
            memories
        } catch (_: Exception) {
            emptyList()
        }
    }

    fun save(memories: List<Memory>): Boolean {
        val array = JSONArray()
        for (memory in memories) {
            array.put(memory.toJson())
        }
        return preferences.edit().putString(KEY_MEMORIES, array.toString()).commit()
    }

    private fun Memory.toJson(): JSONObject {
        return JSONObject()
            .put(KEY_ID, id)
            .put(KEY_TITLE, title)
            .put(KEY_BODY, body)
            .put(KEY_MOOD, mood.name)
            .put(KEY_MARKED, marked)
            .put(KEY_CREATED_AT, createdAtMillis)
    }

    private fun JSONObject.toMemory(): Memory? {
        if (!has(KEY_ID) || !has(KEY_TITLE) || !has(KEY_BODY) ||
            !has(KEY_MOOD) || !has(KEY_MARKED) || !has(KEY_CREATED_AT)
        ) {
            return null
        }
        val mood = runCatching { Mood.valueOf(getString(KEY_MOOD)) }.getOrNull() ?: return null
        return Memory(
            id = getLong(KEY_ID),
            title = getString(KEY_TITLE),
            body = getString(KEY_BODY),
            mood = mood,
            marked = getBoolean(KEY_MARKED),
            createdAtMillis = getLong(KEY_CREATED_AT)
        )
    }

    private companion object {
        const val PREFS_NAME = "diary_memories"
        const val KEY_MEMORIES = "memories"
        const val KEY_ID = "id"
        const val KEY_TITLE = "title"
        const val KEY_BODY = "body"
        const val KEY_MOOD = "mood"
        const val KEY_MARKED = "marked"
        const val KEY_CREATED_AT = "createdAtMillis"
    }
}
