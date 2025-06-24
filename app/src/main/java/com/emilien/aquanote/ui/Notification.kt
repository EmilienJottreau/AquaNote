package com.emilien.aquanote.ui

import android.app.*
import android.content.Context
import android.content.Intent
import android.os.Build
import androidx.core.app.NotificationCompat
import com.emilien.aquanote.R

const val NOTIFICATION_ID = 1001
const val CHANNEL_ID = "session_channel"

fun showChronoNotification(context: Context, startTime: Long) {
    val notificationManager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

    // Créer le channel pour Android 8+
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
        val channel = NotificationChannel(
            CHANNEL_ID,
            "Session en cours",
            NotificationManager.IMPORTANCE_LOW
        )
        notificationManager.createNotificationChannel(channel)
    }

    val intent = Intent(context, Class.forName("com.emilien.aquanote.MainActivity")) // remplace par ta target
    val pendingIntent = PendingIntent.getActivity(
        context, 0, intent,
        PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT
    )

    val notification = NotificationCompat.Builder(context, CHANNEL_ID)
        .setContentTitle("Séance en cours")
        .setContentText("Appuyez pour ouvrir l'application")
        .setSmallIcon(R.drawable.ic_notification) // utilise ton icône
        .setContentIntent(pendingIntent)
        .setWhen(startTime)
        .setUsesChronometer(true)
        .setOngoing(true)
        .build()

    notificationManager.notify(NOTIFICATION_ID, notification)
}

fun cancelSessionNotification(context: Context) {
    val notificationManager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
    notificationManager.cancel(NOTIFICATION_ID)
}