package ru.astondevs.mycare.controller

import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.Parameter
import io.swagger.v3.oas.annotations.media.Content
import io.swagger.v3.oas.annotations.media.Schema
import io.swagger.v3.oas.annotations.responses.ApiResponse
import io.swagger.v3.oas.annotations.responses.ApiResponses
import io.swagger.v3.oas.annotations.tags.Tag
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.validation.annotation.Validated
import org.springframework.web.bind.annotation.*
import ru.astondevs.mycare.dto.PropertyInsuranceDto
import ru.astondevs.mycare.dto.PropertyInsuranceSaveDto
import ru.astondevs.mycare.dto.request.apartment.ApartmentInsuranceRequestBody
import ru.astondevs.mycare.dto.response.PropertyInsuranceByIndividualIdResponseDto
import ru.astondevs.mycare.dto.response.PropertyInsuranceCreationResponseDto
import ru.astondevs.mycare.dto.response.PropertyTypeInsuranceDto
import ru.astondevs.mycare.model.enums.PropertyType
import ru.astondevs.mycare.service.PropertyInsuranceService
import ru.astondevs.mycare.starterexceptionhandler.handler.ErrorResponse
import ru.astondevs.mycare.model.entity.PropertyInsurance
import java.util.UUID

/**
 * Контроллер для [страховок недвижимости][PropertyInsurance]
 *
 * @author Filipp Stavcev
 */
@RestController
@Validated
@RequestMapping("api/v1/property-service/property-insurance")
@Tag(
    name = "PropertyInsuranceController",
    description = "Контроллер для управления страховками недвижимости"
)
class PropertyInsuranceController(private val service: PropertyInsuranceService) {

    /**
     * Получает список страховок недвижимости по id физ. лица
     *
     * @param individualId id физ.лица
     * @return Список [страховок][PropertyInsuranceDto] недвижимости
     */
    @GetMapping("/agreements")
    fun getPropertyInsurancesByIndividualId(
        @RequestParam("individualId") @Parameter(description = "id физ.лица") individualId: UUID
    ): List<PropertyInsuranceDto> =
        service.propertyById(
            individualId
        )


    /**
     * PrSr 1.0 Создает новый полис страхования имущества
     *
     *
     * Этот метод принимает запрос на оформление страхования квартиры и идентификатор
     * пользователя,
     * выполняет необходимые операции для создания полиса и возвращает статус 201 Created при
     * успешном завершении
     *
     * @param request объект запроса, содержащий данные о квартире и параметры страхования
     * @return [PropertyInsuranceCreationResponseDto] с HTTP статусом 201 Created
     */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun create(@RequestBody request: @Valid ApartmentInsuranceRequestBody):
            PropertyInsuranceCreationResponseDto = service.createApartmentInsurance(request)

    /**
     * PrSr-7.7 Продление полиса по страхованию имущества
     *
     * @param insuranceSaveDto [PropertyInsuranceSaveDto] данные для сохранения заявления на
     * страхование
     * @return id сохраненного заявления
     */
    @PostMapping("/renew")
    fun savePropertyInsuranceRenew(
        @RequestBody insuranceSaveDto: @Valid PropertyInsuranceSaveDto
    ): UUID = service.savePropertyInsuranceRenew(insuranceSaveDto)


    /***
     * AuSr 8 - Получение списка заявок на страхование авто по id пользователя
     * Данный эндпоинт предназначен для получения списка заявок на страхование авто по ID клиента.
     *
     * @param individualId id пользователя
     * @return список заявок
     */
    @Operation(
        summary = "PrSr-7.11 Получение списка заявок на оформление полиса по id пользователя",
        description = ("Данный эндпоинт предназначен для получения списка заявок на "
                + "оформление полиса.")
    )
    @ApiResponses(
        value = [ApiResponse(
            responseCode = "200",
            description = "Список заявок получен"
        ), ApiResponse(
            responseCode = "400",
            description = "Запрос содержит некорректные данные.",
            content = [Content(schema = Schema(implementation = ErrorResponse::class))]
        ), ApiResponse(
            responseCode = "404",
            description = "Список заявок не найден.",
            content = [Content(schema = Schema(implementation = ErrorResponse::class))]
        ), ApiResponse(
            responseCode = "500",
            description = "Внутренняя ошибка сервера",
            content = [Content(schema = Schema(implementation = ErrorResponse::class))]
        ), ApiResponse(
            responseCode = "503",
            description = "Сервер не доступен",
            content = [Content(schema = Schema(implementation = ErrorResponse::class))]
        )]
    )
    @GetMapping("/{individualId}")
    @ResponseStatus(
        HttpStatus.OK
    )
    fun getInsuranceByIndividualId(
        @PathVariable individualId: UUID
    ): List<PropertyInsuranceByIndividualIdResponseDto> =
        service.getInsuranceByIndividualId(individualId)


    /**
     * PrSr 3.3 - Получение списка заявок на страхование имущества ФЛ по id пользователя и типу
     * недвижимости. Данный эндпоинт предназначен для получение списка заявок на страхование
     * имущества ФЛ по id пользователя и типу недвижимости.
     *
     * @param individualId id пользователя
     * @param propertyType тип недвижимости
     * @return список заявок
     */
    @Operation(
        summary = "PrSr 3.3 - Получение списка заявок на страхование имущества ФЛ по id пользователя и типу имущества. ",
        description = "Данный эндпоинт предназначен для получение списка заявок на страхование имущества ФЛ по id пользователя и типу недвижимости."
    )
    @GetMapping
    fun getInsurancesByTypeAndIndividualId(
        @RequestParam("individualId") @Parameter(
            description = "individualId",
            example = "3fa85f64-5717-4562-b3fc-2c963f66afa6"
        ) individualId: UUID,
        @RequestParam("propertyType") @Parameter(
            description = "propertyType",
            example = "APARTMENT_PROPERTY"
        ) propertyType: PropertyType
    ): List<PropertyTypeInsuranceDto> =
        service.getInsurancesByTypeAndIndividualId(individualId, propertyType)

}
