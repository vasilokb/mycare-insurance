package ru.astondevs.mycare.controller

import io.swagger.v3.oas.annotations.Operation
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PatchMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestController
import ru.astondevs.mycare.RiskInsuranceControllerApi
import ru.astondevs.mycare.dto.insurance.CargoInsuranceCreateDto
import ru.astondevs.mycare.dto.insurance.ConstructionInstallationInsuranceDto
import ru.astondevs.mycare.dto.insurance.PolicyInsuranceDto
import ru.astondevs.mycare.dto.insurance.RiskInsuranceUpdateStatusDto
import ru.astondevs.mycare.dto.insurance.RisksInsuranceIdDto
import ru.astondevs.mycare.service.impl.RiskInsuranceServiceImpl
import java.util.UUID

/**
 * Контроллер для управления заявками на страхование
 *
 * @author Azimov Ruslan
 */
@RestController
class RiskInsuranceController(
    private val service: RiskInsuranceServiceImpl
) : RiskInsuranceControllerApi {

    @PostMapping("/cargo")
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(
        summary = "RkSr 6.2 - Отправка заявки на оформление страхования грузов",
        description = "API предназначено для отправки заявок на оформление страхования грузов. ")
    override fun createCargoInsurance(
        @Valid @RequestBody cargoInsuranceCreateDto: CargoInsuranceCreateDto
    ): RisksInsuranceIdDto = service.createCargoInsurance(cargoInsuranceCreateDto)

    @PostMapping("/construction-installation")
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(
        summary = "RkSr 6.1 - Создание заявки на страхование строительно-монтажных работ",
        description = "API предназначено для отправки заявок на оформление страхования строительно-монтажных работ. ")
    override fun createConstructionInstallationInsurance(
        @Valid @RequestBody constructionInstallationInsuranceDto: ConstructionInstallationInsuranceDto
    ): RisksInsuranceIdDto = service.createConstructionInstallationInsurance(constructionInstallationInsuranceDto)

    @GetMapping("/{companyId}")
    @Operation(
        summary = "RkSr 6.8 - Получение списка заявок на полис по страхованию рисков",
        description = "API предназначено позволяет пользователям получить список заявок на полис")
    override fun getInsurancePolicy(@Valid @PathVariable companyId: UUID)
            : ResponseEntity<List<PolicyInsuranceDto>> = ResponseEntity.status(HttpStatus.OK)
        .body(service.getPolicyInsurance(companyId))

    @PatchMapping("/{riskInsuranceId}")
    @Operation(
        summary = "RkSr 6.4.1 - Обработка заявки на страхование грузов",
        description = "API предназначено для изменения заявки на оформление полиса страхования грузов (отклонение/одобрение)"
    )
    override fun updateInsuranceStatus(
        @Valid @PathVariable riskInsuranceId: UUID,
        @Valid @RequestBody riskInsuranceUpdateStatusDto: RiskInsuranceUpdateStatusDto
    ): RisksInsuranceIdDto =
        service.updateInsuranceStatus(riskInsuranceId, riskInsuranceUpdateStatusDto)

}
