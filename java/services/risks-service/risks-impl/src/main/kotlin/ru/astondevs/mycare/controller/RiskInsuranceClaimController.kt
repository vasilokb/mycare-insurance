package ru.astondevs.mycare.controller

import jakarta.validation.Valid

import org.springframework.http.HttpStatus
import java.util.UUID
import io.swagger.v3.oas.annotations.tags.Tag
import io.swagger.v3.oas.annotations.Operation
import org.springframework.http.ResponseEntity
import org.springframework.validation.annotation.Validated
import org.springframework.web.bind.annotation.RestController
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.ResponseStatus
import ru.astondevs.mycare.RiskInsuranceClaimControllerApi
import ru.astondevs.mycare.dto.insuranceclaim.ConstructionInstallationRequest
import ru.astondevs.mycare.dto.insuranceclaim.ConstructionInstallationResponse
import ru.astondevs.mycare.dto.insuranceclaim.InsuranceClaimCargoCreationRequest
import ru.astondevs.mycare.dto.insuranceclaim.InsuranceClaimCargoCreationResponse
import ru.astondevs.mycare.dto.insuranceclaim.InsuranceClaimResponse
import ru.astondevs.mycare.service.impl.RiskInsuranceClaimServiceImpl

/**
 * Контроллер для управления заявлениями на страховую выплату
 *
 * @author Aleksandr Bratchin
 */
@RestController
@RequestMapping("/api/v1/risks-service/claims")
@Validated
@Tag(
    name = "RiskInsuranceClaimController",
    description = "контроллер для управления заявлениями на страховую выплату"
)
class RiskInsuranceClaimController(
    private val service: RiskInsuranceClaimServiceImpl
) : RiskInsuranceClaimControllerApi {

    @GetMapping("/{claimId}")
    @ResponseStatus(HttpStatus.OK)
    @Operation(
        summary = "RkSr 6.7 - Посмотреть подробную информацию по заявке на выплату",
        description = "Данный эндпоинт предназначен для получения подробной информации по заявке " +
                "на страховую выплату. Пользователи могут просматривать подробную информацию " +
                "по заявке на выплату, включая дату инцидента, дату подачи заявления, " +
                "статус заявления и прочие данные."
    )
    override fun getInsuranceClaimResponse(
        @Valid @PathVariable claimId: UUID
    ) = ResponseEntity
        .ok().body(service.getInsuranceClaimResponse(claimId))

    @PostMapping("/cargo")
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(
        summary = "RkSr 6.6 - Отправить заявление на получение страховой выплаты по страхованию грузов",
        description = "API предназначено для отправки заявления на получение страховой выплаты по\n" +
                "страхованию грузов.  Он позволяет пользователям заполнить форму заявления,\n" +
                "прикрепить необходимые документы и отправить запрос на рассмотрение страховой компанией."
    )
    override fun createCargoInsuranceClaim(
        @Valid @RequestBody insuranceClaimCargoRequest: InsuranceClaimCargoCreationRequest
    ): InsuranceClaimCargoCreationResponse {
        return service.createCargoInsuranceClaim(insuranceClaimCargoRequest)
    }

    @PostMapping("/submit/construction-installation")
    @Operation(
        summary = "RkSr 6.5 - Отправить заявление на получение страховой выплаты (Строительно-монтажные работы)",
        description = "Данный эндпоинт предназначен для отправки заявления на получение страховой выплаты" +
                "по страхованию строительно-монтажных работ. Он позволяет пользователям заполнить форму заявления," +
                "прикрепить необходимые документы и отправить запрос на рассмотрение страховой компанией."
    )
    @ResponseStatus(HttpStatus.CREATED)
    override fun submitConstructionInstallation(
        @Valid @RequestBody constructionInstallationRequest: ConstructionInstallationRequest
    ): ConstructionInstallationResponse {
        return service.submitConstructionInstallation(constructionInstallationRequest)
    }


    @Operation(
        summary = "RkSr 6.12 - Просмотр списка полисов по ID компании",
        description = "Получает список всех заявок на полис по страхованию рисков," +
                " оформленных конкретным пользователем (Ю.Л.) по идентификатору компаний"
    )
    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    override fun getByCompanyId(
        @Valid @RequestParam companyId: UUID
    ): List<InsuranceClaimResponse> {
        return service.getByCompanyId(companyId)
    }
}


