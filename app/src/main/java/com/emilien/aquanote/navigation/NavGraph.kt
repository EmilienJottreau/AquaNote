package com.emilien.aquanote.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.emilien.aquanote.screens.CreditScreen
import com.emilien.aquanote.screens.HistoryScreen
import com.emilien.aquanote.screens.SessionScreen
import com.emilien.aquanote.ui.Screen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NavGraph(
    navController: NavHostController = rememberNavController()
) {
    val navBackStackEntry = navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry.value?.destination?.route

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        when (currentRoute) {
                            Screen.Session.route -> "AquaNote | ${Screen.Session.title}"
                            Screen.Credits.route -> "AquaNote | ${Screen.Credits.title}"
                            Screen.History.route -> "AquaNote | ${Screen.History.title}"
                            else -> "AquaNote"
                        }
                    )
                }
            )
        },
        bottomBar = {
            BottomNavBar(navController)
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Session.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Screen.Session.route) { SessionScreen() }
            composable(Screen.Credits.route) { CreditScreen() }
            composable(Screen.History.route) { HistoryScreen() }
        }
    }
}