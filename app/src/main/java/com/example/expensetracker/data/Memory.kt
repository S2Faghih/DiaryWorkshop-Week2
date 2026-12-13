package com.example.expensetracker.data

/** One diary memory. [createdAtMillis] is the instant recorded when it is saved. */
data class Memory(
    val id: Long,
    val title: String,
    val body: String,
    val mood: Mood,
    val marked: Boolean,
    val createdAtMillis: Long
)
