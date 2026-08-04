package com.socioscor.domain.usecase

import com.socioscor.domain.model.AlternativeFeatures
import com.socioscor.domain.repository.FeatureExtractorRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class ExtractAlternativeFeaturesUseCase @Inject constructor(
    private val repository: FeatureExtractorRepository
) {
    operator fun invoke(): Flow<AlternativeFeatures> = flow {
        emit(repository.extractFeatures())
    }
}
