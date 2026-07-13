package com.cockpitpro.app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cockpitpro.app.data.CockpitRepository
import com.cockpitpro.app.data.Driver
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class DriverViewModel(private val repository: CockpitRepository) : ViewModel() {
    val drivers = repository.drivers.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
    val activeDriver = repository.activeDriver.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    fun addDriver(name: String, colorHex: String, avatarEmoji: String) {
        viewModelScope.launch { repository.addDriver(name, colorHex, avatarEmoji) }
    }

    fun updateDriver(driver: Driver) {
        viewModelScope.launch { repository.updateDriver(driver) }
    }

    fun deleteDriver(driver: Driver) {
        viewModelScope.launch { repository.deleteDriver(driver) }
    }

    fun selectDriver(driverId: Long) {
        viewModelScope.launch { repository.selectDriver(driverId) }
    }
}
