package com.example.expensetracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import com.example.expensetracker.ui.diary.DiaryListScreen
import com.example.expensetracker.ui.diary.DiaryListViewModel
import com.example.expensetracker.ui.diary.MemoryFormScreen
import com.example.expensetracker.ui.theme.ExpenseTrackerTheme

class MainActivity : ComponentActivity() {

    private val viewModel: DiaryListViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val darkThemePreference by viewModel.darkTheme.collectAsState()
            val uiSize by viewModel.uiSize.collectAsState()
            val darkTheme = darkThemePreference ?: isSystemInDarkTheme()
            ExpenseTrackerTheme(darkTheme = darkTheme, uiSize = uiSize) {
                val memories by viewModel.filteredMemories.collectAsState()
                val searchQuery by viewModel.searchQuery.collectAsState()
                val moodFilter by viewModel.moodFilter.collectAsState()
                val form by viewModel.form.collectAsState()
                val saveMessage by viewModel.saveMessage.collectAsState()
                // Hoisted so the list scroll position survives a trip to the form.
                val listState = rememberLazyListState()
                val currentForm = form
                if (currentForm == null) {
                    DiaryListScreen(
                        memories = memories,
                        searchQuery = searchQuery,
                        moodFilter = moodFilter,
                        onSearchQueryChange = viewModel::updateSearchQuery,
                        onClearSearch = viewModel::clearSearchQuery,
                        onMoodFilterChange = viewModel::updateMoodFilter,
                        darkTheme = darkTheme,
                        onDarkThemeChange = viewModel::updateDarkTheme,
                        uiSize = uiSize,
                        onUiSizeChange = viewModel::updateUiSize,
                        saveMessage = saveMessage,
                        onSaveMessageShown = viewModel::clearSaveMessage,
                        onAddClick = viewModel::openNewMemory,
                        onMemoryClick = viewModel::openMemory,
                        onDeleteMemory = viewModel::deleteMemory,
                        listState = listState
                    )
                } else {
                    // System back behaves exactly like the بازگشت button and
                    // never closes the activity while the form is open.
                    BackHandler(enabled = true, onBack = viewModel::back)
                    MemoryFormScreen(
                        screenTitle = currentForm.screenTitle,
                        title = currentForm.title,
                        body = currentForm.body,
                        mood = currentForm.mood,
                        marked = currentForm.marked,
                        saveEnabled = currentForm.canSave,
                        onTitleChange = viewModel::updateTitle,
                        onBodyChange = viewModel::updateBody,
                        onMoodChange = viewModel::updateMood,
                        onMarkedChange = viewModel::updateMarked,
                        onBack = viewModel::back,
                        onSave = viewModel::save
                    )
                }
            }
        }
    }
}
