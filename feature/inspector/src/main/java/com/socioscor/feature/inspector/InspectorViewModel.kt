package com.socioscor.feature.inspector

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.socioscor.domain.model.AlternativeFeatures
import com.socioscor.domain.repository.FeatureExtractorRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class InspectorState(
    val isLoading: Boolean = false,
    val features: List<AlternativeFeatures> = emptyList()
)

@HiltViewModel
class InspectorViewModel @Inject constructor(
    private val repository: FeatureExtractorRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(InspectorState())
    val uiState: StateFlow<InspectorState> = _uiState.asStateFlow()

    init {
        loadData()
    }

    private fun loadData() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            val data = repository.getHistoricalFeatures()
            _uiState.update { it.copy(isLoading = false, features = data) }
        }
    }

    fun purgeData() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            repository.purgeAllData()
            loadData()
        }
    }
}
