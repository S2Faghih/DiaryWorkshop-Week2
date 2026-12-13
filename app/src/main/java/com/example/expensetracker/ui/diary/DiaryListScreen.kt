package com.example.expensetracker.ui.diary

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animate
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.gestures.draggable
import androidx.compose.foundation.gestures.rememberDraggableState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.absoluteOffset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import com.example.expensetracker.R
import com.example.expensetracker.data.Memory
import com.example.expensetracker.data.Mood
import com.example.expensetracker.data.UiSize
import com.example.expensetracker.ui.theme.ExpenseTrackerTheme
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import kotlin.math.abs
import kotlin.math.roundToInt

private val DeleteRed = Color(0xFFB3261E)
private val TealContainer = Color(0xFF1F6F78)
private val StarYellow = Color(0xFFFFC107)
private val MemoryCardShape = RoundedCornerShape(16.dp)

@Composable
fun DiaryListScreen(
    memories: List<Memory>,
    searchQuery: String,
    moodFilter: Mood?,
    onSearchQueryChange: (String) -> Unit,
    onClearSearch: () -> Unit,
    onMoodFilterChange: (Mood?) -> Unit,
    darkTheme: Boolean,
    onDarkThemeChange: (Boolean) -> Unit,
    uiSize: UiSize,
    onUiSizeChange: (UiSize) -> Unit,
    saveMessage: String?,
    onSaveMessageShown: () -> Unit,
    onAddClick: () -> Unit,
    onMemoryClick: (Long) -> Unit,
    onDeleteMemory: (Long) -> Unit,
    modifier: Modifier = Modifier,
    listState: LazyListState = rememberLazyListState()
) {
    val snackbarHostState = remember { SnackbarHostState() }
    LaunchedEffect(saveMessage) {
        val message = saveMessage ?: return@LaunchedEffect
        snackbarHostState.showSnackbar(message)
        onSaveMessageShown()
    }
    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
        Scaffold(
            modifier = modifier.fillMaxSize(),
            snackbarHost = { SnackbarHost(snackbarHostState) },
            floatingActionButton = {
                FloatingActionButton(onClick = onAddClick) {
                    Text(text = "+")
                }
            }
        ) { innerPadding ->
            DiaryListContent(
                memories = memories,
                searchQuery = searchQuery,
                moodFilter = moodFilter,
                onSearchQueryChange = onSearchQueryChange,
                onClearSearch = onClearSearch,
                onMoodFilterChange = onMoodFilterChange,
                darkTheme = darkTheme,
                onDarkThemeChange = onDarkThemeChange,
                uiSize = uiSize,
                onUiSizeChange = onUiSizeChange,
                onMemoryClick = onMemoryClick,
                onDeleteMemory = onDeleteMemory,
                listState = listState,
                modifier = Modifier.padding(innerPadding)
            )
        }
    }
}

