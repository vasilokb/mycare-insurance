package ru.astondevs.mycare.util.dto.request

import ru.astondevs.mycare.dto.riskagreement.InsuranceClaimReviewRequestDto
import java.math.BigDecimal
import java.time.LocalDate

class InsuranceClaimReviewRequestDtoUtil private constructor() {
    companion object {
        fun getInsuranceClaimReviewRequestDtoUtil() : InsuranceClaimReviewRequestDto {
            return InsuranceClaimReviewRequestDto(
                BigDecimal("420.42"),
                "it broke",
                LocalDate.of(2021, 1, 1),
                LocalDate.of(2021, 1, 31),
                "APPROVED",
                null,
                ClaimDocumentDtoUtil.getClaimDocumentDtoList()
            )
        }
    }
}