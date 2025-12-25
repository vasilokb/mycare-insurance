package ru.astondevs.mycare.dto.riskagreement

import io.swagger.v3.oas.annotations.media.Schema
import ru.astondevs.mycare.dto.shared.ConstructionInstallationDto
import ru.astondevs.mycare.dto.shared.RiskAgreementDto
import ru.astondevs.mycare.dto.shared.RiskInsuranceDto


/**
 * Dto для получения информации о полисе страхования строительно-монтажных работ.
 *
 * @author Egor Zolin
 */
data class RiskAgreementConstructionResponseDto(
    @Schema(description = "Полис страхования строительно-монтажных работ")
    val riskAgreement: RiskAgreementDto,

    @Schema(description = "Заявка на полис страхования строительно-монтажных работ")
    val riskInsurance: RiskInsuranceDto,

    @Schema(description = "Информация о строительно-монтажных работах")
    val constructionInstallation: ConstructionInstallationDto
){}