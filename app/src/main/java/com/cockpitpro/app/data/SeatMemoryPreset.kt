package com.cockpitpro.app.data

import androidx.room.Entity

/**
 * A saved snapshot of comfort-related settings the driver can recall later
 * (mirrors a physical "seat memory" button). App-level only, same caveat as
 * CarSettings — not wired to real seat motors.
 */
@Entity(tableName = "seat_memory_presets", primaryKeys = ["driverId", "slot"])
data class SeatMemoryPreset(
    val driverId: Long,
    val slot: Int,
    val acTempCelsius: Int,
    val fanSpeed: Int,
    val seatHeatLevel: Int,
    val seatVentilationLevel: Int,
    val steeringWheelHeat: Boolean,
    val savedAt: Long = System.currentTimeMillis()
)
