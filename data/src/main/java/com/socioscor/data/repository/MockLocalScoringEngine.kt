package com.socioscor.data.repository

import com.socioscor.domain.repository.LocalScoringEngine
import kotlinx.coroutines.delay
import javax.inject.Inject
import kotlin.random.Random

class MockLocalScoringEngine @Inject constructor() : LocalScoringEngine {
    override suspend fun computeScore(features: FloatArray): Int {
        // Simulate TFLite inference delay
        delay(1200)
        
        // A real implementation would:
        // 1. Load the model via tflite-support
        // 2. Feed the features to the interpreter
        // 3. Extract the output score
        
        // Mock computation: Weighted sum mapped to [0, 1000]
        if (features.size != 4) return 0
        
        val score = (
            features[0] * 200 +
            features[1] * 300 +
            features[2] * 100 +
            features[3] * 400
        ).toInt()
        
        return score.coerceIn(0, 1000)
    }
}
