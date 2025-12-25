package ru.astondevs.mycare.util.dto.request

import ru.astondevs.mycare.dto.insurance.ConstructionInstallationRequestDto
import ru.astondevs.mycare.dto.insurance.ConstructionInstallationInsuranceDto
import ru.astondevs.mycare.dto.insurance.RiskInsuranceRequestDto
import ru.astondevs.mycare.model.enums.ConstructionRegion
import ru.astondevs.mycare.model.enums.ConstructionType
import ru.astondevs.mycare.model.enums.PaymentFrequency
import ru.astondevs.mycare.model.enums.RiskTypeConstruction
import ru.astondevs.mycare.util.ConstantUtil
import java.math.BigDecimal
import java.time.LocalDate

class ConstructionInstallationInsuranceDtoUtil private constructor() {
    companion object {
        fun getDto(): ConstructionInstallationInsuranceDto =
            ConstructionInstallationInsuranceDto(
                RiskInsuranceRequestDto(
                    ConstantUtil.COMPANY_ID.toString(),
                    BigDecimal(12345),
                    LocalDate.now().minusDays(5),
                    LocalDate.now(),
                    BigDecimal(12345),
                    PaymentFrequency.ONCE_IN_MONTH.toString(),
                    BigDecimal(12345)
                ),
                ConstructionInstallationRequestDto(
                    ConstructionType.CONSTRUCTION_SITES.toString(),
                    ConstructionRegion.CITY.toString(),
                    BigDecimal(12345),
                    RiskTypeConstruction.BASIC.toString(),
                    12345
                )
            )
    }
}