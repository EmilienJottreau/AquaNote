package com.emilien.aquanote.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.tooling.preview.Preview

@Preview
@Composable
fun SessionScreen() {
    var isSessionActive by remember { mutableStateOf(false) }
    var distanceText by remember { mutableStateOf("") }
    val focusManager = LocalFocusManager.current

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
                    // 👉 TODO: sauvegarder séance ici
                    // println("Séance terminée avec $distanceText km")
                },
                enabled = distanceText.isNotBlank(),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Fin de séance")
            }
        }
    }
}
