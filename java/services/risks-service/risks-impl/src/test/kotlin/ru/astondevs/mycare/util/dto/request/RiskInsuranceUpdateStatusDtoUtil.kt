package ru.astondevs.mycare.util.dto.request

import ru.astondevs.mycare.dto.insurance.RiskInsuranceUpdateStatusDto
import ru.astondevs.mycare.model.enums.InsuranceStatus

class RiskInsuranceUpdateStatusDtoUtil {

    companion object {
        fun getRiskInsuranceUpdateStatusDto(): RiskInsuranceUpdateStatusDto =
            RiskInsuranceUpdateStatusDto(

                InsuranceStatus.REJECTED,
                rejectionReport = "Стоимость груза слишком мала"
            )
    }
}