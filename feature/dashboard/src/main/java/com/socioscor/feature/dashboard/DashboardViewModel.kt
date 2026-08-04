package com.socioscor.feature.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.socioscor.domain.model.AlternativeFeatures
import com.socioscor.domain.model.CreditTier
import com.socioscor.domain.usecase.ExecuteLocalInferenceUseCase
import com.socioscor.domain.usecase.ExtractAlternativeFeaturesUseCase
import com.socioscor.domain.usecase.GetCreditTierUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.update
import javax.inject.Inject

data class DashboardState(
    val isLoading: Boolean = false,
    val score: Int = 0,
    val tier: CreditTier? = null,
    val latestFeatures: AlternativeFeatures? = null,
    val error: String? = null
)

@HiltViewModel
class DashboardViewModel @Inject constructor(
    private val extractAlternativeFeaturesUseCase: ExtractAlternativeFeaturesUseCase,
    private val executeLocalInferenceUseCase: ExecuteLocalInferenceUseCase,
    private val getCreditTierUseCase: GetCreditTierUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(DashboardState())
    val uiState: StateFlow<DashboardState> = _uiState.asStateFlow()

    fun calculateScore() {
        _uiState.update { it.copy(isLoading = true, error = null) }
        
        extractAlternativeFeaturesUseCase()
            .onEach { features ->
                _uiState.update { it.copy(latestFeatures = features) }
                
                executeLocalInferenceUseCase(features)
                    .onEach { computedScore ->
                        val tier = getCreditTierUseCase(computedScore)
                        _uiState.update { 
                            it.copy(
                                isLoading = false,
                                score = computedScore,
                                tier = tier
                            )
                        }
                    }
                    .catch { e ->
                        _uiState.update { it.copy(isLoading = false, error = e.message) }
                    }
                    .launchIn(viewModelScope)
            }
            .catch { e ->
                _uiState.update { it.copy(isLoading = false, error = e.message) }
            }
            .launchIn(viewModelScope)
    }
}
