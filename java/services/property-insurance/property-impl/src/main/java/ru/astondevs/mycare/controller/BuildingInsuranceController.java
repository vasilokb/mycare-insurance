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
import ru.astondevs.mycare.dto.request.building.BuildingInsuranceRenewRequestBody;
import ru.astondevs.mycare.dto.request.building.BuildingInsuranceRequestBody;
import ru.astondevs.mycare.model.entity.Property;
import ru.astondevs.mycare.model.entity.PropertyInsurance;
import ru.astondevs.mycare.service.PropertyInsuranceService;

/**
 * Контроллер для {@linkplain PropertyInsurance страховок имущества предприятий (здание)} Данный
 * класс не используется, так как есть единая сущность {@link Property}
 *
 * @author Georgiy Panarin
 */
@Deprecated
@RestController
@RequiredArgsConstructor
@RequestMapping("api/v1/property-service/building")
@Tag(name = "BuildingInsuranceController",
    description = "Контроллер для управления страховками имущества предприятий (здание)")
public class BuildingInsuranceController {

    /**
     * Сервис для работы со страховками недвижимости
     */
    private final PropertyInsuranceService service;

    /**
     * PrSr 4.1 Создает новый полис страхования имущества предприятий (здание)
     *
     * <p>Этот метод принимает запрос на оформление страхования имущества предприятий (здание) с
     * идентификатором организации, выполняет необходимые операции для создания полиса и возвращает
     * статус 201 Created при успешном завершении</p>
     *
     * @param request объект запроса, содержащий данные о предприятии (здание) и параметры
     *                страхования
     * @return {@link ResponseEntity} с HTTP статусом 201 Created
     */
    @PostMapping
    public ResponseEntity<UUID> create(
        @Valid @RequestBody BuildingInsuranceRequestBody request) {
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(service.createBuildingInsurance(request).getPropertyInsuranceId());
    }

    /**
     * PrSr 7.11.2 - Продление полиса по страхованию имущества предприятий (здание)
     *
     * @param request {@link BuildingInsuranceRenewRequestBody} объект запроса, содержащий данные о
     *                продлении страховки предприятия (здание) и параметры страхования.
     * @return {@link ResponseEntity} с HTTP статусом 201 Created, id сохраненного заявления.
     */
    @PostMapping("/renew")
    public ResponseEntity<UUID> savePropertyInsuranceRenew(
        @Valid @RequestBody BuildingInsuranceRenewRequestBody request) {
        return ResponseEntity.ok(service.savePropertyInsuranceRenew(request));
    }
}