package com.example.expensetracker.ui.diary

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import com.example.expensetracker.data.Mood
import com.example.expensetracker.ui.theme.ExpenseTrackerTheme

/**
 * Create/edit screen.
 *
 * Only the middle section scrolls: the top bar and the bottom save button are
 * fixed, and imePadding keeps both above the keyboard.
 */
@Composable
fun MemoryFormScreen(
    screenTitle: String,
    title: String,
    body: String,
    mood: Mood,
    marked: Boolean,
    saveEnabled: Boolean,
    onTitleChange: (String) -> Unit,
    onBodyChange: (String) -> Unit,
    onMoodChange: (Mood) -> Unit,
    onMarkedChange: (Boolean) -> Unit,
    onBack: () -> Unit,
    onSave: () -> Unit,
    modifier: Modifier = Modifier
) {
    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
        Scaffold(modifier = modifier.fillMaxSize()) { innerPadding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .consumeWindowInsets(innerPadding)
                    .imePadding()
            ) {
                FormTopBar(
                    screenTitle = screenTitle,
                    onBack = onBack,
                    onSave = onSave,
                    saveEnabled = saveEnabled,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                )
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Text(
                        text = "جزئیات خاطره",
                        style = MaterialTheme.typography.titleMedium,
                        modifier = Modifier.fillMaxWidth(),
                        textAlign = TextAlign.Start
                    )
                    OutlinedTextField(
                        value = title,
                        onValueChange = onTitleChange,
                        label = { Text(text = "عنوان") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )
                    OutlinedTextField(
                        value = body,
                        onValueChange = onBodyChange,
                        label = { Text(text = "متن خاطره") },
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 160.dp)
                    )
                    Text(
                        text = "حال و هوا",
                        style = MaterialTheme.typography.titleMedium,
                        modifier = Modifier.fillMaxWidth(),
                        textAlign = TextAlign.Start
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Mood.entries.forEach { option ->
                            MoodOption(
                                mood = option,
                                selected = option == mood,
                                onClick = { onMoodChange(option) },
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "نشان‌دار",
                                style = MaterialTheme.typography.titleMedium
                            )
                            Text(
                                text = "برای پیدا کردن سریع‌تر این خاطره",
                                style = MaterialTheme.typography.bodyMedium
                            )
                        }
                        Switch(checked = marked, onCheckedChange = onMarkedChange)
                    }
                }
                Button(
                    onClick = onSave,
                    enabled = saveEnabled,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 12.dp)
                ) {
                    Text(text = "ذخیره خاطره")
                }
            }
        }
    }
}

@Composable
private fun FormTopBar(
    screenTitle: String,
    onBack: () -> Unit,
    onSave: () -> Unit,
    saveEnabled: Boolean,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        TextButton(onClick = onBack) {
            Text(text = "بازگشت")
        }
        Text(
            text = screenTitle,
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            modifier = Modifier.weight(1f)
        )
        Button(onClick = onSave, enabled = saveEnabled) {
            Text(text = "ذخیره")
        }
    }
}

@Composable
private fun MoodOption(
    mood: Mood,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    // Soft shadow in light theme only, so dark theme does not look muddy.
    val isLightSurface = MaterialTheme.colorScheme.surface.luminance() > 0.5f
    Card(
        onClick = onClick,
        modifier = modifier,
        elevation = CardDefaults.cardElevation(
            defaultElevation = if (isLightSurface) 3.dp else 1.dp
        ),
        border = if (selected) {
            BorderStroke(2.dp, MaterialTheme.colorScheme.primary)
        } else {
            null
        }
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(text = mood.emoji, style = MaterialTheme.typography.headlineMedium)
            Text(
                text = mood.label,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun MemoryFormScreenPreview() {
    ExpenseTrackerTheme {
        MemoryFormScreen(
            screenTitle = "خاطره جدید",
            title = "",
            body = "",
            mood = Mood.NEUTRAL,
            marked = false,
            saveEnabled = false,
            onTitleChange = {},
            onBodyChange = {},
            onMoodChange = {},
            onMarkedChange = {},
            onBack = {},
            onSave = {}
        )
    }
}
