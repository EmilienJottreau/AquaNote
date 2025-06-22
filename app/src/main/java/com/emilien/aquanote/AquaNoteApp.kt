package com.emilien.aquanote

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import com.emilien.aquanote.navigation.NavGraph

@Composable
fun AquaNoteApp() {
    MaterialTheme {
        Surface {
            NavGraph()
        }
    }
}