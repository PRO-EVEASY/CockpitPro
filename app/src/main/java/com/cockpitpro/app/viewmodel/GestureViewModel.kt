package com.cockpitpro.app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cockpitpro.app.data.CockpitRepository
import com.cockpitpro.app.data.GestureMapping
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class GestureViewModel(private val repository: CockpitRepository) : ViewModel() {
    val gestures = repository.gestures.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun addGesture(mapping: GestureMapping) {
        viewModelScope.launch { repository.addGesture(mapping) }
    }

    fun deleteGesture(mapping: GestureMapping) {
        viewModelScope.launch { repository.deleteGesture(mapping) }
    }
}
