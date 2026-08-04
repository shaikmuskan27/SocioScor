package com.socioscor.domain.model

enum class CreditTier(val scoreThreshold: Int, val label: String) {
    EXCELLENT(800, "Excellent"),
    GOOD(650, "Good"),
    FAIR(500, "Fair"),
    POOR(0, "Needs Improvement");

    companion object {
        fun fromScore(score: Int): CreditTier {
            return entries.firstOrNull { score >= it.scoreThreshold } ?: POOR
        }
    }
}
