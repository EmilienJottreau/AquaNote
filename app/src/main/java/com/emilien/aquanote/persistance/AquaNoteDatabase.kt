package com.emilien.aquanote.persistance

import com.emilien.aquanote.entities.PoolSession
import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [PoolSession::class], version = 1)
abstract class AquaNoteDatabase : RoomDatabase() {
    abstract fun sessionDao(): SessionDao

    companion object {
        @Volatile private var INSTANCE: AquaNoteDatabase? = null

        fun getInstance(context: Context): AquaNoteDatabase =
            INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    AquaNoteDatabase::class.java,
                    "aquanote_database"
                ).build().also { INSTANCE = it }
            }
    }
}