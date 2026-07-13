package com.cockpitpro.app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cockpitpro.app.data.CockpitRepository
import com.cockpitpro.app.data.SeatMemoryPreset
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class SeatMemoryViewModel(private val repository: CockpitRepository) : ViewModel() {
    private var observeJob: Job? = null
    private val _presets = MutableStateFlow<List<SeatMemoryPreset>>(emptyList())
    val presets: StateFlow<List<SeatMemoryPreset>> = _presets

    fun observeFor(driverId: Long) {
        observeJob?.cancel()
        observeJob = viewModelScope.launch {
            repository.observeSeatMemory(driverId).collect { _presets.value = it }
        }
    }

    fun save(preset: SeatMemoryPreset) {
        viewModelScope.launch { repository.saveSeatMemoryPreset(preset) }
    }
}
