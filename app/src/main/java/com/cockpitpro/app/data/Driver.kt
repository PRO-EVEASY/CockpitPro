package com.cockpitpro.app.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "drivers")
data class Driver(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val colorHex: String,
    val avatarEmoji: String,
    val isActive: Boolean = false,
    val autoSaveSettings: Boolean = true,
    val createdAt: Long = System.currentTimeMillis()
)
