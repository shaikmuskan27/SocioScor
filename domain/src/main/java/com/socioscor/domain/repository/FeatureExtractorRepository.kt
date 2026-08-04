package com.socioscor.domain.repository

import com.socioscor.domain.model.AlternativeFeatures

interface FeatureExtractorRepository {
    suspend fun extractFeatures(): AlternativeFeatures
    suspend fun getHistoricalFeatures(): List<AlternativeFeatures>
    suspend fun purgeAllData()
}
