package com.cockpitpro.app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cockpitpro.app.data.CarSettings
import com.cockpitpro.app.data.CockpitRepository
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class CarSettingsViewModel(private val repository: CockpitRepository) : ViewModel() {
    private var observeJob: Job? = null
    private val _settings = MutableStateFlow<CarSettings?>(null)
    val settings: StateFlow<CarSettings?> = _settings

    fun observeFor(driverId: Long) {
        observeJob?.cancel()
        observeJob = viewModelScope.launch {
            repository.observeCarSettings(driverId).collect { _settings.value = it }
        }
    }

    fun save(settings: CarSettings) {
        _settings.value = settings
        viewModelScope.launch { repository.saveCarSettings(settings) }
    }
}
