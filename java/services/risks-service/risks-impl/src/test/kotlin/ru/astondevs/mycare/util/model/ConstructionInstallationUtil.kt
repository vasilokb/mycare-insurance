package ru.astondevs.mycare.util.model

import ru.astondevs.mycare.model.entity.ConstructionInstallation
import ru.astondevs.mycare.model.enums.ConstructionRegion
import ru.astondevs.mycare.model.enums.ConstructionType
import ru.astondevs.mycare.model.enums.RiskTypeConstruction
import ru.astondevs.mycare.util.ConstantUtil
import java.math.BigDecimal

class ConstructionInstallationUtil {
    companion object {

        fun getConstructionInstallation(): ConstructionInstallation = ConstructionInstallation(
            ConstantUtil.CONSTRUCTION_ID,
            RiskInsuranceUtil.getInsurance(),
            ConstructionType.CONSTRUCTION_SITES,
            BigDecimal(1234214),
            BigDecimal(1234214),
            ConstructionRegion.CITY,
            RiskTypeConstruction.BASIC
        )

        fun getConstructionInstallationWithoutId(): ConstructionInstallation {
            val ConstructionInstallation = getConstructionInstallation()
            ConstructionInstallation.constructionId = null
            return ConstructionInstallation
        }
    }
}