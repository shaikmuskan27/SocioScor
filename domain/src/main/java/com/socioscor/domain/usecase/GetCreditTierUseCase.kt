package com.socioscor.domain.usecase

import com.socioscor.domain.model.CreditTier
import javax.inject.Inject

class GetCreditTierUseCase @Inject constructor() {
    operator fun invoke(score: Int): CreditTier {
        return CreditTier.fromScore(score)
    }
}
