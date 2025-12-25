package ru.astondevs.mycare.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.time.LocalDate;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.format.annotation.DateTimeFormat.ISO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import ru.astondevs.mycare.dto.request.BlockRequestDto;
import ru.astondevs.mycare.dto.response.BlockResponseCreatedDto;
import ru.astondevs.mycare.dto.response.BlockResponseDto;
import ru.astondevs.mycare.model.enums.BlockStatus;
import ru.astondevs.mycare.starterexceptionhandler.handler.ErrorResponse;

@Validated
@RequestMapping("api/v1/info-service-new/blocks")
@Tag(name = "InfoBlockController", description = "Контроллер для управления информацией о блокировках")
public interface InfoBlockController {

    /**
     * Возвращает список всех блокировок пользователей с фильтрацией, пагинацией и сортировкой по
     * дате публикации (по умолчанию — от новых к старым). Примеры запросов: фильтрация не
     * обязательна Страница 1, 10 новостей на странице:
     * /api/v1/info-service-new/blocks?blockStatus=BLOCK&page=1&size=10&sort=operationDateTime%2CDESC
     *
     * @param pageable объект пагинации. Если параметры не указаны, применяются значения по
     *                 умолчанию: размер страницы = 10, сортировка = publicationDateTime DESC.
     * @return страницу с новостями {@link Page < BlockResponseDto >}.
     */
    @Operation(
        summary = "InSr - 12 просмотр блокировок",
        description = "Данный эндпоинт предназначен для отображения всех блокировок/разблокировок пользователей",
        parameters = {
            @Parameter(
                name = "shortName",
                description = "Фильтр по части имени или названия организации (регистронезависимый)",
                example = "иван",
                in = ParameterIn.QUERY
            ),
            @Parameter(
                name = "dateFrom",
                description = "Фильтр от даты (YYYY-MM-DD)",
                example = "2024-02-15",
                in = ParameterIn.QUERY
            ),
            @Parameter(
                name = "dateTo",
                description = "Фильтр до даты (YYYY-MM-DD)",
                example = "2024-03-15",
                in = ParameterIn.QUERY
            )}
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Успешное получение блокировок"),
        @ApiResponse(responseCode = "400", description = "Некорректные данные запроса",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "404", description = "Блокировки не найдены",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))})
    })
    @ResponseStatus(HttpStatus.OK)
    @GetMapping
    Page<BlockResponseDto> getAllBlocks(
        @RequestParam BlockStatus blockStatus,
        @RequestParam(required = false) String shortName,
        @DateTimeFormat(iso = ISO.DATE)
        @RequestParam(required = false) LocalDate dateFrom,
        @DateTimeFormat(iso = ISO.DATE)
        @RequestParam(required = false) LocalDate dateTo,
        @ParameterObject
        @PageableDefault(
            sort = "operationDateTime",
            direction = Sort.Direction.DESC) Pageable pageable);

    @Operation(
        summary = "Тестовый эндпоинт для немедленного запуска публикации Outbox-событий в Kafka.",
        description = "API предназначено для теста и немедленного запуска "
                      + "публикации Outbox-событий в Kafka."
    )
    /*
      Тестовый эндпоинт для немедленного запуска публикации Outbox-событий в Kafka.
      <p>
      Вызывает метод {@link OutboxPublisher#publishOutboxEvents()},
      который извлекает необработанные события из Outbox-таблицы и отправляет их в Kafka.
      </p>

      @return HTTP-ответ со статусом 200 OK и сообщением "Outbox events published"
     */
    @PostMapping("/publish-outbox")
    ResponseEntity<String> publishNow();

    /**
     * InSr - 13: Добавление записи о блокировке
     */
    @Operation(
        summary = "InSr - 13 Добавление записи о блокировке",
        description = "Добавляет информацию о блокировке или разблокировке пользователя"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Блокировка успешно создана",
            content = @Content(schema = @Schema(implementation = BlockResponseCreatedDto.class))),
        @ApiResponse(responseCode = "400", description = "Некорректные данные запроса",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
        @ApiResponse(responseCode = "404", description = "Модератор или отзыв не найдены",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
        @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    @PostMapping("/block")
    @ResponseStatus(HttpStatus.CREATED)
    BlockResponseCreatedDto handleBlockOperation(
        @RequestBody @Validated BlockRequestDto blockRequestDto) throws JsonProcessingException;
}
