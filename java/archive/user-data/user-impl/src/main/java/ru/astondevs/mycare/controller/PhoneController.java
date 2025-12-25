package ru.astondevs.mycare.controller;

import jakarta.validation.Valid;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import ru.astondevs.mycare.PhoneControllerAPI;
import ru.astondevs.mycare.dto.phone.PhoneAddDto;
import ru.astondevs.mycare.dto.phone.PhoneDto;
import ru.astondevs.mycare.dto.phone.PhoneIdDto;
import ru.astondevs.mycare.dto.phone.PhoneToCreateDto;
import ru.astondevs.mycare.service.impl.PhoneService;

/**
 * Контроллер для управления телефонами пользователей
 *
 * @author Filipp Stavcev
 */
@Validated
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/user-service")
@Tag(name = "PhoneController", description = "Контроллер для управления телефонами пользователей")
public class PhoneController implements PhoneControllerAPI {

    /**
     * Сервис-интерфейс для работы с телефонами
     */
    private final PhoneService service;

    /**
     * Метод добавления телефона для указанного пользователя
     *
     * @param individualId id пользователя
     * @param phoneToCreateDto     DTO Объект-телефон для добавления
     * @return ResponseEntity с DTO объектом сохраненного телефона
     */
    @PostMapping("/individuals/{individualId}/phones")
    public ResponseEntity<PhoneToCreateDto> addPhoneToIndividual(@PathVariable
    @Parameter(description = "id физ.лица") UUID individualId,
        @Valid @RequestBody PhoneToCreateDto phoneToCreateDto) {
        service.addPhone(individualId, phoneToCreateDto);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    /**
     * Метод добавления телефона для указанной компании
     *
     * @param companyId id компании
     * @param dto       DTO Объект-телефон для добавления
     * @return ResponseEntity 200
     */
    @PostMapping("/phones/{companyId}")
    public ResponseEntity<Void> add(
            @PathVariable UUID companyId,
            @Valid @RequestBody PhoneDto dto) {
        service.create(companyId, dto);

        return ResponseEntity.ok().build();
    }

    /**
     * Метод добавления телефона для указанного клиента
     *
     * @param dto DTO Объект-телефон для добавления
     * @return ResponseEntity 200
     */
    @PostMapping("/client/phones")
    public ResponseEntity<PhoneIdDto> addPhone(
            @Valid @RequestBody PhoneAddDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.createPhoneToClient(dto));
    }
}
