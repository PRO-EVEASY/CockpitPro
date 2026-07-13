package com.cockpitpro.app.data

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

@Dao
interface CarSettingsDao {
    @Query("SELECT * FROM car_settings WHERE driverId = :driverId")
    fun observe(driverId: Long): Flow<CarSettings?>

    @Upsert
    suspend fun upsert(settings: CarSettings)
}
