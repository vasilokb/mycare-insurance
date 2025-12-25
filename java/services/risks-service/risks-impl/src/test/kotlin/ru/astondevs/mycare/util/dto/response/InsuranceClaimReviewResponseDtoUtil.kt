package ru.astondevs.mycare.util.dto.response

import ru.astondevs.mycare.dto.riskagreement.InsuranceClaimReviewResponseDto
import ru.astondevs.mycare.util.ConstantUtil
import ru.astondevs.mycare.util.constants.MessageConst
import java.time.LocalDate

class InsuranceClaimReviewResponseDtoUtil private constructor() {
    companion object {
        fun getInsuranceClaimReviewResponseDto(): InsuranceClaimReviewResponseDto {
            return InsuranceClaimReviewResponseDto(
                ConstantUtil.CLAIM_ID,
                LocalDate.now(),
                MessageConst.CLAIM_APPROVED
            )
        }
    }
}