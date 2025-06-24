package com.emilien.aquanote.navigation

import android.content.Context
import android.content.SharedPreferences
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Badge
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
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
fun rememberEntriesLeft(): Int {
    val context = LocalContext.current
    val sharedPrefs = context.getSharedPreferences("session_pref", Context.MODE_PRIVATE)

    val entriesState = remember { mutableStateOf(sharedPrefs.getInt("currentEntries", 10)) }

    DisposableEffect(sharedPrefs) {
        val listener = SharedPreferences.OnSharedPreferenceChangeListener { _, key ->
            if (key == "currentEntries") {
                entriesState.value = sharedPrefs.getInt("currentEntries", 10)
            }
        }
        sharedPrefs.registerOnSharedPreferenceChangeListener(listener)

        onDispose {
            sharedPrefs.unregisterOnSharedPreferenceChangeListener(listener)
        }
    }

    return entriesState.value
}
@Composable
fun BottomNavBar(navController: NavController) {

    val entriesLeft = rememberEntriesLeft()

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
                icon = {
                    if (item.route == Screen.Credits.route && entriesLeft > 0) {
                        BadgedBox(
                            badge = {
                                Badge {
                                    Text(entriesLeft.toString())
                                }
                            }
                        ) {
                            Icon(item.icon, contentDescription = item.label)
                        }
                    } else {
                        Icon(item.icon, contentDescription = item.label)
                    }
                }
            )
        }
    }
}