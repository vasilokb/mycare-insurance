package ru.astondevs.mycare.controller

import io.swagger.v3.oas.annotations.tags.Tag
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import ru.astondevs.mycare.dto.PropertyInsuranceSaveDto
import ru.astondevs.mycare.dto.request.house.IndividualHouseInsuranceRequestBody
import ru.astondevs.mycare.service.PropertyInsuranceService
import ru.astondevs.mycare.model.entity.Property
import ru.astondevs.mycare.model.entity.PropertyInsurance
import java.util.UUID

/**
 * Контроллер для [страховок недвижимости (Дома)][PropertyInsurance]
 * Данный класс не используется, так как есть единая сущность [Property]
 *
 * @author Georgiy Panarin
 */
@Deprecated("")
@RestController
@RequestMapping("api/v1/property-service/indihouse")
@Tag(
    name = "IndividualHouseInsuranceController",
    description = "Контроллер для управления страховками недвижимости (Дома)"
)
class IndividualHouseInsuranceController(private val service: PropertyInsuranceService) {

    /**
     * PrSr 2.0 Создает новый полис страхования имущества (Дом)
     *
     *
     * Этот метод принимает запрос на оформление страхования дома и идентификатор
     * пользователя, выполняет необходимые операции для создания полиса и возвращает статус 201
     * Created при успешном завершении
     *
     * @param request объект запроса, содержащий данные о доме и параметры страхования
     * @return [ResponseEntity] с HTTP статусом 201 Created
     */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun create(
        @RequestBody request: @Valid IndividualHouseInsuranceRequestBody
    ): String {
        service.createIndividualHouseInsurance(request)
        return "Запрос успешен."
    }


    /**
     * PrSr-2.2 Продление полиса по страхованию имущества (Дом)
     *
     * @param insuranceSaveDto [PropertyInsuranceSaveDto] данные для сохранения заявления на
     * страхование
     * @return id сохраненного заявления
     */
    @PostMapping("/renew")
    fun savePropertyInsuranceRenew(
        @RequestBody insuranceSaveDto: @Valid PropertyInsuranceSaveDto
    ): UUID = service.savePropertyInsuranceRenew(insuranceSaveDto)
}