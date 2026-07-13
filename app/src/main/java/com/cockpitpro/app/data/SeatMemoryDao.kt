package com.cockpitpro.app.data

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

@Dao
interface SeatMemoryDao {
    @Query("SELECT * FROM seat_memory_presets WHERE driverId = :driverId ORDER BY slot ASC")
    fun observeFor(driverId: Long): Flow<List<SeatMemoryPreset>>

    @Upsert
    suspend fun upsert(preset: SeatMemoryPreset)
}
