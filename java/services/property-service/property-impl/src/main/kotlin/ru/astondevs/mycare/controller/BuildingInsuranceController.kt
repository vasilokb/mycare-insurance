package ru.astondevs.mycare.controller

import io.swagger.v3.oas.annotations.tags.Tag
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import ru.astondevs.mycare.dto.request.building.BuildingInsuranceRenewRequestBody
import ru.astondevs.mycare.dto.request.building.BuildingInsuranceRequestBody
import ru.astondevs.mycare.service.PropertyInsuranceService
import ru.astondevs.mycare.model.entity.Property
import ru.astondevs.mycare.model.entity.PropertyInsurance
import java.util.UUID

/**
 * Контроллер для [страховок имущества предприятий (здание)][PropertyInsurance]
 * Данный класс не используется, так как есть единая сущность [Property]
 *
 * @author Georgiy Panarin
 */
@Deprecated("")
@RestController
@RequestMapping("api/v1/property-service/building")
@Tag(
    name = "BuildingInsuranceController",
    description = "Контроллер для управления страховками имущества предприятий (здание)"
)
class BuildingInsuranceController(
    val service: PropertyInsuranceService
) {
    /**
     * PrSr 4.1 Создает новый полис страхования имущества предприятий (здание)
     *
     *
     * Этот метод принимает запрос на оформление страхования имущества предприятий (здание) с
     * идентификатором
     * организации, выполняет необходимые операции для создания полиса и возвращает статус 201
     * Created при успешном завершении
     *
     * @param request объект запроса, содержащий данные о предприятии (здание) и параметры
     * страхования
     * @return [ResponseEntity] с HTTP статусом 201 Created
     */
    @PostMapping
    fun create(
        @RequestBody request: @Valid BuildingInsuranceRequestBody
    ): ResponseEntity<UUID> {
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(service.createBuildingInsurance(request).propertyInsuranceId)
    }

    /**
     * PrSr 7.11.2 - Продление полиса по страхованию имущества предприятий (здание)
     *
     * @param request [BuildingInsuranceRenewRequestBody] объект запроса, содержащий данные
     * о продлении страховки предприятия (здание) и параметры страхования.
     *
     * @return [ResponseEntity] с HTTP статусом 201 Created, id сохраненного заявления.
     */
    @PostMapping("/renew")
    fun savePropertyInsuranceRenew(
        @RequestBody request: @Valid BuildingInsuranceRenewRequestBody
    ): ResponseEntity<UUID> {
        return ResponseEntity.ok<UUID>(service.savePropertyInsuranceRenew(request))
    }
}