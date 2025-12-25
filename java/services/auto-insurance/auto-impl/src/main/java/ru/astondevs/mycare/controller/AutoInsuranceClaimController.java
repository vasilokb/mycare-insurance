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
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.multipart.MultipartFile;
import ru.astondevs.mycare.dto.request.AutoClaimCreationRequestDto;
import ru.astondevs.mycare.dto.request.ClaimRejectStatusDto;
import ru.astondevs.mycare.dto.response.AutoClaimCreationResponseDto;
import ru.astondevs.mycare.dto.response.AutoClaimInfoResponseDto;
import ru.astondevs.mycare.kafka.dto.ClaimStatusUpdateDto;
import ru.astondevs.mycare.starterexceptionhandler.handler.ErrorResponse;

@RequestMapping("/api/v1/auto-service/claims")
@Tag(name = "AutoInsuranceClaimController",
    description = "Контроллер для заявлений на страховую выплату")
public interface AutoInsuranceClaimController {

    /**
     * Создает заявление на получение страховой выплаты
     *
     * @param requestDto DTO, хранящее в себе информацию из тела запроса на создание заявления о
     *                   получении страховой выплаты.
     * @return ResponseEntity со статусом ответа.
     */
    @Operation(
        summary = "AuSr 3 - Создание заявления на получение страховой выплаты",
        description = "Создает и сохраняет в БД заявление на получение страховой выплаты"
                      + "по идентификатору страхового договора"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Заявление успешно создано"),
        @ApiResponse(responseCode = "400", description = "Некорректные данные запроса",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "404",
            description = "Страховой договор с указанным идентификатором не найден",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))})
    })
    @PostMapping(value = "/submit-autoinsurance", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @ResponseStatus(HttpStatus.CREATED)
    AutoClaimCreationResponseDto createAutoInsuranceClaim(
        @Parameter(description = "Файл", required = true)
        @RequestPart("documentList") List<MultipartFile> multipartFileList,
        @Parameter(description = "Данные заявки", required = true,
            content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                schema = @Schema(implementation = AutoClaimCreationRequestDto.class)))
        @Valid @RequestPart("autoClaim") AutoClaimCreationRequestDto requestDto
    );

    /**
     * Предоставляет подробную информацию о заявке на получение страховой выплаты по ее
     * идентификатору
     *
     * @param claimId идентификатор заявки на получении страховой выплаты.
     * @return ResponseEntity со статусом ответа.
     */
    @Operation(
        summary = "AuSr 4 - Посмотр подробной информацию о заявлении на получение страховой выплаты",
        description = "Позволяет получить подробную информацию о заявке на страховую выплату"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Успешное получение информации по заявке"),
        @ApiResponse(responseCode = "400", description = "Некорректные данные запроса",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "404", description = "Заявления по указанному идентификатору не найдены",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))})
    })
    @GetMapping("/{claimId}")
    @ResponseStatus(HttpStatus.OK)
    AutoClaimInfoResponseDto getClaimInfoById(@PathVariable UUID claimId);

    /**
     * Заявки на получение страховой выплаты в результате ее рассмотрения сотрудником страховой
     * компании меняет свой статут на "Отклонено"
     *
     * @param claimId         идентификатор заявки на получение страховой выплаты
     * @param rejectStatusDto ДТО с информацией о результате рассмотрения заявки
     */
    @Operation(
        summary = "AuSr 7.2 - Отклонение заявки на получение страховой выплаты сотрудником компании.",
        description = "Рассмотрение сотрудником СК заявки на выплату страхового возмещения и её отклонение"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Заявка успешна отклонена"),
        @ApiResponse(responseCode = "400", description = "Некорректные данные запроса",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "404", description = "Заявка не найдена",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))})
    })
    @PatchMapping("/{claimId}/reject")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Validated
    void rejectClaim(@PathVariable UUID claimId,
        @RequestBody @Valid ClaimRejectStatusDto rejectStatusDto);

    /**
     * Заявки на получение страховой выплаты в результате ее рассмотрения сотрудником страховой
     * компании меняет свой статут на "Одобрено"
     *
     * @param claimId идентификатор заявки на получение страховой выплаты
     */
    @Operation(
        summary = "AuSr 7.1 - Одобрение заявки на получение страховой выплаты сотрудником компании.",
        description = "Рассмотрение сотрудником СК заявки на выплату страхового возмещения для её одобрения"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Заявка успешно одобрена"),
        @ApiResponse(responseCode = "400", description = "Некорректные данные запроса",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "404", description = "Заявка не найдена",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))})
    })
    @PatchMapping("/{claimId}/approve")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Validated
    void approveClaim(@PathVariable UUID claimId);

    /**
     * Предоставляет список заявок по идентификатору пользователя
     *
     * @param individual_id идентификатор пользователя
     * @return список заявок пользователя
     */
    @Operation(
        summary = "AuSr 10 - Получение списка заявок на получение страховой выплаты",
        description = "Предназначен для получения списка заявок на выплаты пользователем по его ID"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Успешное получение информации по заявке"),
        @ApiResponse(responseCode = "400", description = "Некорректные данные запроса",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "404", description = "Заявления по указанному идентификатору " +
                                                         "пользователя не найдены",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))})
    })
    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    List<AutoClaimInfoResponseDto> getClaimByIndividualId(@RequestParam UUID individual_id);

    /**
     * Обработка заявки на получение страховой выплаты сотрудником страховой компании. Заявка меняет
     * свой статут на "Одобрено" или "Отклонено"
     *
     * @param claimId идентификатор заявки на получение страховой выплаты
     */
    @Operation(
        summary = "AuSr 7.1 - Обработка заявки на получение страховой выплаты сотрудником компании.",
        description = "Рассмотрение сотрудником СК заявки на выплату страхового возмещения "
                      + "для её одобрения или отклонения"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Заявка успешно обработана"),
        @ApiResponse(responseCode = "400", description = "Некорректные данные запроса",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "404", description = "Заявка не найдена",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))})
    })
    @PatchMapping("/{claimId}/update-status")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void updateClaimStatusOutbox(
        @PathVariable UUID claimId,
        @RequestBody @Valid ClaimStatusUpdateDto statusUpdateDto);
}
