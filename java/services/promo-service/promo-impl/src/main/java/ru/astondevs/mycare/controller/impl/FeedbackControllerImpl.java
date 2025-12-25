package ru.astondevs.mycare.controller.impl;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.time.LocalDate;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import ru.astondevs.mycare.controller.FeedbackController;
import ru.astondevs.mycare.dto.request.CreateFeedBackDtoRequest;
import ru.astondevs.mycare.dto.request.UpdateFeedbackRequestDto;
import ru.astondevs.mycare.dto.response.FeedbackDtoResponse;
import ru.astondevs.mycare.dto.response.FeedbackGetResponseDto;
import ru.astondevs.mycare.model.enums.FeedbackStatus;
import ru.astondevs.mycare.service.FeedbackService;
import ru.astondevs.mycare.starterexceptionhandler.handler.ErrorResponse;

/**
 * Контроллер для {@linkplain ru.astondevs.mycare.model.entity.Feedback} управления информацией об
 * обратной связи
 */
@RestController
@RequiredArgsConstructor
@Validated
@Tag(
    name = "FeedbackController",
    description = "Контроллер для управления информацией об обратной связи")
public class FeedbackControllerImpl implements FeedbackController {

  private final FeedbackService feedbackService;

  @Override
  @Operation(summary = "PromoS - 6 Публикация отзыва пользователем с использованием Kafka")
  @ApiResponse(responseCode = "201", description = "Успешная публикация отзыва")
  public Mono<FeedbackDtoResponse> sendFeedback(@RequestBody CreateFeedBackDtoRequest feedbackDto) {
    return feedbackService.sendFeedback(feedbackDto);
  }

  @Override
  @Operation(summary = "PromoS - 6 Публикация отзыва пользователем")
  @ApiResponses({
      @ApiResponse(responseCode = "201", description = "Успешное создание отзыва"),
      @ApiResponse(responseCode = "400", description = "Некорректные данные запроса", content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
      @ApiResponse(responseCode = "404", description = "Отзывы не найдены", content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
      @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера", content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
  })
  public Mono<UUID> addFeedback(@RequestBody CreateFeedBackDtoRequest feedbackDto) {
    return feedbackService.createFeedback(feedbackDto);
  }

  @Override
  @Operation(summary = "PromoS - 7 Просмотр отзывов")
  @ApiResponses({
      @ApiResponse(responseCode = "200", description = "Успешное получение отзывов"),
      @ApiResponse(responseCode = "400", description = "Некорректные данные запроса", content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
      @ApiResponse(responseCode = "404", description = "Отзывы не найдены", content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
      @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера", content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
  })
  public Flux<FeedbackGetResponseDto> getFeedback(
      @PathVariable FeedbackStatus status,
      @RequestParam(required = false) Boolean hasResponse,
      @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateFrom,
      @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateTo,
      @ParameterObject @PageableDefault(sort = "updateDatetime", direction = Sort.Direction.DESC) Pageable pageable) {
    return feedbackService.getFeedback(status, hasResponse, dateFrom, dateTo, pageable);
  }

  @Override
  @Operation(summary = "PromoS - 11 Изменение данных отзыва")
  @ApiResponses({
      @ApiResponse(responseCode = "204", description = "Успешное обновление отзыва"),
      @ApiResponse(responseCode = "404", description = "Отзыв не найден", content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
      @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера", content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
  })
  public Mono<Void> updateFeedback(@PathVariable UUID feedbackId, @RequestBody UpdateFeedbackRequestDto dto) {
    return feedbackService.updateFeedback(feedbackId, dto);
  }
}
