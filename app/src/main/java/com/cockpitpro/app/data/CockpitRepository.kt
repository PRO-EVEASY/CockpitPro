package com.cockpitpro.app.data

import kotlinx.coroutines.flow.Flow

class CockpitRepository(private val db: AppDatabase) {
    val drivers: Flow<List<Driver>> = db.driverDao().observeAll()
    val activeDriver: Flow<Driver?> = db.driverDao().observeActive()
    val gestures: Flow<List<GestureMapping>> = db.gestureDao().observeAll()

    suspend fun addDriver(name: String, colorHex: String, avatarEmoji: String): Long {
        val id = db.driverDao().insert(Driver(name = name, colorHex = colorHex, avatarEmoji = avatarEmoji))
        db.carSettingsDao().upsert(CarSettings(driverId = id))
        return id
    }

    suspend fun updateDriver(driver: Driver) = db.driverDao().update(driver)

    suspend fun deleteDriver(driver: Driver) = db.driverDao().delete(driver)

    suspend fun selectDriver(driverId: Long) = db.driverDao().selectDriver(driverId)

    fun observeCarSettings(driverId: Long): Flow<CarSettings?> = db.carSettingsDao().observe(driverId)

    suspend fun saveCarSettings(settings: CarSettings) = db.carSettingsDao().upsert(settings)

    suspend fun addGesture(mapping: GestureMapping) = db.gestureDao().insert(mapping)

    suspend fun deleteGesture(mapping: GestureMapping) = db.gestureDao().delete(mapping)

    suspend fun getAllGesturesOnce(): List<GestureMapping> = db.gestureDao().getAllOnce()

    fun observeSeatMemory(driverId: Long): Flow<List<SeatMemoryPreset>> = db.seatMemoryDao().observeFor(driverId)

    suspend fun saveSeatMemoryPreset(preset: SeatMemoryPreset) = db.seatMemoryDao().upsert(preset)

    fun observeDestinations(driverId: Long): Flow<List<SavedDestination>> = db.savedDestinationDao().observeFor(driverId)

    suspend fun addDestination(destination: SavedDestination) = db.savedDestinationDao().insert(destination)

    suspend fun deleteDestination(destination: SavedDestination) = db.savedDestinationDao().delete(destination)
}
