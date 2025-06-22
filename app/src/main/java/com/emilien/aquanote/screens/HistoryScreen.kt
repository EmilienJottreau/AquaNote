package com.emilien.aquanote.screens

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.emilien.aquanote.entities.PoolSession
import com.emilien.aquanote.persistance.AquaNoteDatabase
import com.emilien.aquanote.persistance.SessionViewModel
import com.emilien.aquanote.persistance.SessionViewModelFactory

// Représente une séance
@SuppressLint("RememberReturnType")
@Composable
fun HistoryScreen() {
    // TODO: Remplacer plus tard par des données réelles depuis Room ou autre
    val dummySessions = listOf(
        PoolSession(1, 1750620361831, 12, 1.8),
        PoolSession(2, 1750620361831, 12, 1.8),
        PoolSession(3, 1750620361831, 12, 1.8),
        PoolSession(4, 1750620361831, 12, 1.8),

    )
    val context = LocalContext.current
    val dao = remember {
        AquaNoteDatabase.getInstance(context).sessionDao()
    }
    val viewModelFactory = remember { SessionViewModelFactory(dao) }
    val viewModel: SessionViewModel = viewModel(factory = viewModelFactory)

    val sessions by viewModel.sessions.observeAsState(initial = emptyList())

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
            items(sessions) { session ->
                SessionCard(session)
            }
        }
    }
}

@Composable
fun SessionCard(poolSession: PoolSession) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Séance #${poolSession.id}", style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(4.dp))
            Text("Date : ${poolSession.date}")
            Text("Durée : ${poolSession.durationMillis}")
            Text("Distance : ${poolSession.distanceKm} km")
        }
    }
}
