package com.emilien.aquanote.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.emilien.aquanote.ui.Screen

data class BottomNavItem(
    val route: String,
    val label: String,
    val icon: ImageVector
)

private val items = listOf(
    BottomNavItem(Screen.Session.route, Screen.Session.title, Screen.Session.icon),
    BottomNavItem(Screen.Credits.route, Screen.Credits.title, Screen.Credits.icon),
    BottomNavItem(Screen.History.route, Screen.History.title, Screen.History.icon),
)

@Composable
fun BottomNavBar(navController: NavController) {

    val navBackStackEntry = navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry.value?.destination?.route

    NavigationBar {
        items.forEach { item ->
            NavigationBarItem(
                selected = currentRoute == item.route,
                onClick = {
                    if (currentRoute != item.route) {
                        navController.navigate(item.route) {
                            popUpTo(Screen.Session.route)
                            launchSingleTop = true
                        }
                    }
                },
                label = { Text(item.label) },
                icon = { Icon(item.icon, contentDescription = item.label) }
            )
        }
    }
}