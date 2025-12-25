package ru.astondevs.mycare.service.chain.claim.dto

import ru.astondevs.mycare.dto.insurance.ConstructionInstallationInsuranceDto
import ru.astondevs.mycare.model.entity.ConstructionInstallation
import ru.astondevs.mycare.model.entity.RiskInsurance


/**
 * DTO для передачи данных по цепочке процессов создания заявления
 * на страхования строительно-монтажных работ
 *
 * @author Artyom Karpuk
 */
class RiskConstructionCreationChainDto (
    var requestDto: ConstructionInstallationInsuranceDto? = null,
    var insurance: RiskInsurance? = null,
    var constructionInstallation: ConstructionInstallation? = null,
)