@Composable
private fun DiaryListContent(
    memories: List<Memory>,
    searchQuery: String,
    moodFilter: Mood?,
    onSearchQueryChange: (String) -> Unit,
    onClearSearch: () -> Unit,
    onMoodFilterChange: (Mood?) -> Unit,
    darkTheme: Boolean,
    onDarkThemeChange: (Boolean) -> Unit,
    uiSize: UiSize,
    onUiSizeChange: (UiSize) -> Unit,
    onMemoryClick: (Long) -> Unit,
    onDeleteMemory: (Long) -> Unit,
    listState: LazyListState,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "\u062f\u0641\u062a\u0631 \u062e\u0627\u0637\u0631\u0627\u062a",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Start,
                    modifier = Modifier.fillMaxWidth()
                )
                Text(
                    text = "\u062e\u0627\u0637\u0631\u0647\u200c\u0647\u0627\u06cc \u0631\u0648\u0632\u0627\u0646\u0647",
                    style = MaterialTheme.typography.titleMedium,
                    textAlign = TextAlign.Start,
                    modifier = Modifier.fillMaxWidth()
                )
            }
            ThemeSwitch(
                darkTheme = darkTheme,
                onDarkThemeChange = onDarkThemeChange
            )
        }
        SearchAndMoodFilters(
            searchQuery = searchQuery,
            moodFilter = moodFilter,
            onSearchQueryChange = onSearchQueryChange,
            onClearSearch = onClearSearch,
            onMoodFilterChange = onMoodFilterChange,
            uiSize = uiSize,
            onUiSizeChange = onUiSizeChange,
            modifier = Modifier.padding(top = 16.dp)
        )
        Text(
            text = "${memories.size} \u062e\u0627\u0637\u0631\u0647",
            style = MaterialTheme.typography.bodyLarge,
            textAlign = TextAlign.Start,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp, bottom = 16.dp)
        )
        if (memories.isEmpty()) {
            EmptyMemories(modifier = Modifier.weight(1f))
        } else {
            LazyColumn(
                state = listState,
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                contentPadding = PaddingValues(bottom = 96.dp)
            ) {
                items(memories, key = { it.id }) { memory ->
                    SwipeToDeleteMemory(
                        memory = memory,
                        onClick = { onMemoryClick(memory.id) },
                        onDelete = { onDeleteMemory(memory.id) }
                    )
                }
            }
        }
    }
}

/**
 * The label always sits on the right of the switch (reference RTL layout),
 * so the group is laid out explicitly left-to-right.
 */
@Composable
private fun ThemeSwitch(
    darkTheme: Boolean,
    onDarkThemeChange: (Boolean) -> Unit
) {
    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Switch(checked = darkTheme, onCheckedChange = onDarkThemeChange)
            Text(
                text = if (darkTheme) "\u062a\u06cc\u0631\u0647" else "\u0631\u0648\u0634\u0646",
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier.padding(start = 8.dp)
            )
        }
    }
}

@Composable
private fun EmptyMemories(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier.fillMaxWidth(),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Surface(
                color = TealContainer,
                shape = RoundedCornerShape(20.dp),
                modifier = Modifier.size(88.dp)
            ) {
                Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_notebook),
                        contentDescription = null,
                        tint = Color(0xFFE3F7F8),
                        modifier = Modifier.size(44.dp)
                    )
                }
            }
            Text(
                text = "\u062e\u0627\u0637\u0631\u0647\u200c\u0627\u06cc \u06cc\u0627\u0641\u062a \u0646\u0634\u062f",
                style = MaterialTheme.typography.titleMedium,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(top = 16.dp)
            )
        }
    }
}

@Composable
private fun SearchAndMoodFilters(
    searchQuery: String,
    moodFilter: Mood?,
    onSearchQueryChange: (String) -> Unit,
    onClearSearch: () -> Unit,
    onMoodFilterChange: (Mood?) -> Unit,
    uiSize: UiSize,
    onUiSizeChange: (UiSize) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        OutlinedTextField(
            value = searchQuery,
            onValueChange = onSearchQueryChange,
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            label = { Text(text = "\u062c\u0633\u062a\u062c\u0648 \u062f\u0631 \u0639\u0646\u0648\u0627\u0646 \u06cc\u0627 \u0645\u062a\u0646") },
            trailingIcon = {
                if (searchQuery.isNotEmpty()) {
                    TextButton(onClick = onClearSearch) {
                        Text(text = "\u067e\u0627\u06a9")
                    }
                }
            }
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            SizeMenu(
                uiSize = uiSize,
                onUiSizeChange = onUiSizeChange,
                modifier = Modifier.weight(1f)
            )
            MoodMenu(
                moodFilter = moodFilter,
                onMoodFilterChange = onMoodFilterChange,
                modifier = Modifier.weight(1f)
            )
        }
        Text(
            text = moodFilter?.label ?: "\u0647\u0645\u0647 \u062d\u0627\u0644\u200c\u0647\u0627",
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Start
        )
    }
}

