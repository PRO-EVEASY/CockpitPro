package com.cockpitpro.app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cockpitpro.app.data.CockpitRepository
import com.cockpitpro.app.data.SavedDestination
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class DestinationsViewModel(private val repository: CockpitRepository) : ViewModel() {
    private var observeJob: Job? = null
    private val _destinations = MutableStateFlow<List<SavedDestination>>(emptyList())
    val destinations: StateFlow<List<SavedDestination>> = _destinations

    fun observeFor(driverId: Long) {
        observeJob?.cancel()
        observeJob = viewModelScope.launch {
            repository.observeDestinations(driverId).collect { _destinations.value = it }
        }
    }

    fun add(driverId: Long, label: String, address: String) {
        viewModelScope.launch { repository.addDestination(SavedDestination(driverId = driverId, label = label, address = address)) }
    }

    fun delete(destination: SavedDestination) {
        viewModelScope.launch { repository.deleteDestination(destination) }
    }
}
