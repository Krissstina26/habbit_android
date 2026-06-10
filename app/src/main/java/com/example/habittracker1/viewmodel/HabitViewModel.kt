package com.example.habittracker1.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.*
import com.example.habittracker1.model.Habit

class HabitViewModel : ViewModel() {

    private val _habits = MutableStateFlow(
        listOf(
            Habit(1, "Зарядка", "💪"),
            Habit(2, "Англійська", "🇬🇧"),
            Habit(3, "Прогулянка", "🚶"),
            Habit(4, "Здорова їжа", "🥗"),
            Habit(5, "Кодування", "👨‍💻"),
            Habit(6, "Ранній підйом", "⏰")
        )
    )

    val habits: StateFlow<List<Habit>> = _habits

    val completedCount: StateFlow<Int> =
        habits.map { list ->
            list.count { it.isDone }
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.Eagerly,
            initialValue = 0
        )

    fun toggleHabit(id: Int) {
        _habits.update { list ->
            list.map {
                if (it.id == id) it.copy(isDone = !it.isDone) else it
            }
        }
    }

    fun resetDay() {
        _habits.update { list ->
            list.map { it.copy(isDone = false) }
        }
    }
}