package ru.astondevs.mycare.util.model

import ru.astondevs.mycare.model.entity.RiskInsuranceClaim
import ru.astondevs.mycare.model.enums.ClaimStatusType
import ru.astondevs.mycare.util.ConstantUtil
import java.math.BigDecimal
import java.time.LocalDate
import java.time.LocalDateTime

class RiskInsuranceClaimUtil {
    companion object{
        fun getInsuranceClaim(): RiskInsuranceClaim = RiskInsuranceClaim(
            ConstantUtil.CLAIM_ID,
            RiskAgreementUtil.getAgreement(),
            BigDecimal(324242),
            "",
            LocalDate.now().minusDays(5),
            LocalDateTime.now(),
            ClaimStatusType.PENDING,
            ""
        )

        fun getInsuranceClaimWithoutId(): RiskInsuranceClaim{
            val riskInsurance: RiskInsuranceClaim = getInsuranceClaim()
            riskInsurance.claimId = null
            return riskInsurance
        }
    }
}