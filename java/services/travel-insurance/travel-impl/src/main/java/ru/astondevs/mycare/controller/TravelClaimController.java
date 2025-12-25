package ru.astondevs.mycare.controller;

import static net.logstash.logback.argument.StructuredArguments.keyValue;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import ru.astondevs.mycare.dto.request.TravelClaimRejectStatusDto;
import ru.astondevs.mycare.dto.request.TravelClaimRequest;
import ru.astondevs.mycare.dto.request.TravelClaimUpdateStatusDto;
import ru.astondevs.mycare.dto.response.CreateClaimResponse;
import ru.astondevs.mycare.dto.response.TravelClaimResponseDto;
import ru.astondevs.mycare.model.entity.TravelClaim;
import ru.astondevs.mycare.service.TravelClaimService;
import ru.astondevs.mycare.starterexceptionhandler.handler.ErrorResponse;

import java.util.UUID;

/**
 * Контроллер {@linkplain TravelClaim} для заявления на страховую выплату
 *
 * @author Nazar Darvesh
 */
@RestController
@RequiredArgsConstructor
@Validated
@RequestMapping("api/v1/travel-service")
@Tag(name = "TravelClaimController", description = "Контроллер для заявлений на страховую выплату")
@Slf4j
public class TravelClaimController {

    /**
     * Сервис для работы с заявлениями
     */
    private final TravelClaimService travelClaimService;

    /**
     * TrSr 3 - Отправить заявление на получение страховой выплаты (Путешествия)
     *
     * @param travelClaimRequest данные заявления на страховую выплату
     * @return ResponseEntity со статусом ответа
     */
    @PostMapping("/claims/submit-travel-health")
    public ResponseEntity<CreateClaimResponse> createTravelClaim(
        @Valid @RequestBody TravelClaimRequest travelClaimRequest
    ) {
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(travelClaimService.create(travelClaimRequest));
    }

    /***
     * TODO на данный момент он не нужен, в дальнейшем будет аналогом для эндпоинта
     * TODO по отклонению заявки на страховую выплату
     *
     * TrSr 8 - Рассмотрение заявки по страховому случаю сотрудником (путешествия)
     *
     * @param travelClaimId id заявления
     * @param travelClaimUpdateStatusDto данные заявки
     */
    @PatchMapping("/claims/{travelClaimId}/review")
    @ResponseStatus(HttpStatus.OK)
    public void updateClaimStatus(
        @Parameter(description = "id заявки",
            example = "789e4567-e89b-12d3-a456-426614174000")
        @PathVariable UUID travelClaimId,
        @RequestBody TravelClaimUpdateStatusDto travelClaimUpdateStatusDto) {
        travelClaimService.updateClaimStatus(travelClaimId, travelClaimUpdateStatusDto);
    }

