package com.example.aislate.presentation

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.aislate.presentation.navigation.AppNavGraph
import com.example.aislate.ui.theme.AISlateTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.Companion.light(
                Color.TRANSPARENT, // Scrim color
                Color.TRANSPARENT  // Detects if icons should be dark/light
            ),
            navigationBarStyle = SystemBarStyle.Companion.dark(
                Color.TRANSPARENT
            )
        )
        setContent {
            AISlateTheme {
                AppNavGraph()
            }
        }
    }
}