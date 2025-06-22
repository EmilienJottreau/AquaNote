package com.emilien.aquanote.entities


import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "sessions")
data class PoolSession(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val date: Long,          // timestamp (epoch millis)
    val durationMillis: Long, // durée de la séance en ms
    val distanceKm: Double   // distance nagée
)