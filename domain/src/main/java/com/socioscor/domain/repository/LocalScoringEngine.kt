package com.socioscor.domain.repository

interface LocalScoringEngine {
    suspend fun computeScore(features: FloatArray): Int
}
