package com.cockpitpro.app.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface SavedDestinationDao {
    @Query("SELECT * FROM saved_destinations WHERE driverId = :driverId ORDER BY label ASC")
    fun observeFor(driverId: Long): Flow<List<SavedDestination>>

    @Insert
    suspend fun insert(destination: SavedDestination): Long

    @Delete
    suspend fun delete(destination: SavedDestination)
}
