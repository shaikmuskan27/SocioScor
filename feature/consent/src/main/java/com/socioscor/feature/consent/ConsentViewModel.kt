package com.socioscor.feature.consent

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

data class ConsentState(
    val appUsageEnabled: Boolean = false,
    val locationEnabled: Boolean = false,
    val batteryEnabled: Boolean = false,
    val smsEnabled: Boolean = false
)

@HiltViewModel
class ConsentViewModel @Inject constructor() : ViewModel() {

    private val _uiState = MutableStateFlow(ConsentState())
    val uiState: StateFlow<ConsentState> = _uiState.asStateFlow()

    fun toggleAppUsage(enabled: Boolean) {
        _uiState.update { it.copy(appUsageEnabled = enabled) }
    }

    fun toggleLocation(enabled: Boolean) {
        _uiState.update { it.copy(locationEnabled = enabled) }
    }

    fun toggleBattery(enabled: Boolean) {
        _uiState.update { it.copy(batteryEnabled = enabled) }
    }

    fun toggleSms(enabled: Boolean) {
        _uiState.update { it.copy(smsEnabled = enabled) }
    }
}
