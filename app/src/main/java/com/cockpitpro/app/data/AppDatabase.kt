package com.cockpitpro.app.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters

@Database(
    entities = [Driver::class, CarSettings::class, GestureMapping::class, SeatMemoryPreset::class, SavedDestination::class],
    version = 2,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun driverDao(): DriverDao
    abstract fun carSettingsDao(): CarSettingsDao
    abstract fun gestureDao(): GestureDao
    abstract fun seatMemoryDao(): SeatMemoryDao
    abstract fun savedDestinationDao(): SavedDestinationDao

    companion object {
        @Volatile private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase =
            INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "cockpitpro.db"
                ).fallbackToDestructiveMigration().build().also { INSTANCE = it }
            }
    }
}
