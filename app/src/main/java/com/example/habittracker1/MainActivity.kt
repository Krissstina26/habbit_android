package com.example.habittracker1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.habittracker1.ui.theme.HabitScreen
import com.example.habittracker1.ui.theme.HabitTracker1Theme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge( )

        setContent {
            HabitTracker1Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) {
                    HabitScreen()
                }
            }
        }
    }
}