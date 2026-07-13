package com.cockpitpro.app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.CreationExtras
import com.cockpitpro.app.data.CockpitRepository

class ViewModelFactory(private val repository: CockpitRepository) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>, extras: CreationExtras): T {
        return when (modelClass) {
            DriverViewModel::class.java -> DriverViewModel(repository) as T
            CarSettingsViewModel::class.java -> CarSettingsViewModel(repository) as T
            GestureViewModel::class.java -> GestureViewModel(repository) as T
            SeatMemoryViewModel::class.java -> SeatMemoryViewModel(repository) as T
            DestinationsViewModel::class.java -> DestinationsViewModel(repository) as T
            else -> throw IllegalArgumentException("Unknown ViewModel: $modelClass")
        }
    }
}