    /***
     * Одобрение заявки на выплату страхового возмещения
     *
     * @param travelClaimId id заявления
     */
    @Operation(
        summary = "ДОКУМЕНТАЦИЯ ЕЩЁ НЕ ОДОБРЕНА Одобрение заявки на выплату страхового возмещения",
        description = "Одобрение сотрудником СК заявки на выплату страхового возмещения"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description =
            "Заявка рассмотрена. Запись успешно обновлена в базе данных"),
        @ApiResponse(responseCode = "500", description =
            "Внутренняя ошибка сервера. Возникла проблема при обработке запроса на сервере",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))})
    })
    @PatchMapping("/claims/{travelClaimId}/approve")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void approveClaimStatus(
        @Parameter(description = "id заявки",
            example = "789e4567-e89b-12d3-a456-426614174000")
        @PathVariable UUID travelClaimId) {
        travelClaimService.approveClaimStatus(travelClaimId);
    }


    /***
     * Отклонение заявки на выплату страхового возмещения
     *
     * @param travelClaimId id заявления
     * @param claimRejectStatusDto дто с сообщением причиной отказа
     */
    @Operation(
        summary = "ДОКУМЕНТАЦИЯ ЕЩЁ НЕ ОДОБРЕНА Отклонение заявки на выплату страхового возмещения",
        description = "Отклонение сотрудником СК заявки на выплату страхового возмещения"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description =
            "Заявка отклонена. Запись успешно обновлена в базе данных"),
        @ApiResponse(responseCode = "400", description =
            "Некорректные данные. Запрос не может быть обработан из-за ошибок в предоставленных данных",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "500", description =
            "Внутренняя ошибка сервера. Возникла проблема при обработке запроса на сервере",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))})
    })
    @PatchMapping("/claims/{travelClaimId}/reject")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void approveClaimStatus(
        @Parameter(description = "id заявки",
            example = "789e4567-e89b-12d3-a456-426614174000")
        @PathVariable UUID travelClaimId,
        @Valid @RequestBody TravelClaimRejectStatusDto claimRejectStatusDto) {
        travelClaimService.rejectClaimStatus(travelClaimId, claimRejectStatusDto);
    }

    /**
     * TrSr 15 - Получение списка заявок на получение выплаты в travel-service по id пользователя с
     * автоматической пагинацией и сортировкой Параметры по умолчанию: Пагинация начало с первой
     * страницы №0. Количество заявок на странице 5. Сортировка по дате подачи заявки, начиная с
     * самой ранней.
     *
     * @return список заявлений по id пользователя
     */

    @Operation(
        summary = "TrSr 15 - Получение списка заявок на получение выплаты в travel-service по id пользователя",
        description = "список заявлений по id пользователя "

    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Успешное получение списка заявок"),
        @ApiResponse(responseCode = "400", description = "Некорректные данные запроса",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "404", description = "заявки не найдены",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))})
    })
    @ResponseStatus(HttpStatus.OK)
    @GetMapping("/claims")
    public Page<TravelClaimResponseDto> getAllClaimsById(
        @Parameter(description = "Id пользователя",
            example = "3fa85f64-5717-4562-b3fc-2c963f74afb8")
        @RequestParam UUID individualId,
        @ParameterObject
        @PageableDefault(
            size = 5,
            sort = "dateOfClaim",
            direction = Direction.ASC
        )
        Pageable pageable) {
        log.info("Получение списка заявок на получение выплаты в travel-service по id пользователя с "
                 + "автоматической пагинацией и сортировкой",
            keyValue("individualId", individualId),
            keyValue("pageable", pageable));
        return travelClaimService.getAllClaimsById(individualId, pageable);
    }


    /**
     * TrSr 15 - Получение списка заявок на получение выплаты в travel-service по id пользователя.
     *
     * @return список заявлений по id пользователя
     */

    @Operation(
        summary = "Получение всех заявок пользователя",
        description = "Возвращает список всех заявок, связанных с указанным пользователем."
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Список всех заявок пользователя успешно получен",
            content = {@Content(schema = @Schema(implementation = TravelClaimResponseDto.class),
                mediaType = "application/json")}),
        @ApiResponse(responseCode = "204", description = "Нет содержимого для отображения",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "400", description = "Некорректные данные",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "401", description = "Требуется авторизация",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "404", description = "Пользователь не найден",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "503", description = "Сервис временно недоступен",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}
        )
    })
    @ResponseStatus(HttpStatus.OK)
    @GetMapping("/claims/{individualId}")
    public List<TravelClaimResponseDto> getAllClaimsById(
        @Parameter(
            description = "UUID пользователя, для которого нужно получить заявки",
            example = "3fa85f64-5717-4562-b3fc-2c963f74afb8"
        )
        @PathVariable UUID individualId
    ) {
        log.info("запрос на получение списка заявок на получение выплаты в travel-service по id пользователя",
            keyValue("individualId", individualId));
        return travelClaimService.getAllClaimsById(individualId);
    }
}
