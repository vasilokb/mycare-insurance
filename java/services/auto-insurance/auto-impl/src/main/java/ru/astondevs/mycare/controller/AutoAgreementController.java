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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import ru.astondevs.mycare.dto.request.AgreementRenewingRequestDto;
import ru.astondevs.mycare.dto.response.AgreementCreationResponseDto;
import ru.astondevs.mycare.dto.response.AutoAgreementInfoResponseDto;
import ru.astondevs.mycare.dto.response.InsuranceCreationResponseDto;
import ru.astondevs.mycare.starterexceptionhandler.handler.ErrorResponse;

@Validated
@RequestMapping("api/v1/auto-service/auto-agreement")
@Tag(name = "AutoAgreementController", description = "Контроллер для управления договорами страхования")
public interface AutoAgreementController {

    /**
     * AuSr 2 - Создание договора страхования авто
     *
     * @param autoInsuranceId id заявки, для которой создается договор.
     * @return ResponseEntity со статусом ответа и id созданного договора.
     */
    @Operation(
        summary = "AuSr 2 - Создание договора страхования авто",
        description = "Данный эндпоинт предназначен для создания и сохранения в БД"
                      + " договора страхования авто на основании соответствующей заявки"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Договор успешно создан"),
        @ApiResponse(responseCode = "400", description = "Некорректные данные запроса",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "404", description = "Документ по указанному идентификатору не найден",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))})
    })
    @PostMapping("/{autoInsuranceId}")
    @ResponseStatus(HttpStatus.CREATED)
    AgreementCreationResponseDto createAutoAgreement(@PathVariable UUID autoInsuranceId);

    /**
     * Создает заявление на продление договора автострахования
     *
     * @param agreementId Идентификатор договора, действие которого требуется продлить
     * @param requestDto  DTO, хранящее в себе информацию из тела запроса на создание заявления о
     *                    получении страховой выплаты.
     * @return ResponseEntity со статусом ответа.
     */

    @Operation(
        summary = "AuSr 6 - Продление договора автострахования",
        description = "API предназначено для создания заявок на продление договора автострахования"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Заявка на продление успешно создана"),
        @ApiResponse(responseCode = "400", description = "Некорректные данные запроса",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "404",
            description = "Страховой договор с указанным идентификатором не найден",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))})
    })
    @PostMapping("/{agreementId}/renew")
    @ResponseStatus(HttpStatus.CREATED)
    InsuranceCreationResponseDto renewAgreement(@PathVariable UUID agreementId,
        @Valid @RequestBody AgreementRenewingRequestDto requestDto);

    /**
     * Предоставляет список договоров автострахования по идентификатору пользователя
     *
     * @param individual_id идентификатор пользователя
     * @return список договору автострахования пользователя
     */
    @Operation(
        summary = "AuSr ? - Инфо от SA. Добавить, когда создадут задачу. (Просмотр списка договоров автострахования по идентификатору пользователя)",
        description = "Инфо от SA. Добавить, когда создадут задачу. (Просмотр списка договоров автострахования по идентификатору пользователя)"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Успешное получение информации по договору автострахования"),
        @ApiResponse(responseCode = "400", description = "Некорректные данные запроса",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "404", description = "Договоры автострахования по указанному " +
                                                         "идентификатору пользователя не найдены",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))})
    })
    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    List<AutoAgreementInfoResponseDto> getAgreementsByIndividualId(
        @RequestParam UUID individual_id);
}
