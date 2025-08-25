package com.emilien.aquanote.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.Pool
import androidx.compose.material3.*
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.emilien.aquanote.entities.PoolSession
import com.emilien.aquanote.persistance.AquaNoteDatabase
import com.emilien.aquanote.persistance.SessionViewModel
import com.emilien.aquanote.persistance.SessionViewModelFactory
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import androidx.compose.material.DismissDirection
import androidx.compose.material.DismissValue
import androidx.compose.material.SwipeToDismiss
import androidx.compose.material.rememberDismissState
import androidx.compose.material3.Icon
import androidx.compose.foundation.background
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Speed
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.draw.clip
import kotlinx.coroutines.launch
import kotlin.math.max

// Représente une séance
@OptIn(ExperimentalMaterialApi::class)
@Composable
fun HistoryScreen() {
    val context = LocalContext.current
    val dao = remember { AquaNoteDatabase.getInstance(context).sessionDao() }
    val viewModelFactory = remember { SessionViewModelFactory(dao) }
    val viewModel: SessionViewModel = viewModel(factory = viewModelFactory)
    val sessions by viewModel.sessions.observeAsState(initial = emptyList())
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    Scaffold(
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) }
    ) { padding ->
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
                .padding(padding)
        ) {
            Text(
                text = "Historique des séances",
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.padding(bottom = 12.dp),
            )

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(sessions, key = { it.id }) { session ->
                    val dismissState = rememberDismissState(
                        confirmStateChange = { dismissValue ->
                            if (dismissValue == DismissValue.DismissedToStart) {
                                viewModel.deleteSession(session)

                                // Afficher le Snackbar avec option Annuler
                                scope.launch {
                                    val result = snackbarHostState.showSnackbar(
                                        message = "Séance supprimée",
                                        actionLabel = "Annuler",
                                        duration = SnackbarDuration.Short
                                    )

                                    if (result == SnackbarResult.ActionPerformed) {
                                        viewModel.insertSession(session)
                                    }
                                }

                                true
                            } else {
                                false
                            }
                        }
                    )

                    SwipeToDismiss(
                        state = dismissState,
                        directions = setOf(DismissDirection.EndToStart),
                        background = {
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(1.dp)
                                    .clip(MaterialTheme.shapes.medium)
                                    .background(MaterialTheme.colorScheme.error)
                                    .padding(10.dp),
                                contentAlignment = Alignment.CenterEnd
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Delete,
                                    contentDescription = "Supprimer",
                                    tint = MaterialTheme.colorScheme.onError
                                )
                            }
                        },
                        dismissContent = {
                            SessionCard(session)
                        }
                    )
                }
            }
        }
    }
}
fun formatDate(epochMillis: Long): String {
    val sdf = SimpleDateFormat("dd/MM/yy", Locale.getDefault())
    return sdf.format(Date(epochMillis))
}

fun formatDuration(durationMillis: Long): String {
    val totalMinutes = durationMillis / 60000
    val hours = totalMinutes / 60
    val minutes = totalMinutes % 60
    return "${hours}h${minutes.toString().padStart(2, '0')}"
}

@Composable
fun SessionCard(poolSession: PoolSession) {
    val tempsVestiaire = 15
    val tempsPause = 1.5 * poolSession.distanceKm // 1min30 par km

    val allure = max(poolSession.durationMillis / (1000.0 * 60) - tempsVestiaire - tempsPause, 0.0) / (poolSession.distanceKm*10)

    val allureMinute = allure.toInt()
    val allureSeconde = ((allure-allureMinute)*60).toInt()
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        shape = MaterialTheme.shapes.medium
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            InfoRowWithId(
                icon = Icons.Default.CalendarToday,
                label = "Date",
                value = formatDate(poolSession.date),
                id = poolSession.id
            )
            InfoRow(
                icon = Icons.Default.AccessTime,
                label = "Durée",
                value = formatDuration(poolSession.durationMillis)
            )
            InfoRow(
                icon = Icons.Default.Pool,
                label = "Distance",
                value = "${poolSession.distanceKm} km"
            )
            InfoRow(
                icon = Icons.Default.Speed,
                label = "Allure",
                value = String.format(
                    "%d min %d s /100m",
                    allureMinute, allureSeconde
                )
            )
        }
    }
}

@Composable
fun InfoRow(icon: ImageVector, label: String, value: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .padding(vertical = 2.dp)
            .fillMaxWidth()
    ) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            tint = MaterialTheme.colorScheme.primary
        )
        Spacer(Modifier.width(8.dp))
        Text(buildAnnotatedString {
            append("$label : ")
            withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
                append(value)
            }
        }, style = MaterialTheme.typography.bodyMedium)
    }
}

@Composable
fun InfoRowWithId(icon: ImageVector, label: String, value: String, id: Long) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .padding(vertical = 2.dp)
            .fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = icon,
                contentDescription = label,
                tint = MaterialTheme.colorScheme.primary
            )
            Spacer(Modifier.width(8.dp))
            Text(buildAnnotatedString {
                append("$label : ")
                withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
                    append(value)
                }
            }, style = MaterialTheme.typography.bodyMedium)
        }
        Text(buildAnnotatedString {
            withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
                append("#$id")
            }
        }, style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.secondary)
    }
}