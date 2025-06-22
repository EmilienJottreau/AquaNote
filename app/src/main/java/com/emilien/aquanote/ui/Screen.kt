package com.emilien.aquanote.ui

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CardMembership
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Screen(val route: String, val title: String, val icon: ImageVector) {
    object Session : Screen("session", "Séance", Icons.Filled.PlayArrow)
    object Credits : Screen("credits", "Entrées", Icons.Filled.CardMembership)
    object History : Screen("history", "Historique", Icons.Filled.History)
}