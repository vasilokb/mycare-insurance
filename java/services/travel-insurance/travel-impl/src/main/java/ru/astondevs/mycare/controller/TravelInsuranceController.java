package ru.astondevs.mycare.controller;

import static net.logstash.logback.argument.StructuredArguments.keyValue;

import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import ru.astondevs.mycare.dto.request.AviationInsuranceRequest;
import ru.astondevs.mycare.dto.request.TravelInsuranceRequest;
import ru.astondevs.mycare.dto.request.TravelInsuranceToRenewDto;
import ru.astondevs.mycare.dto.response.InsuranceResponse;
import ru.astondevs.mycare.dto.response.InsuranceByIndividualIdResponse;
import ru.astondevs.mycare.model.entity.TravelInsurance;
import ru.astondevs.mycare.service.TravelInsuranceService;

/**
 * Контроллер {@linkplain TravelInsurance заявлений на страхование}
 *
 * @author Nazar Darvesh
 */
@RestController
@RequiredArgsConstructor
@Validated
@RequestMapping("api/v1/travel-service")
@Tag(name = "TravelInsuranceController", description = "Контроллер для управления заявлениями на страхование")
@Slf4j
public class TravelInsuranceController {

    /**
     * Сервис для работы с заявками на страховку путешественников
     */
    private final TravelInsuranceService travelInsuranceService;

    /**
     * TrSr 1 - Отправка заявки на оформление туристической страховки
     *
     * @param travelInsuranceRequest DTO заявки, хранящий в себе информацию о пакете опций,
     *                               программе страхования и заявке на страхование.
     * @return ResponseEntity со статусом ответа.
     */
    @PostMapping("/travel-insurance")
    public ResponseEntity<InsuranceResponse> createTravelInsurance(
        @Valid @RequestBody TravelInsuranceRequest travelInsuranceRequest
    ) {
        log.info("Отправка заявки на оформление туристической страховки",
            keyValue("travelInsuranceRequest", travelInsuranceRequest));
        return ResponseEntity.status(HttpStatus.CREATED).body(travelInsuranceService.create(travelInsuranceRequest));
    }

    /**
     * TrSr 4 - Получение списка заявок на страхование путешествия по id пользователя
     *
     * @param individualId id пользователя.
     * @return ResponseEntity - список заявок со статусом ответа
     */
    @GetMapping("/insurance/{individualId}")
    public ResponseEntity<List<InsuranceByIndividualIdResponse>> getInsuranceByIndividualId(
        @PathVariable UUID individualId
    ) {
        log.info("Получение списка заявок на страхование путешествия по id пользователя",
            keyValue("individualId", individualId));
        return ResponseEntity.ok(travelInsuranceService.getInsuranceByIndividualId(individualId));
    }

    /**
     * TrSr 5 - Отправка заявки на оформление страхования авиации
     *
     * @param aviationInsuranceRequest DTO заявки, хранящий в себе информацию о самолете, программе
     *                                 страхования, людях на борту и заявке на страхование.
     * @return ResponseEntity со статусом ответа.
     */
    @PostMapping("/aviation-insurance")
    public ResponseEntity<InsuranceResponse> createTravelInsurance(
        @Valid @RequestBody AviationInsuranceRequest aviationInsuranceRequest
    ) {
        log.info("Отправка заявки на оформление страхования авиации",
            keyValue("aviationInsuranceRequest", aviationInsuranceRequest));
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(travelInsuranceService.create(aviationInsuranceRequest));
    }

    /**
     * TrSr 10 - Продление договора страхования.
     * Будет создаваться новая заявка на основании существующего договора.
     *
     * @param travelAgreementId id заявки, для которой создается договор.
     * @return ResponseEntity со статусом ответа.
     */
    @PostMapping("/travel-insurance/{travelAgreementId}/renew")
    @ResponseStatus(HttpStatus.CREATED)
    public InsuranceResponse createAviationAgreement(
            @Parameter(description = "id заявления",
                    example = "789e4567-e89b-12d3-a456-426614174000")
            @PathVariable UUID travelAgreementId,
            @Valid @RequestBody TravelInsuranceToRenewDto travelInsuranceToRenewDto) {
        log.info("Продление договора страхования",
            keyValue("travelAgreementId", travelAgreementId),
            keyValue("travelInsuranceToRenewDto", travelInsuranceToRenewDto));
        return travelInsuranceService.renew(travelAgreementId, travelInsuranceToRenewDto);
    }
}
