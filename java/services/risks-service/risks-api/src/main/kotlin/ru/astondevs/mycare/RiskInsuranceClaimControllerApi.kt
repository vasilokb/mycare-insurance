package ru.astondevs.mycare

import io.swagger.v3.oas.annotations.tags.Tag
import jakarta.validation.Valid
import java.util.UUID
import org.springframework.http.ResponseEntity
import org.springframework.validation.annotation.Validated
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestParam
import ru.astondevs.mycare.dto.insuranceclaim.ConstructionInstallationRequest
import ru.astondevs.mycare.dto.insuranceclaim.ConstructionInstallationResponse
import ru.astondevs.mycare.dto.insuranceclaim.InsuranceClaimCargoCreationRequest
import ru.astondevs.mycare.dto.insuranceclaim.InsuranceClaimCargoCreationResponse
import ru.astondevs.mycare.dto.insuranceclaim.InsuranceClaimResponse

/**
 * Предоставляет API для управления заявлениями на страховую выплату
 *
 * @author Aleksandr Bratchin
 */
@RequestMapping("/api/v1/risks-service/claims")
@Validated
@Tag(
    name = "RiskInsuranceClaimController",
    description = "контроллер для управления заявлениями на страховую выплату"
)
interface RiskInsuranceClaimControllerApi {

    /**
     * RkSr 6.7 - Посмотреть подробную информацию по заявке на выплату (Строительно-монтажные работы).
     *
     * Этот эндпоинт позволяет пользователям получить подробную информацию по полису строительно-монтажных
     * работ для указанного идентификатора заявки на выплату.
     */
    @GetMapping("/{claimId}")
    fun getInsuranceClaimResponse(
        @Valid @PathVariable claimId: UUID
    ): ResponseEntity<InsuranceClaimResponse>

    /**
     * RkSr 6.6 - Отправить заявление на получение страховой выплаты по страхованию грузов
     *
     * API предназначено для отправки заявления на получение страховой выплаты по
     * страхованию грузов.  Он позволяет пользователям заполнить форму заявления,
     * прикрепить необходимые документы и отправить запрос на рассмотрение страховой компанией.
     */
    @PostMapping("/cargo")
    fun createCargoInsuranceClaim(
        @Valid @RequestBody insuranceClaimCargoRequest: InsuranceClaimCargoCreationRequest
    ): InsuranceClaimCargoCreationResponse


    /**
     * RkSr 6.5 - Отправить заявление на получение страховой выплаты (Строительно-монтажные работы)
     *
     * API предназначено для отправки заявления на получение страховой выплаты
     * по страхованию строительно-монтажных работ. Он позволяет пользователям заполнить форму заявления
     * прикрепить необходимые документы и отправить запрос на рассмотрение страховой компанией.
     */
    @PostMapping("/submit/construction-installation")
    fun submitConstructionInstallation(
        @Valid @RequestBody constructionInstallationRequest: ConstructionInstallationRequest
    ): ConstructionInstallationResponse

    /**
     * RkSr 6.12 - Просмотр списка полисов по ID компании
     *
     * API предназначено для получения список всех заявок на полис по страхованию рисков
     * оформленных конкретным пользователем (Ю.Л.) по идентификатору компаний
     */
    @GetMapping
    fun getByCompanyId(
        @Valid @RequestParam companyId: UUID
    ): List<InsuranceClaimResponse>
}
