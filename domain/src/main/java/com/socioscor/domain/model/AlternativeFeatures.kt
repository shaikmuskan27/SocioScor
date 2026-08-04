package com.socioscor.domain.model

data class AlternativeFeatures(
    val appUsageRegularityScore: Float,
    val mobilityConsistencyScore: Float,
    val deviceStabilityScore: Float,
    val financialSignalScore: Float,
    val timestamp: Long = System.currentTimeMillis()
) {
    fun toFloatArray(): FloatArray {
        return floatArrayOf(
            appUsageRegularityScore,
            mobilityConsistencyScore,
            deviceStabilityScore,
            financialSignalScore
        )
    }
}
