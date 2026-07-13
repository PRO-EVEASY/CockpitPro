package com.cockpitpro.app.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface GestureDao {
    @Query("SELECT * FROM gesture_mappings ORDER BY fingerCount ASC, direction ASC")
    fun observeAll(): Flow<List<GestureMapping>>

    @Query("SELECT * FROM gesture_mappings")
    suspend fun getAllOnce(): List<GestureMapping>

    @Insert
    suspend fun insert(mapping: GestureMapping): Long

    @Delete
    suspend fun delete(mapping: GestureMapping)
}
