package ru.astondevs.mycare.controller

import io.swagger.v3.oas.annotations.tags.Tag
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import ru.astondevs.mycare.dto.request.commercial.CommercialInsuranceRenewRequestBody
import ru.astondevs.mycare.dto.request.commercial.CommercialInsuranceRequestBody
import ru.astondevs.mycare.service.PropertyInsuranceService
import ru.astondevs.mycare.model.entity.Property
import ru.astondevs.mycare.model.entity.PropertyInsurance
import java.util.UUID

/**
 * Контроллер для [страховок имущества предприятий (коммерческая][PropertyInsurance]
 * Данный класс не используется, так как есть единая сущность [Property]
 *
 * @author Georgiy Panarin
 */
@Deprecated("")
@RestController
@RequestMapping("api/v1/property-service/commercial")
@Tag(
    name = "CommercialInsuranceController",
    description = "Контроллер для управления страховками имущества предприятий (коммерческая недвижимость)"
)
class CommercialInsuranceController(private val service: PropertyInsuranceService) {
    /**
     * PrSr 4.2 Создает новый полис страхования имущества предприятий (коммерческая недвижимость)
     *
     *
     * Этот метод принимает запрос на оформление страхования имущества предприятий (коммерческая
     * недвижимость) с идентификатором организации, выполняет необходимые операции для создания
     * полиса и возвращает статус 201 Created при успешном завершении
     *
     * @param request [CommercialInsuranceRequestBody] объект запроса, содержащий данные о
     * предприятии (коммерческая недвижимость) и параметры страхования
     * @return [ResponseEntity] с HTTP статусом 201 Created, id сохраненного заявления
     */
    @PostMapping
    fun create(
        @RequestBody request: @Valid CommercialInsuranceRequestBody
    ): ResponseEntity<UUID> {
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(service.createCommercialInsurance(request).propertyInsuranceId)
    }

    /**
     * PrSr 7.11.1 - Продление полиса по страхованию (Коммерческая недвижимость)
     *
     * @param request [CommercialInsuranceRenewRequestBody] объект запроса, содержащий данные
     * о продлении страховки предприятия (коммерческая недвижимость) и параметры страхования.
     *
     * @return [ResponseEntity] с HTTP статусом 201 Created, id сохраненного заявления.
     */
    @PostMapping("/renew")
    fun savePropertyInsuranceRenew(
        @RequestBody request: @Valid CommercialInsuranceRenewRequestBody
    ): ResponseEntity<UUID> {
        return ResponseEntity.ok(service.savePropertyInsuranceRenew(request))
    }
}