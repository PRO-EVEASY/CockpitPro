package com.cockpitpro.app

import android.app.Application
import com.cockpitpro.app.data.AppDatabase
import com.cockpitpro.app.data.CockpitRepository

class CockpitProApplication : Application() {
    lateinit var repository: CockpitRepository
        private set

    override fun onCreate() {
        super.onCreate()
        repository = CockpitRepository(AppDatabase.getInstance(this))
    }
}
