package com.cockpitpro.app.data

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Per-driver preference snapshot. These are app-level saved preferences only —
 * there is no vendor CAN-bus/SDK integration, so values are not pushed to the vehicle.
 */
@Entity(tableName = "car_settings")
data class CarSettings(
    @PrimaryKey val driverId: Long,
    val acTempCelsius: Int = 22,
    val fanSpeed: Int = 3,
    val rearAcLocked: Boolean = false,
    val seatHeatLevel: Int = 0,
    val seatVentilationLevel: Int = 0,
    val steeringWheelHeat: Boolean = false,
    val sunroofOpen: Boolean = false,
    val phevMode: String = "SMART",
    val laneDepartureWarning: Boolean = true,
    val updatedAt: Long = System.currentTimeMillis()
)

enum class PhevMode { SMART, INITIAL, FORCED }
