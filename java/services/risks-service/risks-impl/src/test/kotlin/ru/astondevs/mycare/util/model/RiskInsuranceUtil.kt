package ru.astondevs.mycare.util.model

import ru.astondevs.mycare.model.entity.RiskInsurance
import ru.astondevs.mycare.model.enums.InsuranceStatus
import ru.astondevs.mycare.model.enums.PaymentFrequency
import ru.astondevs.mycare.model.enums.ProgramType
import ru.astondevs.mycare.util.ConstantUtil
import java.math.BigDecimal
import java.time.LocalDate
import java.time.LocalDateTime


class RiskInsuranceUtil {
    companion object {
        fun getInsurance(): RiskInsurance = RiskInsurance(
            ConstantUtil.INSURANCE_ID,
            ConstantUtil.COMPANY_ID,
            BigDecimal(32423423),
            LocalDateTime.parse("2021-01-01T00:00:00"),
            false,
            LocalDate.now().plusDays(4),
            LocalDate.now().plusMonths(1),
            InsuranceStatus.PENDING,
            null,
            "",
            BigDecimal(1231231),
            PaymentFrequency.ONCE_IN_MONTH,
            BigDecimal(1231231),
            ProgramType.CARGO
            )

        fun getInsuranceWithoutId(): RiskInsurance {
            val riskInsurance = getInsurance()
            riskInsurance.riskInsuranceId = null
            return riskInsurance
        }

    }
}