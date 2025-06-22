package com.emilien.aquanote.screens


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

@Preview
@Composable
fun SessionScreen(modifier: Modifier = Modifier) {
    var isSessionActive by remember { mutableStateOf(false) }
    var distanceText by remember { mutableStateOf("") }
    val focusManager = LocalFocusManager.current
    val context = LocalContext.current
    val dao = remember {
        AquaNoteDatabase.getInstance(context).sessionDao()
    }
    val viewModelFactory = remember { SessionViewModelFactory(dao) }
    val viewModel: SessionViewModel = viewModel(factory = viewModelFactory)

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
                    isSessionActive = true
                    distanceText = "" // reset au cas où
                    // 👉 TODO: demarrer séance ici (notification avec compteur de temps + enregistrement de l'heure de debut)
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
                    focusManager.clearFocus()
                    val distance = distanceText.toDoubleOrNull() ?: 0.0
                    val now = System.currentTimeMillis()
                    val session = PoolSession(date = now, durationMillis = 0, distanceKm = distance)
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
