package com.santheconnect.app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.santheconnect.app.data.model.Location
import com.santheconnect.app.data.repository.LocationRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class AddLocationViewModel : ViewModel() {

    private val repository = LocationRepository()

    private val _submitState = MutableStateFlow<UiState<Unit>?>(null)
    val submitState: StateFlow<UiState<Unit>?> = _submitState.asStateFlow()

    // Form fields as state
    val name = MutableStateFlow("")
    val category = MutableStateFlow("Santhe")
    val description = MutableStateFlow("")
    val village = MutableStateFlow("")
    val marketDay = MutableStateFlow("")
    val specialty = MutableStateFlow("")
    val latitude = MutableStateFlow(0.0)
    val longitude = MutableStateFlow(0.0)

    val categories = listOf("Santhe", "Food", "Craft", "Stay", "Culture")
    val marketDays = listOf("Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday", "N/A")

    fun submitLocation() {
        viewModelScope.launch {
            _submitState.value = UiState.Loading
            val location = Location(
                name = name.value.trim(),
                category = category.value,
                description = description.value.trim(),
                village = village.value.trim(),
                marketDay = marketDay.value,
                specialty = specialty.value.trim(),
                latitude = latitude.value,
                longitude = longitude.value,
                imageUrl = ""
            )
            val result = repository.addLocation(location)
            _submitState.value = result.fold(
                onSuccess = { UiState.Success(Unit) },
                onFailure = { UiState.Error(it.message ?: "Failed to submit") }
            )
        }
    }

    fun resetState() {
        _submitState.value = null
    }
}