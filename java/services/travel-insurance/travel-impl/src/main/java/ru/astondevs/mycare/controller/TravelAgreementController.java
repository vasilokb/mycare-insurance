package ru.astondevs.mycare.controller;

import static net.logstash.logback.argument.StructuredArguments.keyValue;

import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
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
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ru.astondevs.mycare.dto.response.CreateAgreementResponse;
import ru.astondevs.mycare.dto.response.TravelAgreementByIdDto;
import ru.astondevs.mycare.model.entity.TravelAgreement;
import ru.astondevs.mycare.service.TravelAgreementService;

/**
 * Контроллер {@linkplain TravelAgreement} для договора страхования
 *
 * @author Nazar Darvesh
 */
@RestController
@RequiredArgsConstructor
@Validated
@RequestMapping("api/v1/travel-service")
@Tag(name = "TravelAgreementController", description = "Контроллер для управления договорами страхования")
@Slf4j
public class TravelAgreementController {

    /**
     * Сервис для работы с договорами
     */
    private final TravelAgreementService travelAgreementService;

    /**
     * TrSr 2 - Создание договора туристического страхования
     *
     * @param travelInsuranceId id заявки, для которой создается договор.
     * @return ResponseEntity со статусом ответа.
     */
    @PostMapping("/travel-agreement/{travelInsuranceId}")
    public ResponseEntity<CreateAgreementResponse> createTravelAgreement(
        @PathVariable UUID travelInsuranceId) {
        log.info("запрос на создание договора туристического страхования",
            keyValue("travelInsuranceId", travelInsuranceId));
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(travelAgreementService.create(travelInsuranceId));
    }

    /**
     * TrSr 6 - Создание договора страхования авиации
     *
     * @param travelInsuranceId id заявки, для которой создается договор.
     * @return ResponseEntity со статусом ответа.
     */
    @PostMapping("/aviation-agreement/{travelInsuranceId}")
    public ResponseEntity<CreateAgreementResponse> createAviationAgreement(
        @PathVariable UUID travelInsuranceId) {
        log.info("запрос на создание договора страхования авиации",
            keyValue("travelInsuranceId", travelInsuranceId));
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(travelAgreementService.create(travelInsuranceId));
    }

    /**
     * TrSr 11 - Получение списка полисов в travel-service по id пользователя (agreements)
     *
     * @param individualId id пользователя в travel-service.
     * @return список полисов по Id пользователя.
     */
    @GetMapping("/agreements")
    public List<TravelAgreementByIdDto> findAgreementById(
        @Parameter(description = "Id пользователя",
            example = "463df2c1-2869-4e0b-9b90-84911db39cfe")
        @RequestParam UUID individualId) {
        log.info("запрос на получение списка полисов в travel-service по id пользователя",
            keyValue("individualId", individualId));
        return travelAgreementService.findAgreementById(individualId);
    }
}
