package com.cockpitpro.app.data

import androidx.room.Entity
import androidx.room.PrimaryKey

enum class GestureDirection { UP, DOWN, LEFT, RIGHT }

enum class GestureAction {
    BACK, HOME, RECENTS, OPEN_APP, NOTHING
}

@Entity(tableName = "gesture_mappings")
data class GestureMapping(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val fingerCount: Int,
    val direction: GestureDirection,
    val action: GestureAction,
    val targetPackage: String? = null
)
