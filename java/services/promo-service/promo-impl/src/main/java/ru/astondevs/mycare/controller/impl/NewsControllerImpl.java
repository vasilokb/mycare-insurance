package ru.astondevs.mycare.controller.impl;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.time.LocalDateTime;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import ru.astondevs.mycare.controller.NewsController;
import ru.astondevs.mycare.dto.request.NewsCreateRequestDto;
import ru.astondevs.mycare.dto.response.NewsCreateResponseDto;
import ru.astondevs.mycare.dto.response.NewsDto;
import ru.astondevs.mycare.service.NewsService;
import ru.astondevs.mycare.starterexceptionhandler.handler.ErrorResponse;

@RestController
@RequiredArgsConstructor
@Validated
@Tag(name = "NewsController", description = "Контроллер для управления новостями")
@RequestMapping("api/v1/promo-service/news")
public class NewsControllerImpl implements NewsController {

  private final NewsService newsService;

  @Override
  @Operation(
      summary = "InSr - 4 Просмотр полного списка новостей",
      description =
          "Возвращает все новости на отдельной странице, отсортированные по дате публикации",
      parameters = {
        @Parameter(
            name = "titlePart",
            description = "Фильтр по части заголовка",
            example = "дтп",
            in = ParameterIn.QUERY),
        @Parameter(
            name = "textPart",
            description = "Фильтр по части текста",
            example = "сегодня",
            in = ParameterIn.QUERY),
        @Parameter(
            name = "publicationDateTime",
            description = "Фильтр по дате публикации",
            example = "2024-03-15T00:00:00",
            in = ParameterIn.QUERY)
      })
  public Flux<NewsDto> getAllNews(
      String titlePart, String textPart, LocalDateTime publicationDatetime, Pageable pageable) {
    return newsService.getAllNews(titlePart, textPart, publicationDatetime, pageable);
  }

  @Override
  @Operation(
      summary = "InSr - 5 Просмотр отдельной новости",
      description = "Отображает новость по её Id")
  public Mono<NewsDto> getNewsById(UUID newsId) {
    return newsService.getNewsById(newsId);
  }

  @Override
  @Operation(
      summary = "PromoS - 29 Удаление новости",
      description = "API предназначено для удаления новости")
  @ApiResponses({
    @ApiResponse(responseCode = "204", description = "Новость успешно удалена."),
    @ApiResponse(
        responseCode = "400",
        description = "Некорректный запрос",
        content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
    @ApiResponse(
        responseCode = "401",
        description = "Ошибка авторизации",
        content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
    @ApiResponse(
        responseCode = "404",
        description = "Новость не найдена",
        content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
    @ApiResponse(
        responseCode = "500",
        description = "Внутренняя ошибка сервера",
        content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
  })
  public Mono<ResponseEntity<Void>> deleteNews(UUID newsId) {
    return newsService.deleteNews(newsId).thenReturn(ResponseEntity.noContent().build());
  }

  @Override
  @Operation(
      summary = "PromoS - 15 Добавление черновика новости",
      description = "В этой точке интеграции необходимо отразить процесс добавления черновика"
                    + "новости модератором. Указанный метод доступен только для модератора сайта."
  )
  @ApiResponses(value = {
      @ApiResponse(responseCode = "201", description = "Успешное создание новости",
          content = {@Content(schema = @Schema(implementation = NewsCreateResponseDto.class))}),
      @ApiResponse(responseCode = "400", description = "Некорректные данные запроса",
          content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
      @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера",
          content = {@Content(schema = @Schema(implementation = ErrorResponse.class))})
  })
  public Mono<NewsCreateResponseDto> createNews(NewsCreateRequestDto newsCreateRequestDto) {
    return newsService.createNews(newsCreateRequestDto);
  }
}
