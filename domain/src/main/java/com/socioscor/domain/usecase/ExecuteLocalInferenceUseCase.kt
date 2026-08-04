package com.socioscor.domain.usecase

import com.socioscor.domain.model.AlternativeFeatures
import com.socioscor.domain.repository.LocalScoringEngine
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class ExecuteLocalInferenceUseCase @Inject constructor(
    private val scoringEngine: LocalScoringEngine
) {
    operator fun invoke(features: AlternativeFeatures): Flow<Int> = flow {
        val score = scoringEngine.computeScore(features.toFloatArray())
        emit(score)
    }
}
