package com.example.habittracker1.ui.theme

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.habittracker1.model.Habit
import androidx.compose.material3.CardDefaults
import androidx.compose.ui.graphics.Color

@Composable
fun HabitCard(habit: Habit, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
            .clickable { onClick() },

        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFFFEBEE)
        )
    ) {
        Row(modifier = Modifier.padding(16.dp)) {
            Text(text = habit.icon)
            Spacer(modifier = Modifier.width(12.dp))
            Text(text = habit.title)
            Spacer(modifier = Modifier.weight(1f))
            Text(text = if (habit.isDone) "✅" else "❌")
        }
    }
}