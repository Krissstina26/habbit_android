package com.example.habittracker1.ui.theme

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.habittracker1.viewmodel.HabitViewModel

@Composable
fun HabitScreen(vm: HabitViewModel = viewModel()) {

    val habits by vm.habits.collectAsState()
    val completed = habits.count { it.isDone }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {

        Text(text = "🌟 Мої звички")

        Spacer(modifier = Modifier.height(8.dp))

        Text(text = "Сьогодні виконано: $completed / ${habits.size}")

        Spacer(modifier = Modifier.height(12.dp))

        Button(onClick = { vm.resetDay() }) {
            Text("🔄 Новий день")
        }

        Spacer(modifier = Modifier.height(12.dp))

        LazyColumn {
            items(habits) { habit ->
                HabitCard(habit = habit) {
                    vm.toggleHabit(habit.id)
                }
            }
        }
    }
}
