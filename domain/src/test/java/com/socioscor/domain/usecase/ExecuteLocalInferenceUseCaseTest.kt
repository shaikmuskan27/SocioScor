package com.socioscor.domain.usecase

import app.cash.turbine.test
import com.socioscor.domain.model.AlternativeFeatures
import com.socioscor.domain.repository.LocalScoringEngine
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test

class ExecuteLocalInferenceUseCaseTest {

    private lateinit var scoringEngine: LocalScoringEngine
    private lateinit var useCase: ExecuteLocalInferenceUseCase

    @BeforeEach
    fun setup() {
        scoringEngine = mockk()
        useCase = ExecuteLocalInferenceUseCase(scoringEngine)
    }

    @Test
    fun `when execute inference, should emit computed score from engine`() = runTest {
        val features = AlternativeFeatures(
            appUsageRegularityScore = 0.5f,
            mobilityConsistencyScore = 0.8f,
            deviceStabilityScore = 0.9f,
            financialSignalScore = 0.6f
        )
        
        coEvery { scoringEngine.computeScore(any()) } returns 750

        useCase(features).test {
            val result = awaitItem()
            assertEquals(750, result)
            awaitComplete()
        }
    }
}
