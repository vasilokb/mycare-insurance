package ru.astondevs.mycare.controller

import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.Parameter
import io.swagger.v3.oas.annotations.media.Content
import io.swagger.v3.oas.annotations.media.Schema
import io.swagger.v3.oas.annotations.responses.ApiResponse
import io.swagger.v3.oas.annotations.responses.ApiResponses
import io.swagger.v3.oas.annotations.tags.Tag
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.validation.annotation.Validated
import org.springframework.web.bind.annotation.*
import ru.astondevs.mycare.dto.request.ConsiderationOfTheInsuranceEventRequestDto
import ru.astondevs.mycare.dto.request.InsuranceClaimRequest
import ru.astondevs.mycare.dto.response.ClaimDetailsResponseDTO
import ru.astondevs.mycare.dto.response.ConsiderationOfTheInsuranceEventResponseDto
import ru.astondevs.mycare.dto.response.InsuranceClaimResponse
import ru.astondevs.mycare.service.InsuranceClaimService
import ru.astondevs.mycare.starterexceptionhandler.handler.ErrorResponse
import ru.astondevs.mycare.model.entity.InsuranceClaim
import java.util.UUID

/**
 * Контроллер для [InsuranceClaim]
 *
 * @author Pavel Zhykhar
 */
@RestController
@Validated
@RequestMapping("/api/v1/property-service/claims")
@Tag(
    name = "InsuranceClaimController",
    description = "Контроллер для управления заявлениями на получение страховой выплаты"
)
class InsuranceClaimController(private val insuranceClaimService: InsuranceClaimService) {

    /**
     * PrSr 3 Создает новое страховое заявление на основании данных из запроса.
     *
     * @param request Объект [InsuranceClaimRequest],содержащий данные для создания заявления
     * @return [ResponseEntity] со статусом `201 Created` при успешном создании
     */
    @PostMapping("/submit-house-apartment")
    fun createInsuranceClaim(
        @RequestBody request: @Valid InsuranceClaimRequest
    ): UUID = insuranceClaimService.create(request).claimId!!


    /**
     * PrSr 5 Получает все заявления на страховую выплату по id физического лица
     *
     * @param individualId id физического лица в формате UUID
     * @return список заявлений на страховую выплату
     */
    @GetMapping("/view/{individualId}")
    fun getClaimsByIndividualById(
        @PathVariable individualId: UUID
    ): List<InsuranceClaimResponse> = insuranceClaimService.getClaimsByIndividualId(
        individualId
    )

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
    @ApiResponses(
        value = [ApiResponse(
            responseCode = "200",
            description = "Успешное получение информации по заявке"
        ), ApiResponse(
            responseCode = "400",
            description = "Некорректные данные запроса",
            content = [Content(schema = Schema(implementation = ErrorResponse::class))]
        ), ApiResponse(
            responseCode = "404",
            description = "Заявления по указанному идентификатору не найдены.",
            content = [Content(schema = Schema(implementation = ErrorResponse::class))]
        ), ApiResponse(
            responseCode = "500",
            description = "Внутренняя ошибка сервера.",
            content = [Content(schema = Schema(implementation = ErrorResponse::class))]
        )]
    )
    @GetMapping("/{claimId}")
    @ResponseStatus(
        HttpStatus.OK
    )
    fun getClaimDetails(
        @Parameter(
            description = "id заявки",
            example = "123e4567-e89b-12d3-a456-426614174430"
        ) @PathVariable claimId: UUID
    ): ClaimDetailsResponseDTO = insuranceClaimService.getClaimDetails(claimId)

    /**
     * PrSr 7.12 Обработка заявки на страховую выплату для коммерческой недвижимости
     *
     * @param request данные для создания заявления [InsuranceClaimRequest]
     * @return [ResponseEntity] с кодом статуса `201 Created` при успешном создании
     */
    @PostMapping("/submit-commercial-property")
    fun createCommercialProperty(
        @RequestBody request: @Valid InsuranceClaimRequest
    ): UUID = insuranceClaimService.create(request).claimId!!



    /**
     * PrSr 4 - (Ф/л) Рассмотрение страхового случая сотрудником компании
     *
     * @param claimId             id заявки на выплату в формате UUID
     * @param propertyAgreementId id в формате UUID
     * @return Статус APPROVED или REJECTED с описание причины отказа
     */
    @Operation(
        summary = "PrSr 4 - (Ф/л) Рассмотрение страхового случая сотрудником компании",
        description = ("Рассмотрение сотрудником СК заявки на выплату страхового возмещения в"
                + " отношении квартиры")
    )
    @ApiResponses(
        value = [ApiResponse(
            responseCode = "201", description = "Заявка рассмотрена. Запись успешно "
                    + "обновлена в базе данных"
        ), ApiResponse(
            responseCode = "400",
            description = ("Некорректные данные."
                    + " Запрос не может быть обработан из-за ошибок"
                    + " в предоставленных данных"),
            content = [Content(schema = Schema(implementation = ErrorResponse::class))]
        ), ApiResponse(
            responseCode = "404",
            description = "Заявления по указанному"
                    + " идентификатору не найдены.",
            content = [Content(schema = Schema(implementation = ErrorResponse::class))]
        ), ApiResponse(
            responseCode = "500",
            description = "Внутренняя ошибка сервера.",
            content = [Content(schema = Schema(implementation = ErrorResponse::class))]
        )]
    )
    @PutMapping("{propertyAgreementId}/claim/{claimId}")
    @ResponseStatus(
        HttpStatus.CREATED
    )
    fun reviewClaim(
        @PathVariable propertyAgreementId: UUID,
        @PathVariable claimId: UUID,
        @RequestBody requestDto: @Valid ConsiderationOfTheInsuranceEventRequestDto
    ): ConsiderationOfTheInsuranceEventResponseDto = insuranceClaimService.reviewClaim(
            propertyAgreementId, claimId, requestDto
        )

}
