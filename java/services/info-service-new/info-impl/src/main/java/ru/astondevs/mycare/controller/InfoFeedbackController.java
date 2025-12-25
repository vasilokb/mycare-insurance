package ru.astondevs.mycare.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import ru.astondevs.mycare.dto.request.CreateFeedBackDtoRequest;
import ru.astondevs.mycare.dto.request.FeedbackDto;
import ru.astondevs.mycare.dto.request.UpdateFeedbackDto;
import ru.astondevs.mycare.dto.response.FeedbackDtoResponse;
import ru.astondevs.mycare.dto.response.FeedbackGetResponseDto;
import ru.astondevs.mycare.model.enums.FeedbackStatus;
import ru.astondevs.mycare.starterexceptionhandler.handler.ErrorResponse;

@RequestMapping("api/v1/info-service-new/feedback")
@Tag(name = "InfoFeedbackController", description = "Контроллер для управления информацией об обратной связи")
@Validated
public interface InfoFeedbackController {
    @Operation(
        summary = "InSr - 6 Публикация отзыва пользователем с использованием Kafka",
        description = "Эндпойнт для публикации отзыва пользователя"
    )
    @PostMapping("api/v1/info-service-new/kafka/")
    @ResponseStatus(HttpStatus.CREATED)
    FeedbackDtoResponse sendFeedback(@RequestBody FeedbackDto feedbackDto);

    @Operation(
        summary = "InSr - 7 Просмотр отзывов",
        description = "Данный эндпоинт предназначен для отображения отзывов"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Успешное получение отзывов"),
        @ApiResponse(responseCode = "400", description = "Некорректные данные запроса",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "404", description = "Отзывы не найдены",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))})
    })
    @ResponseStatus(HttpStatus.OK)
    @GetMapping("/{status}")
    List<FeedbackGetResponseDto> getFeedback(
        @PathVariable FeedbackStatus status,
        @RequestParam(required = false) Boolean hasResponse,
        @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
        @RequestParam(required = false) LocalDate dateFrom,
        @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
        @RequestParam(required = false) LocalDate dateTo,
        @ParameterObject
        @PageableDefault(
            sort = "updateDatetime",
            direction = Sort.Direction.DESC) Pageable pageable);

    @Operation(
        summary = "InSr - 6 Публикация отзыва пользователем",
        description = "Данный эндпоинт предназначен для создания отзывов пользователем"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Успешное создание отзыва"),
        @ApiResponse(responseCode = "400", description = "Некорректные данные запроса",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "404", description = "Отзывы не найдены",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))})
    })
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    UUID addFeedback(@RequestBody CreateFeedBackDtoRequest feedbackDto);

    @Operation(
        summary = "InSr - 11 Изменение данных отзыва",
        description = "Данный эндпоинт предназначен для изменения статуса отзыва и текста ответа компании"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Успешное обновление отзыва"),
        @ApiResponse(responseCode = "400", description = "Некорректные данные запроса",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))})
    })
    @PatchMapping("/{feedbackId}")
    @ResponseStatus(HttpStatus.OK)
    void updateFeedback(@PathVariable UUID feedbackId, @RequestBody UpdateFeedbackDto dto);
}
