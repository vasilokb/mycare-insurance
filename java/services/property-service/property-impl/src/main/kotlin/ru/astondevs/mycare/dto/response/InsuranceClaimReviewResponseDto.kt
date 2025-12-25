package ru.astondevs.mycare.dto.response

import java.time.LocalDate
import java.util.*

data class InsuranceClaimReviewResponseDto (
    var claimId: UUID?,
    var reviewDate: LocalDate?,
)