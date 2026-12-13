package com.example.expensetracker.ui.diary

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.example.expensetracker.data.Memory
import com.example.expensetracker.data.MemoryStore
import com.example.expensetracker.data.Mood
import com.example.expensetracker.data.UiSize
import com.example.expensetracker.data.UserPreferences
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import androidx.lifecycle.viewModelScope
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/** List plus the new-memory form. The list is loaded once at startup. */
class DiaryListViewModel(application: Application) : AndroidViewModel(application) {

    private val store = MemoryStore(application)
    private val preferences = UserPreferences(application)

    private val _memories = MutableStateFlow(store.load())
    val memories: StateFlow<List<Memory>> = _memories.asStateFlow()

    private val _form = MutableStateFlow<MemoryFormState?>(null)
    val form: StateFlow<MemoryFormState?> = _form.asStateFlow()

    private val _saveMessage = MutableStateFlow<String?>(null)
    val saveMessage: StateFlow<String?> = _saveMessage.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _moodFilter = MutableStateFlow<Mood?>(null)
    val moodFilter: StateFlow<Mood?> = _moodFilter.asStateFlow()

    val filteredMemories: StateFlow<List<Memory>> = combine(
        _memories,
        _searchQuery,
        _moodFilter
    ) { memories, query, mood ->
        filterMemories(memories, query, mood)
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = filterMemories(_memories.value, _searchQuery.value, _moodFilter.value)
    )

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun clearSearchQuery() {
        _searchQuery.value = ""
    }

    fun updateMoodFilter(mood: Mood?) {
        _moodFilter.value = mood
    }

    private val _darkTheme = MutableStateFlow(preferences.loadDarkTheme())
    val darkTheme: StateFlow<Boolean?> = _darkTheme.asStateFlow()

    private val _uiSize = MutableStateFlow(preferences.loadUiSize())
    val uiSize: StateFlow<UiSize> = _uiSize.asStateFlow()

    fun updateDarkTheme(enabled: Boolean) {
        if (!preferences.saveDarkTheme(enabled)) return
        _darkTheme.value = enabled
    }

    fun updateUiSize(size: UiSize) {
        if (!preferences.saveUiSize(size)) return
        _uiSize.value = size
    }

    fun openNewMemory() {
        _form.value = MemoryFormState()
    }

    fun openMemory(id: Long) {
        val memory = _memories.value.find { it.id == id } ?: return
        _form.value = MemoryFormState(
            editingId = memory.id,
            title = memory.title,
            body = memory.body,
            mood = memory.mood,
            marked = memory.marked
        )
    }

    fun updateTitle(title: String) {
        _form.update { current -> current?.copy(title = title) }
    }

    fun updateBody(body: String) {
        _form.update { current -> current?.copy(body = body) }
    }

    fun updateMood(mood: Mood) {
        _form.update { current -> current?.copy(mood = mood) }
    }

    fun updateMarked(marked: Boolean) {
        _form.update { current -> current?.copy(marked = marked) }
    }

    fun back() {
        _form.value = null
    }

    fun clearSaveMessage() {
        _saveMessage.value = null
    }

    fun deleteMemory(id: Long) {
        val updated = _memories.value.filterNot { it.id == id }
        if (updated.size == _memories.value.size) return
        if (!store.save(updated)) return
        _memories.value = updated
    }

    /**
     * Persists a validated new memory at the front of the list.
     * A failed write leaves the form, list, and message unchanged.
     */
    fun save() {
        val current = _form.value ?: return
        if (!current.canSave) return
        val editingId = current.editingId
        val updated = if (editingId == null) {
            val savedAt = System.currentTimeMillis()
            val memory = Memory(
                id = savedAt,
                title = current.trimmedTitle,
                body = current.trimmedBody,
                mood = current.mood,
                marked = current.marked,
                createdAtMillis = savedAt
            )
            listOf(memory) + _memories.value
        } else {
            _memories.value.map { memory ->
                if (memory.id != editingId) memory
                else memory.copy(
                    title = current.trimmedTitle,
                    body = current.trimmedBody,
                    mood = current.mood,
                    marked = current.marked
                )
            }
        }
        if (!store.save(updated)) return
        _memories.value = updated
        _form.value = null
        _saveMessage.value = SAVE_MESSAGE
    }

    private companion object {
        const val SAVE_MESSAGE = "خاطره ذخیره شد"
    }
}

data class MemoryFormState(
    val editingId: Long? = null,
    val title: String = "",
    val body: String = "",
    val mood: Mood = Mood.NEUTRAL,
    val marked: Boolean = false
) {
    val screenTitle: String
        get() = if (editingId == null) "خاطره جدید" else "ویرایش خاطره"
    val trimmedTitle: String get() = title.trim()
    val trimmedBody: String get() = body.trim()
    val canSave: Boolean get() = trimmedTitle.isNotEmpty() && trimmedBody.isNotEmpty()
}


internal fun filterMemories(
    memories: List<Memory>,
    query: String,
    mood: Mood?
): List<Memory> {
    val term = query.trim()
    return memories.filter { memory ->
        val moodMatches = mood == null || memory.mood == mood
        val textMatches = term.isEmpty() ||
            memory.title.contains(term) ||
            memory.body.contains(term)
        moodMatches && textMatches
    }
}
internal fun formatMemoryTimestamp(createdAtMillis: Long): String {
    val formatter = SimpleDateFormat("HH:mm yyyy/MM/dd", Locale.US)
    return formatter.format(Date(createdAtMillis))
}
