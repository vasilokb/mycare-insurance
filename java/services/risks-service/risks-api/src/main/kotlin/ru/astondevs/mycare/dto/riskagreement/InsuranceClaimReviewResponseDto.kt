package ru.astondevs.mycare.dto.riskagreement

import java.time.LocalDate
import java.util.UUID

data class InsuranceClaimReviewResponseDto(
    val claimId: UUID,
    val reviewDate: LocalDate,
    val message: String,
)
