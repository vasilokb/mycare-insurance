package ru.astondevs.mycare

import io.swagger.v3.oas.annotations.tags.Tag
import jakarta.validation.Valid
import java.util.UUID
import org.springframework.validation.annotation.Validated
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import ru.astondevs.mycare.dto.insurance.RisksInsuranceIdDto
import ru.astondevs.mycare.dto.riskagreement.InsuranceClaimReviewRequestDto
import ru.astondevs.mycare.dto.riskagreement.InsuranceClaimReviewResponseDto
import ru.astondevs.mycare.dto.riskagreement.RiskAgreementConstructionInstallationRenewDto
import ru.astondevs.mycare.dto.riskagreement.RiskAgreementCargoRenewDto
import ru.astondevs.mycare.dto.riskagreement.RiskAgreementConstructionResponseDto
import ru.astondevs.mycare.dto.riskagreement.RiskAgreementResponseDto

/**
 * Предоставляет API для управления договором страхования строительно-монтажных работ
 *
 * @author Aleksandr Bratchin
 */
@RequestMapping("/api/v1/risks-service/risk-agreement")
@Validated
@Tag(
    name = "RiskAgreementControllerApi",
    description = "Контроллер для управления договором страхования строительно-монтажных работ"
)
interface RiskAgreementControllerApi {

    /**
     * RkSr 6.3 - Создание договора страхования строительно-монтажных работ.
     *
     * Создание договора страхования строительно-монтажных работ на основании оформленной
     * заявки представителем компании на страхование строительно-монтажных работ.
     */
    @PostMapping("/construction-installation/{riskInsuranceId}")
    fun createRiskAgreement(
        @Valid @PathVariable riskInsuranceId: UUID
    ): RiskAgreementResponseDto

    /**
     * RkSr 6.9 - Продление договора страхования грузов
     *
     * Метод для создания заявки на продление страхования груза
     */
    @PutMapping("/cargo/{riskAgreementId}/renew")
    fun renewCargoAgreement(
        @Valid @PathVariable riskAgreementId: UUID,
        @Valid @RequestBody riskAgreementCargoRenewDto: RiskAgreementCargoRenewDto
    ): RisksInsuranceIdDto

    /**
     * RkSr 6.11 - Рассмотрение страхового случая сотрудником компании (СМР)
     *
     * Рассмотрение сотрудником СК заявки на выплату страхового возмещения в отношении СМР
     */
    @PutMapping("/construction-installation/agreements/{riskAgreementId}/claims/{claimId}")
    fun reviewInsuranceClaim(
        @Valid @PathVariable riskAgreementId: UUID,
        @Valid @PathVariable claimId: UUID,
        @Valid @RequestBody insuranceClaimReviewRequestDto: InsuranceClaimReviewRequestDto
    ): InsuranceClaimReviewResponseDto

    /**
     * RkSr 6.10 - Продление договора страхования строительно-монтажных работ
     *
     * Метод для создания заявки на продление страхования строительно-монтажных работ
     */
    @PostMapping("/construction-installation/{riskAgreementId}/renew")
    fun renewConstructionInstallationAgreement(
        @Valid @PathVariable riskAgreementId: UUID,
        @Valid @RequestBody riskAgreementConstructionInstallationRenewDto:
        RiskAgreementConstructionInstallationRenewDto
    ): RisksInsuranceIdDto


    /**
     * RkSr 6.4.2 - Создание договора страхования грузов
     *
     * Метод для создания договора страхования грузов на основании оформленной заявки представителем компании
     */
    @PostMapping("/cargo/{riskInsuranceId}")
    fun createCargoRiskAgreement(
        @Valid @PathVariable riskInsuranceId: UUID
    ): RiskAgreementResponseDto


    /**
     * RkSr 6.13 - Просмотр подробной информации по страховому полису (СМР)
     *
     * Метод для просмотра подробной информации по страховому полису СМР
     */
    @GetMapping("/construction-installation/")
    fun getConstructionInstallationAgreement(
        @Valid @RequestParam riskAgreementId: UUID
    ): RiskAgreementConstructionResponseDto
}
