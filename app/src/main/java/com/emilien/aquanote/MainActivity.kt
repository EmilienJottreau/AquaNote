package com.emilien.aquanote

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.emilien.aquanote.navigation.NavGraph
import com.emilien.aquanote.ui.theme.AquaNoteTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AquaNoteTheme {
                NavGraph() // ← plus de MainScreen ici
            }
        }
    }
}