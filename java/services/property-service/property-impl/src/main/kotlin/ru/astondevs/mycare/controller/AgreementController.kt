package ru.astondevs.mycare.controller

import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.Parameter
import io.swagger.v3.oas.annotations.media.Content
import io.swagger.v3.oas.annotations.media.Schema
import io.swagger.v3.oas.annotations.responses.ApiResponse
import io.swagger.v3.oas.annotations.responses.ApiResponses
import io.swagger.v3.oas.annotations.tags.Tag
import jakarta.validation.Valid
import org.springframework.http.ResponseEntity
import org.springframework.validation.annotation.Validated
import org.springframework.web.bind.annotation.*
import ru.astondevs.mycare.dto.AgreementDto
import ru.astondevs.mycare.dto.request.AgreementRequestBody
import ru.astondevs.mycare.dto.request.InsuranceClaimReviewRequestDto
import ru.astondevs.mycare.dto.response.AgreementResponseBody
import ru.astondevs.mycare.dto.response.InsuranceClaimReviewResponseDto
import ru.astondevs.mycare.dto.response.listOfPoliciesOfAnIndividualDto.PropertyAgreementResponseDto
import ru.astondevs.mycare.service.AgreementService
import ru.astondevs.mycare.service.InsuranceClaimService
import ru.astondevs.mycare.starterexceptionhandler.handler.ErrorResponse
import ru.astondevs.mycare.model.entity.Agreement
import java.util.UUID
import java.util.concurrent.CompletableFuture

/**
 * Контроллер для [полисов][Agreement]
 *
 * @author Filipp Stavcev
 */
@RestController
@Validated
@RequestMapping("/api/v1/property-service")
@Tag(name = "AgreementController", description = "Контроллер для управления полисами страхования")
class AgreementController(
    private val agreementService: AgreementService,
    private val claimService: InsuranceClaimService
) {


    /**
     * Получает подробную информацию о полисе по id
     *
     * @param agreementId id полиса
     * @return [CompletableFuture] с [ResponseEntity]
     */
    @GetMapping("/agreements/{agreementId}")
    fun getAgreementById(
        @PathVariable @Parameter(description = "id полиса") agreementId: UUID
    ): AgreementDto = agreementService.getAgreementById(agreementId)

    /**
     * Создаёт договора страхования
     *
     * @param requestBody [AgreementRequestBody] объект запроса, содержащий id заявления
     * @return [ResponseEntity] содержащий [AgreementResponseBody] с id созданного
     * договора и сообщение, которое отображается пользователю после успешного отправления
     * заявления.
     */
    @PostMapping("/propertyagreement")
    fun createAgreement(
        @RequestBody requestBody: @Valid AgreementRequestBody
    ): AgreementResponseBody =
        AgreementResponseBody(
            agreementService.createAgreement(requestBody).propertyAgreementId,
            "Договор успешно создан"
        )


    @Operation(
        summary = "PrSr 10 Получение списка полисов по id пользователя (agreement)",
        description = "API предназначено получение списка полисов по id пользователя"
    )
    @ApiResponses(
        value = [ApiResponse(
            responseCode = "200",
            description = "Успешный ответ"
        ), ApiResponse(
            responseCode = "401",
            description = "Требуется авторизация",
            content = [Content(schema = Schema(implementation = ErrorResponse::class))]
        ), ApiResponse(
            responseCode = "404",
            description = "Страховые полисы для пользователя не найдены",
            content = [Content(schema = Schema(implementation = ErrorResponse::class))]
        ), ApiResponse(
            responseCode = "500",
            description = "Внутренняя ошибка сервера",
            content = [Content(schema = Schema(implementation = ErrorResponse::class))]
        )]
    )
    @GetMapping("/agreement/{individualId}")
    fun getAgreementByIndividualId(
        @PathVariable individualId: UUID
    ): List<PropertyAgreementResponseDto> {
        return agreementService.getPropertyAgreement(individualId)
    }

    @Operation(
        summary = "PrSr 9.1 - Рассмотрение страхового случая сотрудником компании (здание)",
        description = ("Рассмотрение сотрудником СК заявки на выплату страхового возмещения в "
                + "отношении здания. После подтверждения специалистом СК создается счет "
                + "по страховой выплате.")
    )
    @ApiResponses(
        value = [ApiResponse(
            responseCode = "200",
            description = "Заявка одобрена"
        ), ApiResponse(
            responseCode = "400",
            description = "Некорректный запрос",
            content = [Content(schema = Schema(implementation = ErrorResponse::class))]
        ), ApiResponse(
            responseCode = "500",
            description = "Внутренняя ошибка сервера",
            content = [Content(schema = Schema(implementation = ErrorResponse::class))]
        )]
    )
    @PatchMapping("/agreements/{propertyAgreementId}/claims/{claimId}")
    fun reviewInsuranceClaim(
        @PathVariable propertyAgreementId: UUID,
        @PathVariable claimId: UUID,
        @RequestBody insuranceClaimReviewRequestDto: @Valid InsuranceClaimReviewRequestDto
    ): InsuranceClaimReviewResponseDto {
        return claimService.reviewInsuranceClaim(
            propertyAgreementId, claimId,
            insuranceClaimReviewRequestDto
        )
    }
}


