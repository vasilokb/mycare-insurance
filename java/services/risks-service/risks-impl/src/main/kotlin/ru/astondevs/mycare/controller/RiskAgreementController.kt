package ru.astondevs.mycare.controller

import io.swagger.v3.oas.annotations.Operation
import jakarta.validation.Valid
import java.util.UUID
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestController
import ru.astondevs.mycare.RiskAgreementControllerApi
import ru.astondevs.mycare.dto.insurance.RisksInsuranceIdDto
import ru.astondevs.mycare.dto.riskagreement.InsuranceClaimReviewRequestDto
import ru.astondevs.mycare.dto.riskagreement.InsuranceClaimReviewResponseDto
import ru.astondevs.mycare.dto.riskagreement.RiskAgreementCargoRenewDto
import ru.astondevs.mycare.dto.riskagreement.RiskAgreementCompanyResponseDto
import ru.astondevs.mycare.dto.riskagreement.RiskAgreementConstructionInstallationRenewDto
import ru.astondevs.mycare.dto.riskagreement.RiskAgreementConstructionResponseDto
import ru.astondevs.mycare.dto.riskagreement.RiskAgreementResponseDto
import ru.astondevs.mycare.service.RiskAgreementService

/**
 * Контроллер для управления договором страхования строительно-монтажных работ
 *
 * @author Aleksandr Bratchin
 */
@RestController
class RiskAgreementController(
    private val service: RiskAgreementService,
) : RiskAgreementControllerApi {

    @PostMapping("/construction-installation/{riskInsuranceId}")
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(
        summary = "RkSr 6.3 - Создание договора страхования строительно-монтажных работ.",
        description = "API предназначено для создания договора страхования строительно-монтажных работ на основании" +
                " оформленной заявки представителем компании на страхование строительно-монтажных работ."
    )
    override fun createRiskAgreement(@Valid @PathVariable riskInsuranceId: UUID)
            : RiskAgreementResponseDto = service.createRiskAgreement(riskInsuranceId)

    @Operation(
        description = "RkSr 6.14 - Просмотр списка полисов по ID компании"
    )
    @GetMapping("{companyId}")
    fun getRiskAgreementByCompanyId(@PathVariable companyId: UUID): List<RiskAgreementCompanyResponseDto> {
        return service.getRiskAgreementsByCompanyId(companyId)
    }

    @PostMapping("/cargo/{riskAgreementId}/renew")
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(
        summary = "RkSr 6.9 - Продление договора страхования грузов",
        description = "API предназначено для отправки заявок на продление договора страхования грузов. "
    )
    override fun renewCargoAgreement(
        @Valid @PathVariable riskAgreementId: UUID,
        @Valid @RequestBody riskAgreementCargoRenewDto: RiskAgreementCargoRenewDto
    ):RisksInsuranceIdDto {
        return service.renewCargoAgreement(riskAgreementId, riskAgreementCargoRenewDto)
    }

    @PutMapping("/construction-installation/agreements/{riskAgreementId}/claims/{claimId}")
    @ResponseStatus(HttpStatus.OK)
    @Operation(
        summary = "RkSr 6.11 - Рассмотрение страхового случая сотрудником компании (СМР)",
        description = "Рассмотрение сотрудником СК заявки на выплату страхового возмещения в отношении СМР"
    )
    override fun reviewInsuranceClaim(
        @Valid @PathVariable riskAgreementId: UUID,
        @Valid @PathVariable claimId: UUID,
        @Valid @RequestBody insuranceClaimReviewRequestDto: InsuranceClaimReviewRequestDto
    ): InsuranceClaimReviewResponseDto {
        return service.reviewInsuranceClaim(riskAgreementId, claimId, insuranceClaimReviewRequestDto)
    }

    @PostMapping("/construction-installation/{riskAgreementId}/renew")
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(
        summary = "RkSr 6.10 - Продление договора страхования строительно-монтажных работ",
        description = "API предназначено для отправки заявок на продление договора страхования" +
                " строительно-монтажных работ."
    )
    override fun renewConstructionInstallationAgreement(
        @Valid @PathVariable riskAgreementId: UUID,
        @Valid @RequestBody riskAgreementConstructionInstallationRenewDto:
        RiskAgreementConstructionInstallationRenewDto
    ): RisksInsuranceIdDto {
        return service.renewConstructionInstallationAgreement(
            riskAgreementId,
            riskAgreementConstructionInstallationRenewDto
        )
    }

    @PostMapping("/cargo/{riskInsuranceId}")
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(
        summary = "RkSr 6.4.2 - Создание договора страхования грузов.",
        description = "API для создания договора страхования грузов."
    )
    override fun createCargoRiskAgreement(
        @Valid @PathVariable riskInsuranceId: UUID)
            : RiskAgreementResponseDto =
        service.createCargoRiskAgreement(riskInsuranceId)

    @GetMapping("/construction-installation/")
    @ResponseStatus(HttpStatus.OK)
    @Operation(
        summary = "RkSr 6.13 - Просмотр подробной информации по страховому полису (СМР).",
        description = "API для просмотра подробной информации по страховому полису СМР.")
    override fun getConstructionInstallationAgreement(
    @Valid @RequestParam riskAgreementId: UUID
    ): RiskAgreementConstructionResponseDto {
        return service.getConstructionInstallationAgreement(riskAgreementId)
    }
}
