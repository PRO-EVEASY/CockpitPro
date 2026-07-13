package com.cockpitpro.app.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "saved_destinations")
data class SavedDestination(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val driverId: Long,
    val label: String,
    val address: String
)
