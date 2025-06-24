package com.emilien.aquanote.screens


import android.content.Context
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.tooling.preview.Preview
import com.emilien.aquanote.entities.PoolSession
import com.emilien.aquanote.persistance.AquaNoteDatabase
import com.emilien.aquanote.persistance.SessionViewModel
import com.emilien.aquanote.persistance.SessionViewModelFactory
import com.emilien.aquanote.ui.cancelSessionNotification
import com.emilien.aquanote.ui.showChronoNotification

@Preview
@Composable
fun SessionScreen(modifier: Modifier = Modifier) {
    var distanceText by remember { mutableStateOf("") }
    val focusManager = LocalFocusManager.current
    val context = LocalContext.current
    val dao = remember {
        AquaNoteDatabase.getInstance(context).sessionDao()
    }
    val viewModelFactory = remember { SessionViewModelFactory(dao) }
    val viewModel: SessionViewModel = viewModel(factory = viewModelFactory)

    val sharedPrefs = context.getSharedPreferences("session_pref", Context.MODE_PRIVATE)

    var isSessionActive by remember { mutableStateOf(sharedPrefs.getBoolean("session_active", false)) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally // centre horizontalement
    ) {
        Text(
            text = if (isSessionActive) "Séance en cours..." else "Prêt à démarrer",
            style = MaterialTheme.typography.headlineMedium
        )

        if (!isSessionActive) {
            Button(
                onClick = {
                    distanceText = ""
                    isSessionActive = true
                    sharedPrefs.edit().putBoolean("session_active", isSessionActive).apply()

                    val startTime = System.currentTimeMillis()
                    sharedPrefs.edit().putLong("date_debut", startTime).apply()
                    showChronoNotification(context, startTime)

                    // decrease entry
                    sharedPrefs.edit().putInt("currentEntries", (sharedPrefs.getInt("currentEntries", 10)-1).coerceAtLeast(0)).apply()

                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Démarrer la séance")
            }
        } else {
            OutlinedTextField(
                value = distanceText,
                onValueChange = { newValue ->
                    if (newValue.matches(Regex("^\\d*\\.?\\d*\$"))) {
                        distanceText = newValue
                    }
                },
                label = { Text("Distance parcourue (km)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            Button(
                onClick = {
                    isSessionActive = false
                    sharedPrefs.edit().putBoolean("session_active", isSessionActive).apply()

                    cancelSessionNotification(context)

                    focusManager.clearFocus()
                    val distance = distanceText.toDoubleOrNull() ?: 0.0
                    val now = System.currentTimeMillis()
                    val date_debut = sharedPrefs.getLong("date_debut", now)
                    val session = PoolSession(date = now, durationMillis = now - date_debut, distanceKm = distance)
                    viewModel.insertSession(session)
                    distanceText = ""
                },
                enabled = distanceText.isNotBlank(),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Fin de séance")
            }
        }
    }
}
