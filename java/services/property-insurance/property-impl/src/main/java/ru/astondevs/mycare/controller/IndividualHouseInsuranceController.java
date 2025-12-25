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
import ru.astondevs.mycare.dto.PropertyInsuranceSaveDto;
import ru.astondevs.mycare.dto.request.house.IndividualHouseInsuranceRequestBody;
import ru.astondevs.mycare.model.entity.Property;
import ru.astondevs.mycare.model.entity.PropertyInsurance;
import ru.astondevs.mycare.service.PropertyInsuranceService;

/**
 * Контроллер для {@linkplain PropertyInsurance страховок недвижимости (Дома)}
 * Данный класс не используется, так как есть единая сущность {@link Property}
 *
 * @author Georgiy Panarin
 */
@Deprecated
@RestController
@RequiredArgsConstructor
@RequestMapping("api/v1/property-service/indihouse")
@Tag(name = "IndividualHouseInsuranceController",
    description = "Контроллер для управления страховками недвижимости (Дома)")
public class IndividualHouseInsuranceController {

    /**
     * Сервис для работы со страховками недвижимости
     */
    private final PropertyInsuranceService service;

    /**
     * PrSr 2.0 Создает новый полис страхования имущества (Дом)
     *
     * <p>Этот метод принимает запрос на оформление страхования дома и идентификатор
     * пользователя, выполняет необходимые операции для создания полиса и возвращает статус 201
     * Created при успешном завершении</p>
     *
     * @param request объект запроса, содержащий данные о доме и параметры страхования
     * @return {@link ResponseEntity} с HTTP статусом 201 Created
     */
    @PostMapping
    public ResponseEntity<String> create(
        @Valid @RequestBody IndividualHouseInsuranceRequestBody request) {
        service.createIndividualHouseInsurance(request);
        return ResponseEntity.status(HttpStatus.CREATED).body("Запрос успешен.");
    }


    /**
     * PrSr-2.2 Продление полиса по страхованию имущества (Дом)
     *
     * @param insuranceSaveDto {@link PropertyInsuranceSaveDto} данные для сохранения заявления на
     *                         страхование
     * @return id сохраненного заявления
     */
    @PostMapping("/renew")
    public ResponseEntity<UUID> savePropertyInsuranceRenew(
        @Valid @RequestBody PropertyInsuranceSaveDto insuranceSaveDto) {
        return ResponseEntity.ok(service.savePropertyInsuranceRenew(insuranceSaveDto));
    }
}