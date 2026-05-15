package com.santheconnect.app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.santheconnect.app.data.model.Location
import com.santheconnect.app.data.repository.LocationRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class LocationViewModel : ViewModel() {

    private val repository = LocationRepository()

    private val _locationsState = MutableStateFlow<UiState<List<Location>>>(UiState.Loading)
    val locationsState: StateFlow<UiState<List<Location>>> = _locationsState.asStateFlow()

    private val _selectedCategory = MutableStateFlow("All")
    val selectedCategory: StateFlow<String> = _selectedCategory.asStateFlow()

    val categories = listOf("All", "Santhe", "Food", "Craft", "Stay", "Culture")

    init {
        loadLocations()
    }

    fun loadLocations() {
        viewModelScope.launch {
            _locationsState.value = UiState.Loading
            val result = repository.getAllLocations()
            _locationsState.value = result.fold(
                onSuccess = { UiState.Success(it) },
                onFailure = { UiState.Error(it.message ?: "Unknown error") }
            )
        }
    }

    fun filterByCategory(category: String) {
        _selectedCategory.value = category
        viewModelScope.launch {
            _locationsState.value = UiState.Loading
            val result = if (category == "All") {
                repository.getAllLocations()
            } else {
                repository.getLocationsByCategory(category)
            }
            _locationsState.value = result.fold(
                onSuccess = { UiState.Success(it) },
                onFailure = { UiState.Error(it.message ?: "Unknown error") }
            )
        }
    }
}