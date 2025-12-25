package ru.astondevs.mycare.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import ru.astondevs.mycare.dto.PropertyInsuranceDto;
import ru.astondevs.mycare.dto.PropertyInsuranceSaveDto;
import ru.astondevs.mycare.dto.request.apartment.ApartmentInsuranceRequestBody;
import ru.astondevs.mycare.dto.response.PropertyInsuranceByIndividualIdResponseDto;
import ru.astondevs.mycare.dto.response.PropertyInsuranceCreationResponseDto;
import ru.astondevs.mycare.dto.response.PropertyTypeInsuranceDto;
import ru.astondevs.mycare.model.entity.PropertyInsurance;
import ru.astondevs.mycare.model.enums.PropertyType;
import ru.astondevs.mycare.service.PropertyInsuranceService;
import ru.astondevs.mycare.starterexceptionhandler.handler.ErrorResponse;

/**
 * Контроллер для {@linkplain PropertyInsurance страховок недвижимости}
 *
 * @author Filipp Stavcev
 */
@RestController
@RequiredArgsConstructor
@Validated
@RequestMapping("api/v1/property-service/property-insurance")
@Tag(name = "PropertyInsuranceController", description = "Контроллер для управления страховками недвижимости")
public class PropertyInsuranceController {

    /**
     * Сервис для работы со страховками недвижимости
     */
    private final PropertyInsuranceService service;

    /**
     * Получает список страховок недвижимости по id физ. лица
     *
     * @param individualId id физ.лица
     * @return Список {@link PropertyInsuranceDto страховок} недвижимости
     */
    @GetMapping("/agreements")
    public ResponseEntity<List<PropertyInsuranceDto>> getPropertyInsurancesByIndividualId(
        @RequestParam("individualId") @Parameter(description = "id физ.лица") UUID individualId) {
        return ResponseEntity.ok(service.propertyById(individualId));
    }

    /**
     * PrSr 1.0 Создает новый полис страхования имущества
     *
     * <p>Этот метод принимает запрос на оформление страхования квартиры и идентификатор
     * пользователя,
     * выполняет необходимые операции для создания полиса и возвращает статус 201 Created при
     * успешном завершении</p>
     *
     * @param request объект запроса, содержащий данные о квартире и параметры страхования
     * @return {@link PropertyInsuranceCreationResponseDto} с HTTP статусом 201 Created
     */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PropertyInsuranceCreationResponseDto create(@Valid @RequestBody ApartmentInsuranceRequestBody request) {
        return service.createApartmentInsurance(request);
    }

    /**
     * PrSr-7.7 Продление полиса по страхованию имущества
     *
     * @param insuranceSaveDto {@link PropertyInsuranceSaveDto} данные для сохранения заявления на
     *                         страхование
     * @return id сохраненного заявления
     */
    @PostMapping("/renew")
    public ResponseEntity<UUID> savePropertyInsuranceRenew(
        @Valid @RequestBody PropertyInsuranceSaveDto insuranceSaveDto) {
        return ResponseEntity.ok(service.savePropertyInsuranceRenew(insuranceSaveDto));
    }

    /***
     * AuSr 8 - Получение списка заявок на страхование авто по id пользователя
     * Данный эндпоинт предназначен для получения списка заявок на страхование авто по ID клиента.
     *
     * @param individualId id пользователя
     * @return список заявок
     */
    @Operation(
        summary = "PrSr-7.11 Получение списка заявок на оформление полиса по id пользователя",
        description = "Данный эндпоинт предназначен для получения списка заявок на "
                      + "оформление полиса."
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Список заявок получен"),
        @ApiResponse(responseCode = "400", description = "Запрос содержит некорректные данные.",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "404", description = "Список заявок не найден.",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "503", description = "Сервер не доступен",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))})
    })
    @GetMapping("/{individualId}")
    @ResponseStatus(HttpStatus.OK)
    public List<PropertyInsuranceByIndividualIdResponseDto> getInsuranceByIndividualId(
        @PathVariable UUID individualId
    ) {
        return service.getInsuranceByIndividualId(individualId);
    }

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
    public List<PropertyTypeInsuranceDto> getInsurancesByTypeAndIndividualId(
        @RequestParam("individualId") @Parameter(description = "individualId", example = "3fa85f64-5717-4562-b3fc-2c963f66afa6") UUID individualId,
        @RequestParam("propertyType") @Parameter(description = "propertyType", example = "APARTMENT_PROPERTY") PropertyType propertyType) {
        return service.getInsurancesByTypeAndIndividualId(individualId, propertyType);
    }
}
