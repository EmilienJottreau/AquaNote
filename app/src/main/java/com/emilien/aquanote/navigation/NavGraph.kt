package com.emilien.aquanote.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.emilien.aquanote.screens.CreditScreen
import com.emilien.aquanote.screens.HistoryScreen
import com.emilien.aquanote.screens.SessionScreen

sealed class Screen(val route: String) {
    object Session : Screen("session")
    object Credits : Screen("credits")
    object History : Screen("history")
}

@Composable
fun NavGraph(
    navController: NavHostController = rememberNavController()
) {
    androidx.compose.material3.Scaffold(
        bottomBar = {
            BottomNavBar(navController)
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Session.route,
            modifier = androidx.compose.ui.Modifier.padding(innerPadding)
        ) {
            composable(Screen.Session.route) { SessionScreen() }
            composable(Screen.Credits.route) { CreditScreen() }
            composable(Screen.History.route) { HistoryScreen() }
        }
    }
}