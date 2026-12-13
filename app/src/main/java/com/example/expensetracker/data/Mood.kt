package com.example.expensetracker.data

/** Mood shown on a diary memory. Labels and emoji match the observed form. */
enum class Mood(
    val label: String,
    val emoji: String
) {
    HAPPY("شاد", "😊"),
    NEUTRAL("معمولی", "😐"),
    SAD("ناراحت", "😔")
}
