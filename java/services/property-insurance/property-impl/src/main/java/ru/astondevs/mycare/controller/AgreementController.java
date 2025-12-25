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
import java.util.concurrent.CompletableFuture;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.astondevs.mycare.dto.AgreementDto;
import ru.astondevs.mycare.dto.request.AgreementRequestBody;
import ru.astondevs.mycare.dto.request.InsuranceClaimReviewRequestDto;
import ru.astondevs.mycare.dto.response.AgreementResponseBody;
import ru.astondevs.mycare.dto.response.InsuranceClaimReviewResponseDto;
import ru.astondevs.mycare.dto.response.listOfPoliciesOfAnIndividualDto.PropertyAgreementResponseDto;
import ru.astondevs.mycare.model.entity.Agreement;
import ru.astondevs.mycare.service.AgreementService;
import ru.astondevs.mycare.service.impl.InsuranceClaimServiceImpl;
import ru.astondevs.mycare.starterexceptionhandler.handler.ErrorResponse;

/**
 * Контроллер для {@linkplain Agreement полисов}
 *
 * @author Filipp Stavcev
 */
@RestController
@RequiredArgsConstructor
@Validated
@RequestMapping("/api/v1/property-service")
@Tag(name = "AgreementController", description = "Контроллер для управления полисами страхования")
public class AgreementController {

    /**
     * Сервис для работы с полисами
     */
    private final AgreementService agreementService;
    private final InsuranceClaimServiceImpl claimService;

    /**
     * Получает подробную информацию о полисе по id
     *
     * @param agreementId id полиса
     * @return {@link CompletableFuture} с {@link ResponseEntity}
     */
    @GetMapping("/agreements/{agreementId}")
    public ResponseEntity<AgreementDto> getAgreementById(
        @PathVariable @Parameter(description = "id полиса") UUID agreementId) {
        return ResponseEntity.ok(agreementService.getAgreementById(agreementId));
    }

    /**
     * Создаёт договора страхования
     *
     * @param requestBody {@link AgreementRequestBody} объект запроса, содержащий id заявления
     * @return {@link ResponseEntity} содержащий {@link AgreementResponseBody} с id созданного
     * договора и сообщение, которое отображается пользователю после успешного отправления
     * заявления.
     */
    @PostMapping("/propertyagreement")
    public ResponseEntity<AgreementResponseBody> createAgreement(
        @Valid @RequestBody AgreementRequestBody requestBody
    ) {
        return ResponseEntity.ok(
            new AgreementResponseBody(
                agreementService.createAgreement(requestBody).getPropertyAgreementId(),
                "Договор успешно создан"));
    }


    @Operation(
        summary = "PrSr 10 Получение списка полисов по id пользователя (agreement)",
        description = "API предназначено получение списка полисов по id пользователя"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Успешный ответ"),
        @ApiResponse(responseCode = "401", description = "Требуется авторизация",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "404",
            description = "Страховые полисы для пользователя не найдены",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),

    })

    @GetMapping("/agreement/{individualId}")
    public List<PropertyAgreementResponseDto> getAgreementByIndividualId(
        @PathVariable UUID individualId
    ) {
        return agreementService.getPropertyAgreement(individualId);
    }

    @Operation(
        summary = "PrSr 9.1 - Рассмотрение страхового случая сотрудником компании (здание)",
        description = """
            Рассмотрение сотрудником СК заявки на выплату страхового возмещения в
            отношении здания. После подтверждения специалистом СК создается счет
            по страховой выплате.
            """
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Заявка одобрена"),
        @ApiResponse(responseCode = "400", description = "Некорректный запрос",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),

    })
    @PatchMapping("/agreements/{propertyAgreementId}/claims/{claimId}")
    public InsuranceClaimReviewResponseDto reviewInsuranceClaim(
        @PathVariable UUID propertyAgreementId,
        @PathVariable UUID claimId,
        @Valid @RequestBody InsuranceClaimReviewRequestDto insuranceClaimReviewRequestDto) {
        return claimService.reviewInsuranceClaim(propertyAgreementId, claimId,
            insuranceClaimReviewRequestDto);
    }
}


