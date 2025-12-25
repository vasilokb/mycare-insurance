package ru.astondevs.mycare

import io.swagger.v3.oas.annotations.tags.Tag
import jakarta.validation.Valid
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PatchMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import ru.astondevs.mycare.dto.insurance.CargoInsuranceCreateDto
import ru.astondevs.mycare.dto.insurance.ConstructionInstallationInsuranceDto
import ru.astondevs.mycare.dto.insurance.PolicyInsuranceDto
import ru.astondevs.mycare.dto.insurance.RiskInsuranceUpdateStatusDto
import ru.astondevs.mycare.dto.insurance.RisksInsuranceIdDto
import java.util.UUID

/**
 * Предоставляет API для управления заявками на страхование рисков
 *
 * @author Azimov Ruslan
 */
@RequestMapping("/api/v1/risks-service/insurance")
@Tag(name = "RiskInsuranceController", description = "контроллер для управления заявками на страхование")
interface RiskInsuranceControllerApi {

    /**
     * RkSr 6.2 - Отправка заявки на оформление страхования грузов
     *
     * Метод для создания новой заявки на страхование груза
     */
    @PostMapping("/cargo")
    fun createCargoInsurance(
        @Valid @RequestBody cargoInsuranceCreateDto: CargoInsuranceCreateDto
    ): RisksInsuranceIdDto

    /**
     * RkSr 6.1 - Создание заявки на страхование строительно-монтажных работ.
     *
     * Оформление заявки на страхование строительно-монтажных работ.
     */
    @PostMapping("/construction-installation")
    fun createConstructionInstallationInsurance(
        @Valid @RequestBody constructionInstallationInsuranceDto: ConstructionInstallationInsuranceDto
    ): RisksInsuranceIdDto

    /**
     * RkSr 6.8 - Получение списка заявок на полис по страхованию рисков
     *
     * Этот эндпоинт позволяет пользователям получить список заявок на полис
     */
    @GetMapping("/{companyId}")
    fun getInsurancePolicy(
        @Valid @PathVariable companyId: UUID
    ): ResponseEntity<List<PolicyInsuranceDto>>

    /**
     * RkSr 6.4.1 - Обработка заявки на страхование грузов
     *
     * Метод для изменения заявки на оформление полиса страхования грузов (отклонение/одобрение)
     */
    @PatchMapping("/{riskInsuranceId}")
    fun updateInsuranceStatus(
        @Valid @PathVariable riskInsuranceId: UUID,
        @Valid @RequestBody riskInsuranceUpdateStatusDto: RiskInsuranceUpdateStatusDto
    ) : RisksInsuranceIdDto
}
