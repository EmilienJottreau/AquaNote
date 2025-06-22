package com.emilien.aquanote.persistance


import androidx.lifecycle.LiveData
import androidx.room.*
import com.emilien.aquanote.entities.PoolSession

@Dao
interface SessionDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun insert(poolSession: PoolSession): Long

    @Query("SELECT * FROM sessions ORDER BY date DESC")
    fun getAllPoolSessions(): LiveData<List<PoolSession>>

    @Delete
    fun delete(poolSession: PoolSession)
}