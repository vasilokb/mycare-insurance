package ru.astondevs.mycare.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.List;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import ru.astondevs.mycare.dto.request.AutoInsuranceCreateRequest;
import ru.astondevs.mycare.dto.response.InsuranceByIndividualIdResponseDto;
import ru.astondevs.mycare.dto.response.InsuranceCreationResponseDto;
import ru.astondevs.mycare.starterexceptionhandler.handler.ErrorResponse;

@Validated
@RequestMapping("api/v1/auto-service/auto-insurance")
@Tag(name = "AutoInsuranceController", description = "Контроллер для управления заявлениями на страхование")
public interface AutoInsuranceController {

    /**
     * AuSr 1 - Отправка заявки на оформление страхования авто
     *
     * @param autoInsuranceCreateRequest DTO заявки, хранящий в себе информацию о характеристиках
     *                                   авто, программе страхования и заявке на страхование.
     * @return ResponseEntity со статусом ответа.
     */
    @Operation(
        summary = "AuSr 1 - Отправка заявления на оформление полиса по страхованию авто",
        description = "Данный эндпоинт предназначен для оформления заявления на получение "
                      + "полиса автострахования"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Заявление успешно создано"),
        @ApiResponse(responseCode = "400", description = "Некорректные данные запроса",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "503", description = "Сервер не доступен",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))})
    })
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    InsuranceCreationResponseDto createAutoInsurance(
        @Valid @RequestBody AutoInsuranceCreateRequest autoInsuranceCreateRequest);

    /***
     * AuSr 8 - Получение списка заявок на страхование авто по id пользователя
     * Данный эндпоинт предназначен для получения списка заявок на страхование авто по ID клиента.
     *
     * @param individualId id пользователя
     * @return список заявок
     */
    @Operation(
        summary = "AuSr 8 - Получение списка заявок на страхование авто по id пользователя",
        description = "Данный эндпоинт предназначен для получения списка заявок на страхование авто по ID клиента."
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Список заявок получен"),
        @ApiResponse(responseCode = "400", description = "Запрос содержит некорректные данные.",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "503", description = "Сервер не доступен",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))})
    })
    @GetMapping("/{individualId}")
    @ResponseStatus(HttpStatus.OK)
    List<InsuranceByIndividualIdResponseDto> getInsuranceByIndividualId(
        @PathVariable UUID individualId);
}
