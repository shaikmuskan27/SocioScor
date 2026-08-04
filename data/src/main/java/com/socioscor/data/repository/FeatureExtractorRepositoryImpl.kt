package com.socioscor.data.repository

import com.socioscor.data.local.FeatureDao
import com.socioscor.data.local.toDomain
import com.socioscor.data.local.toEntity
import com.socioscor.domain.model.AlternativeFeatures
import com.socioscor.domain.repository.FeatureExtractorRepository
import javax.inject.Inject
import kotlin.random.Random

class FeatureExtractorRepositoryImpl @Inject constructor(
    private val dao: FeatureDao
) : FeatureExtractorRepository {

    override suspend fun extractFeatures(): AlternativeFeatures {
        // In a real implementation, this would query UsageStatsManager, BatteryManager,
        // SMS ContentResolver, and LocationManager here safely.
        // For this demo, we generate mock normalized features [0.0 - 1.0].
        val features = AlternativeFeatures(
            appUsageRegularityScore = Random.nextFloat(),
            mobilityConsistencyScore = Random.nextFloat(),
            deviceStabilityScore = Random.nextFloat(),
            financialSignalScore = Random.nextFloat()
        )
        
        // Persist locally encrypted
        dao.insertFeature(features.toEntity())
        return features
    }

    override suspend fun getHistoricalFeatures(): List<AlternativeFeatures> {
        return dao.getAllFeatures().map { it.toDomain() }
    }

    override suspend fun purgeAllData() {
        dao.purgeAllData()
    }
}