@Composable
private fun SizeMenu(
    uiSize: UiSize,
    onUiSizeChange: (UiSize) -> Unit,
    modifier: Modifier = Modifier
) {
    var expanded by remember { mutableStateOf(false) }
    Box(modifier = modifier) {
        OutlinedButton(onClick = { expanded = true }, modifier = Modifier.fillMaxWidth()) {
            Text(text = "\u0627\u0646\u062f\u0627\u0632\u0647: " + uiSize.label)
        }
        DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            UiSize.entries.forEach { size ->
                DropdownMenuItem(
                    text = { Text(text = size.label) },
                    onClick = {
                        onUiSizeChange(size)
                        expanded = false
                    }
                )
            }
        }
    }
}

@Composable
private fun MoodMenu(
    moodFilter: Mood?,
    onMoodFilterChange: (Mood?) -> Unit,
    modifier: Modifier = Modifier
) {
    var expanded by remember { mutableStateOf(false) }
    val label = if (moodFilter == null) {
        "\u062d\u0627\u0644 \u0648 \u0647\u0648\u0627"
    } else {
        moodFilter.emoji + " " + moodFilter.label
    }
    Box(modifier = modifier) {
        OutlinedButton(onClick = { expanded = true }, modifier = Modifier.fillMaxWidth()) {
            Text(text = label)
        }
        DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            DropdownMenuItem(
                text = { Text(text = "\u0647\u0645\u0647 \u062d\u0627\u0644\u200c\u0647\u0627") },
                onClick = {
                    onMoodFilterChange(null)
                    expanded = false
                }
            )
            Mood.entries.forEach { mood ->
                DropdownMenuItem(
                    text = { Text(text = mood.emoji + " " + mood.label) },
                    onClick = {
                        onMoodFilterChange(mood)
                        expanded = false
                    }
                )
            }
        }
    }
}

/**
 * Swipe to delete in both directions.
 *
 * The card itself is translated over a red background, so the red is only
 * visible in the exposed strip. Deletion happens only when the card has been
 * dragged strictly more than half of its measured width; exactly half settles
 * back. Velocity is intentionally ignored so the 50% rule is exact.
 */
@Composable
private fun SwipeToDeleteMemory(
    memory: Memory,
    onClick: () -> Unit,
    onDelete: () -> Unit
) {
    var dragOffset by remember { mutableFloatStateOf(0f) }
    val cardWidthPx = remember { mutableIntStateOf(0) }
    var settleJob by remember { mutableStateOf<Job?>(null) }

    // Read the live offset synchronously so the release threshold is exact.
    val dragState = rememberDraggableState { delta ->
        val width = cardWidthPx.intValue.toFloat()
        if (width <= 0f) return@rememberDraggableState
        dragOffset = (dragOffset + delta).coerceIn(-width, width)
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .onSizeChanged { cardWidthPx.intValue = it.width }
            .clip(MemoryCardShape)
    ) {
        // Red delete background, same rounded shape as the card so nothing
        // shows through while the card is at rest.
        Box(
            modifier = Modifier
                .matchParentSize()
                .background(DeleteRed),
            contentAlignment = Alignment.Center
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_delete),
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(26.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "حذف خاطره",
                    color = Color.White,
                    style = MaterialTheme.typography.titleMedium
                )
            }
        }
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .absoluteOffset { IntOffset(dragOffset.roundToInt(), 0) }
                .draggable(
                    state = dragState,
                    orientation = Orientation.Horizontal,
                    onDragStarted = { settleJob?.cancel() },
                    onDragStopped = {
                        val width = cardWidthPx.intValue.toFloat()
                        val from = dragOffset
                        if (width > 0f && abs(from) > width / 2f) {
                            val direction = if (from > 0f) 1f else -1f
                            settleJob = launch {
                                animate(
                                    initialValue = from,
                                    targetValue = direction * width,
                                    animationSpec = tween(durationMillis = 180)
                                ) { value, _ -> dragOffset = value }
                                onDelete()
                                // If the write failed the row is still here, so
                                // never leave it parked off screen.
                                dragOffset = 0f
                            }
                        } else {
                            settleJob = launch {
                                animate(
                                    initialValue = from,
                                    targetValue = 0f,
                                    animationSpec = spring(
                                        dampingRatio = Spring.DampingRatioNoBouncy,
                                        stiffness = Spring.StiffnessMediumLow
                                    )
                                ) { value, _ -> dragOffset = value }
                            }
                        }
                    }
                )
        ) {
            MemoryCard(memory = memory, onClick = onClick)
        }
    }
}

