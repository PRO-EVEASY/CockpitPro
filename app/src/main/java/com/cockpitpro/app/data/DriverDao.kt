package com.cockpitpro.app.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface DriverDao {
    @Query("SELECT * FROM drivers ORDER BY createdAt ASC")
    fun observeAll(): Flow<List<Driver>>

    @Query("SELECT * FROM drivers WHERE isActive = 1 LIMIT 1")
    fun observeActive(): Flow<Driver?>

    @Insert
    suspend fun insert(driver: Driver): Long

    @Update
    suspend fun update(driver: Driver)

    @Delete
    suspend fun delete(driver: Driver)

    @Query("UPDATE drivers SET isActive = 0")
    suspend fun clearActive()

    @Query("UPDATE drivers SET isActive = 1 WHERE id = :driverId")
    suspend fun setActive(driverId: Long)

    @Transaction
    suspend fun selectDriver(driverId: Long) {
        clearActive()
        setActive(driverId)
    }
}
