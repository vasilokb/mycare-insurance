package ru.astondevs.mycare.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.astondevs.mycare.dto.request.commercial.CommercialInsuranceRenewRequestBody;
import ru.astondevs.mycare.dto.request.commercial.CommercialInsuranceRequestBody;
import ru.astondevs.mycare.model.entity.Property;
import ru.astondevs.mycare.model.entity.PropertyInsurance;
import ru.astondevs.mycare.service.PropertyInsuranceService;

/**
 * Контроллер для
 * {@linkplain PropertyInsurance страховок имущества предприятий (коммерческая недвижимость)} Данный
 * класс не используется, так как есть единая сущность {@link Property}
 *
 * @author Georgiy Panarin
 */
@Deprecated
@RestController
@RequiredArgsConstructor
@RequestMapping("api/v1/property-service/commercial")
@Tag(name = "CommercialInsuranceController",
    description = """
        Контроллер для управления страховками имущества предприятий (коммерческая недвижимость)
        """)
public class CommercialInsuranceController {

    /**
     * Сервис для работы со страховками недвижимости
     */
    private final PropertyInsuranceService service;

    /**
     * PrSr 4.2 Создает новый полис страхования имущества предприятий (коммерческая недвижимость)
     *
     * <p>Этот метод принимает запрос на оформление страхования имущества предприятий (коммерческая
     * недвижимость) с идентификатором организации, выполняет необходимые операции для создания
     * полиса и возвращает статус 201 Created при успешном завершении</p>
     *
     * @param request {@link CommercialInsuranceRequestBody} объект запроса, содержащий данные о
     *                предприятии (коммерческая недвижимость) и параметры страхования
     * @return {@link ResponseEntity} с HTTP статусом 201 Created, id сохраненного заявления
     */
    @PostMapping
    public ResponseEntity<UUID> create(
        @Valid @RequestBody CommercialInsuranceRequestBody request) {
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(service.createCommercialInsurance(request).getPropertyInsuranceId());
    }

    /**
     * PrSr 7.11.1 - Продление полиса по страхованию (Коммерческая недвижимость)
     *
     * @param request {@link CommercialInsuranceRenewRequestBody} объект запроса, содержащий данные
     *                о продлении страховки предприятия (коммерческая недвижимость) и параметры
     *                страхования.
     * @return {@link ResponseEntity} с HTTP статусом 201 Created, id сохраненного заявления.
     */
    @PostMapping("/renew")
    public ResponseEntity<UUID> savePropertyInsuranceRenew(
        @Valid @RequestBody CommercialInsuranceRenewRequestBody request) {
        return ResponseEntity.ok(service.savePropertyInsuranceRenew(request));
    }
}