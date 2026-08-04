package com.socioscor.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.socioscor.domain.model.AlternativeFeatures

@Entity(tableName = "alternative_features")
data class FeatureEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val appUsageRegularityScore: Float,
    val mobilityConsistencyScore: Float,
    val deviceStabilityScore: Float,
    val financialSignalScore: Float,
    val timestamp: Long
)

fun FeatureEntity.toDomain() = AlternativeFeatures(
    appUsageRegularityScore = appUsageRegularityScore,
    mobilityConsistencyScore = mobilityConsistencyScore,
    deviceStabilityScore = deviceStabilityScore,
    financialSignalScore = financialSignalScore,
    timestamp = timestamp
)

fun AlternativeFeatures.toEntity() = FeatureEntity(
    appUsageRegularityScore = appUsageRegularityScore,
    mobilityConsistencyScore = mobilityConsistencyScore,
    deviceStabilityScore = deviceStabilityScore,
    financialSignalScore = financialSignalScore,
    timestamp = timestamp
)
