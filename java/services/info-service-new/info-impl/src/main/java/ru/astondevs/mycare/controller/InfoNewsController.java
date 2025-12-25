package ru.astondevs.mycare.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.data.web.PageableDefault;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.lang.Nullable;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import ru.astondevs.mycare.dto.request.DeleteNewsDto;
import ru.astondevs.mycare.dto.request.NewsCreateRequestDto;
import ru.astondevs.mycare.dto.response.NewsCreateResponseDto;
import ru.astondevs.mycare.dto.response.NewsDto;
import ru.astondevs.mycare.starterexceptionhandler.handler.ErrorResponse;

@RequestMapping("api/v1/info-service-new/news")
@Tag(name = "InfoNewsController", description = "Контроллер для управления новостями")
@Validated
public interface InfoNewsController {

    /**
     * Возвращает список всех новостей с фильтрацией, пагинацией и сортировкой по дате публикации
     * (по умолчанию — от новых к старым). Примеры запросов: фильтрация не обязательна Страница 2,
     * 10 новостей на странице: /api/v1/info-service-new/news?page=1&size=10 Сортировка по
     * возрастанию даты: /api/v1/info-service-new/news?sort=publicationDateTime,asc Страница 0,
     * размер 5, сортировка по убыванию:
     * /api/v1/info-service-new/news?page=0&size=5&sort=publicationDateTime,desc
     *
     * @param pageable объект пагинации. Если параметры не указаны, применяются значения по
     *                 умолчанию: размер страницы = 20, сортировка = publicationDateTime DESC.
     * @return страницу с новостями {@link Page < NewsDto >}.
     */
    @Operation(
        summary = "InSr - 4 Просмотр полного списка новостей",
        description =
            "Возвращает все новости на отдельной странице, отсортированные по дате публикации"
            + "полный адрес запроса: /news?page=0&size=20&sort=publicationDateTime,desc",
        parameters = {
            @Parameter(
                name = "titlePart",
                description = "Фильтр по части заголовка (регистронезависимый)",
                example = "дтп",
                in = ParameterIn.QUERY
            ),
            @Parameter(
                name = "textPart",
                description = "Фильтр по части текста новости (регистронезависимый)",
                example = "сегодня",
                in = ParameterIn.QUERY
            ),
            @Parameter(
                name = "publicationDateTime",
                description = "Фильтр по точной дате публикации (YYYY-MM-DDTHH:MM:SS)",
                example = "2024-03-15T00:00:00",
                in = ParameterIn.QUERY
            )}
    )
    @GetMapping
    Page<NewsDto> getAllNews(
        @RequestParam(required = false) @Nullable String titlePart,
        @RequestParam(required = false) @Nullable String textPart,
        @RequestParam(required = false)
        @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
        @Nullable LocalDateTime publicationDateTime,
        @ParameterObject
        @PageableDefault(
            size = 20,
            sort = "publicationDateTime",
            direction = Direction.DESC
        ) Pageable pageable);

    @Operation(
        summary = "InSr - 3 Просмотр новостного блока на главной странице",
        description = "Данный эндпойнт предназначен для получения 2х последних новостей"
    )

    @GetMapping("/two-latest-news")
    List<NewsDto> getNews();

    /**
     * InSr - 5 Просмотр новости, выбранной по id
     *
     * @return новость по ее id
     */
    @Operation(
        summary = "InSr - 5 Просмотр отдельной новости",
        description = "Отображает новость по её Id "
    )
    @GetMapping("/{newsId}")
    NewsDto getNewsById(@PathVariable("newsId") UUID newsId);

    @Operation(
        summary = "InSr - 16 Публикация черновика новости, вместо токена на даный момент заглушка "
                  + "надо вписать token" + " " + "После появления токена таску надо доработать ",
        description = "В этой точке интеграции необходимо отразить процесс публикации "
                      + "черновика новости модератором. Указанный метод доступен только для"
                      + " модератора сайта. Роль пользователя отслеживается с помощью Token"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Успешный запрос"),
        @ApiResponse(responseCode = "404",
            description = "Новость не найдена",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),


    })
    @PatchMapping("/{newsId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void publishDraft(@PathVariable UUID newsId, @RequestHeader("Token") String token);

    @Operation(
        summary = "InSr - 29 Удаление новости",
        description = "API предназначено для удаления новости"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Новость успешно удалена."),
        @ApiResponse(responseCode = "400", description = "Некорректный запрос",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "401", description = "Ошибка авторизации",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "404",
            description = "Вакансия не найдена",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),


    })
    @DeleteMapping("/{newsId}")
    @ResponseStatus(HttpStatus.OK)
    DeleteNewsDto deleteNewsDto(@PathVariable("newsId") @Valid UUID newsId);

    @Operation(
        summary = "InSr - 15 Добавление черновика новости",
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
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    NewsCreateResponseDto createNews(@RequestBody NewsCreateRequestDto newsCreateRequestDto);
}