@Composable
private fun MemoryCard(memory: Memory, onClick: () -> Unit) {
    val moodColor = when (memory.mood) {
        Mood.HAPPY -> Color(0xFF2E7D32)
        Mood.NEUTRAL -> Color(0xFF1565C0)
        Mood.SAD -> Color(0xFFC62828)
    }
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = MemoryCardShape,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, Color(0xFF8A8A8A))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Surface(
                    color = TealContainer,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.size(48.dp)
                ) {
                    Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                        Text(
                            text = memory.mood.emoji,
                            style = MaterialTheme.typography.headlineSmall
                        )
                    }
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = memory.title,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.fillMaxWidth(),
                        textAlign = TextAlign.Start,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = formatMemoryTimestamp(memory.createdAtMillis),
                        style = MaterialTheme.typography.bodyMedium.copy(
                            textDirection = TextDirection.Ltr
                        ),
                        modifier = Modifier.fillMaxWidth(),
                        textAlign = TextAlign.End,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
            Text(
                text = memory.body,
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Start,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Surface(
                    color = moodColor,
                    shape = RoundedCornerShape(50),
                    contentColor = Color.White
                ) {
                    Text(
                        text = memory.mood.label,
                        style = MaterialTheme.typography.labelLarge,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                    )
                }
                // Marked: filled yellow star + نشان‌دار.
                // Unmarked: hollow star + عادی.
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(
                        painter = painterResource(
                            id = if (memory.marked) {
                                R.drawable.ic_star_filled
                            } else {
                                R.drawable.ic_star_outline
                            }
                        ),
                        contentDescription = null,
                        tint = if (memory.marked) {
                            StarYellow
                        } else {
                            MaterialTheme.colorScheme.onSurfaceVariant
                        },
                        modifier = Modifier.size(18.dp)
                    )
                    Text(
                        text = if (memory.marked) {
                            "نشان‌دار"
                        } else {
                            "عادی"
                        },
                        style = MaterialTheme.typography.labelLarge
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun DiaryListScreenPreview() {
    ExpenseTrackerTheme {
        DiaryListScreen(
            searchQuery = "",
            moodFilter = null,
            onSearchQueryChange = {},
            onClearSearch = {},
            onMoodFilterChange = {},
            darkTheme = true,
            onDarkThemeChange = {},
            uiSize = UiSize.MEDIUM,
            onUiSizeChange = {},
            memories = listOf(
                Memory(
                    id = 1,
                    title = "\u062a\u0639\u0637\u06cc\u0644\u06cc \u062a\u0647\u0631\u0627\u0646",
                    body = "\u062a\u0642\u0631\u06cc\u0628\u0627 \u06a9\u0644 \u06a9\u0634\u0648\u0631 \u062a\u0627 \u0622\u062e\u0631 \u0622\u0630\u0631 \u062a\u0639\u0637\u06cc\u0644 \u0634\u062f.",
                    mood = Mood.NEUTRAL,
                    marked = true,
                    createdAtMillis = 1_765_400_000_000L
                )
            ),
            saveMessage = null,
            onSaveMessageShown = {},
            onAddClick = {},
            onMemoryClick = {},
            onDeleteMemory = {}
        )
    }
}
