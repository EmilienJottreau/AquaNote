package com.emilien.aquanote.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

// Représente une séance
data class Session(
    val id: Int,
    val date: String,
    val duration: String,
    val distanceKm: String
)

@Composable
fun HistoryScreen() {
    // TODO: Remplacer plus tard par des données réelles depuis Room ou autre
    val dummySessions = listOf(
        Session(1, "21/06/2025", "45 min", "1.8"),
        Session(2, "18/06/2025", "30 min", "1.2"),
        Session(3, "15/06/2025", "60 min", "2.0"),
        Session(3, "15/06/2025", "60 min", "2.0"),
        Session(3, "15/06/2025", "60 min", "2.0"),
        Session(3, "15/06/2025", "60 min", "2.0"),
        Session(3, "15/06/2025", "60 min", "2.0"),
        Session(3, "15/06/2025", "60 min", "2.0"),
        Session(3, "15/06/2025", "60 min", "2.0"),
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Historique des séances",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 12.dp)
        )

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(dummySessions) { session ->
                SessionCard(session)
            }
        }
    }
}

@Composable
fun SessionCard(session: Session) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Séance #${session.id}", style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(4.dp))
            Text("Date : ${session.date}")
            Text("Durée : ${session.duration}")
            Text("Distance : ${session.distanceKm} km")
        }
    }
}
