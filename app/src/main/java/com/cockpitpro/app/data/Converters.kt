package com.cockpitpro.app.data

import androidx.room.TypeConverter

class Converters {
    @TypeConverter
    fun fromDirection(value: GestureDirection): String = value.name

    @TypeConverter
    fun toDirection(value: String): GestureDirection = GestureDirection.valueOf(value)

    @TypeConverter
    fun fromAction(value: GestureAction): String = value.name

    @TypeConverter
    fun toAction(value: String): GestureAction = GestureAction.valueOf(value)
}
