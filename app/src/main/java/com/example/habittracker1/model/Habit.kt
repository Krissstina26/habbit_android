package com.example.habittracker1.model

data class Habit(
    val id: Int,
    val title: String,
    val icon: String,
    val isDone: Boolean = false
)