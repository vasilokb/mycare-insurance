package ru.astondevs.mycare.util.dto.chain

import ru.astondevs.mycare.service.chain.claim.dto.RiskCargoCreationChainDto
import ru.astondevs.mycare.util.dto.request.CargoInsuranceCreateDtoUtil
import ru.astondevs.mycare.util.model.RiskInsuranceUtil

class RiskCargoCreationChainDtoUtil private constructor(){
    companion object {

        fun getDto(): RiskCargoCreationChainDto =
            RiskCargoCreationChainDto().apply {
                requestDto = CargoInsuranceCreateDtoUtil.getCargoInsuranceCreateDto()
            }

        fun getSecondDto(): RiskCargoCreationChainDto =
            RiskCargoCreationChainDto().apply {
                requestDto = getDto().requestDto
                insurance = RiskInsuranceUtil.getInsurance()
            }
    }
}