package ru.astondevs.mycare.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import ru.astondevs.mycare.dto.request.ConsiderationOfTheInsuranceEventRequestDto;
import ru.astondevs.mycare.dto.request.InsuranceClaimRequest;
import ru.astondevs.mycare.dto.response.ClaimDetailsResponseDTO;
import ru.astondevs.mycare.dto.response.ConsiderationOfTheInsuranceEventResponseDto;
import ru.astondevs.mycare.dto.response.InsuranceClaimResponse;
import ru.astondevs.mycare.model.entity.InsuranceClaim;
import ru.astondevs.mycare.model.enums.InsuranceStatus;
import ru.astondevs.mycare.service.impl.InsuranceClaimServiceImpl;
import ru.astondevs.mycare.starterexceptionhandler.handler.ErrorResponse;

/**
 * Контроллер для {@linkplain InsuranceClaim}
 *
 * @author Pavel Zhykhar
 */
@RestController
@RequiredArgsConstructor
@Validated
@RequestMapping("/api/v1/property-service/claims")
@Tag(name = "InsuranceClaimController",
    description = "Контроллер для управления заявлениями на получение страховой выплаты")
public class InsuranceClaimController {

    /**
     * Сервис для работы с полисами
     */
    private final InsuranceClaimServiceImpl insuranceClaimService;

    /**
     * PrSr 3 Создает новое страховое заявление на основании данных из запроса.
     *
     * @param request Объект {@link InsuranceClaimRequest},содержащий данные для создания заявления
     * @return {@link ResponseEntity} со статусом {@code 201 Created} при успешном создании
     */
    @PostMapping("/submit-house-apartment")
    public ResponseEntity<UUID> createInsuranceClaim(
        @Valid @RequestBody InsuranceClaimRequest request) {

        return ResponseEntity.ok(insuranceClaimService.create(request).getClaimId());
    }

    /**
     * PrSr 5 Получает все заявления на страховую выплату по id физического лица
     *
     * @param individualId id физического лица в формате UUID
     * @return список заявлений на страховую выплату
     */
    @GetMapping("/view/{individualId}")
    public ResponseEntity<List<InsuranceClaimResponse>> getClaimsByIndividualById(
        @PathVariable UUID individualId) {
        List<InsuranceClaimResponse> claims = insuranceClaimService.getClaimsByIndividualId(
            individualId);
        return ResponseEntity.ok(claims);
    }

    /**
     * EP-7.5 Получение списка заявок на получение выплаты с возможной фильтрацией для отображения
     * заявок
     *
     * @param status статус заявки
     * @return список заявок на страховую выплату
     */
    @GetMapping("/filter/{status}")
    public ResponseEntity<List<InsuranceClaimResponse>> findClaimsByFilters(
        @PathVariable InsuranceStatus status,
        @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) @RequestParam(required = false) LocalDate dateFrom,
        @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) @RequestParam(required = false) LocalDate dateTo,
        @ParameterObject @PageableDefault(
            sort = "dateOfClaim", direction = Sort.Direction.DESC) Pageable pageable) {
        List<InsuranceClaimResponse> claims = insuranceClaimService.findByFilters(
            status, dateFrom, dateTo, pageable);
        return ResponseEntity.ok(claims);
    }

    /**
     * Получает подробную информацию по заявлению на страховую выплату по недвижимости claimId
     *
     * @param claimId id заявки на выплату в формате UUID
     * @return подробная информация по заявлению со списком прилагающихся документов
     */
    @Operation(
        summary = "PrSr 8.2 и PrSr 3.2 - Получения подробной информации по заявке на страховую выплату по недвижимости",
        description = "Позволяет получить подробную информацию о заявке на страховую выплату по недвижимости"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Успешное получение информации по заявке"),
        @ApiResponse(responseCode = "400", description = "Некорректные данные запроса",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "404", description = "Заявления по указанному идентификатору не найдены.",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера.",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))})
    })

    @GetMapping("/{claimId}")
    @ResponseStatus(HttpStatus.OK)
    public ClaimDetailsResponseDTO getClaimDetails(
        @Parameter(description = "id заявки",
            example = "123e4567-e89b-12d3-a456-426614174430")
        @PathVariable UUID claimId) {
        return insuranceClaimService.getClaimDetails(claimId);
    }

    /**
     * PrSr 7.12 Обработка заявки на страховую выплату для коммерческой недвижимости
     *
     * @param request данные для создания заявления {@link InsuranceClaimRequest}
     * @return {@link ResponseEntity} с кодом статуса {@code 201 Created} при успешном создании
     */
    @PostMapping("/submit-commercial-property")
    public ResponseEntity<UUID> createCommercialProperty(
        @Valid @RequestBody InsuranceClaimRequest request) {

        return ResponseEntity.ok(insuranceClaimService.create(request).getClaimId());
    }


    /**
     * PrSr 4 - (Ф/л) Рассмотрение страхового случая сотрудником компании
     *
     * @param claimId             id заявки на выплату в формате UUID
     * @param propertyAgreementId id в формате UUID
     * @return Статус APPROVED или REJECTED с описание причины отказа
     */
    @Operation(
        summary = "PrSr 4 - (Ф/л) Рассмотрение страхового случая сотрудником компании",
        description = """
            Рассмотрение сотрудником СК заявки на выплату страхового возмещения в"
            отношении квартиры
            """
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201",
            description = "Заявка рассмотрена. Запись успешно обновлена в базе данных"),
        @ApiResponse(responseCode = "400",
            description = """
                Некорректные данные. Запрос не может быть обработан из-за ошибок в предоставленных данных
                """,
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "404",
            description = "Заявления по указанному идентификатору не найдены.",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера.",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))})
    })
    @PutMapping("{propertyAgreementId}/claim/{claimId}")
    @ResponseStatus(HttpStatus.CREATED)
    public ConsiderationOfTheInsuranceEventResponseDto reviewClaim(
        @PathVariable UUID propertyAgreementId,
        @PathVariable UUID claimId,
        @RequestBody @Valid ConsiderationOfTheInsuranceEventRequestDto requestDto) {

        return insuranceClaimService.reviewClaim(
            propertyAgreementId, claimId, requestDto);
    }
}
