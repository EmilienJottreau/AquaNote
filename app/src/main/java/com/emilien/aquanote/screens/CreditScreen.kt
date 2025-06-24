package com.emilien.aquanote.screens

import android.content.Context
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

@Composable
fun CreditScreen() {


    val context = LocalContext.current
    val sharedPrefs = context.getSharedPreferences("session_pref", Context.MODE_PRIVATE)

    var currentEntries by remember { mutableStateOf(sharedPrefs.getInt("currentEntries", 10)) }
    val maxEntries = 10
    val progress = currentEntries / maxEntries.toFloat()


    fun setCurrentEntry(newCurrentEntry : Int){
        sharedPrefs.edit().putInt("currentEntries", newCurrentEntry).apply()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.SpaceEvenly,
        horizontalAlignment = androidx.compose.ui.Alignment.CenterHorizontally
    ) {
        Text("Entrées restantes", style = MaterialTheme.typography.headlineMedium)

        ArcProgressBar(
            progress = progress,
            entries = currentEntries,
            modifier = Modifier.size(220.dp)
        )

        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Button(onClick = {
                currentEntries = (currentEntries - 1).coerceAtLeast(0)
                setCurrentEntry(currentEntries);
            }) {
                Text("-1")
            }
            Button(onClick = {
                currentEntries = (currentEntries + 1).coerceAtMost(maxEntries)
                setCurrentEntry(currentEntries);
            }) {
                Text("+1")
            }
        }

        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Button(onClick = {
                currentEntries = 0
                setCurrentEntry(currentEntries);
            }) {
                Text("Set à 0")
            }
            Button(onClick = {
                currentEntries = maxEntries
                setCurrentEntry(currentEntries);
            }) {
                Text("Set à 10")
            }
        }
    }
}

@Composable
fun ArcProgressBar(progress: Float, entries: Int, modifier: Modifier = Modifier) {
    val primaryColor = MaterialTheme.colorScheme.primary
    Box(contentAlignment = androidx.compose.ui.Alignment.Center, modifier = modifier) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val strokeWidth = 24f
            val diameter = size.minDimension - strokeWidth
            val topLeft = Offset(strokeWidth / 2, strokeWidth / 2)
            val arcGapAngle = 40f
            val arcStartAngle = 90f + arcGapAngle
            val arcSweepAngle = 360f - 2 * arcGapAngle

            // Arc de fond
            drawArc(
                color = Color.LightGray,
                startAngle = arcStartAngle,
                sweepAngle = arcSweepAngle,
                useCenter = false,
                topLeft = topLeft,
                size = Size(diameter, diameter),
                style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
            )

            // Arc de progression
            drawArc(
                color = primaryColor,
                startAngle = arcStartAngle,
                sweepAngle = arcSweepAngle * progress,
                useCenter = false,
                topLeft = topLeft,
                size = Size(diameter, diameter),
                style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
            )
        }

        // Texte centré (en dehors du Canvas)
        Text(
            text = "$entries",
            style = MaterialTheme.typography.displayMedium
        )
    }
}