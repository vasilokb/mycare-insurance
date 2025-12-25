package ru.astondevs.mycare.controller;

import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import ru.astondevs.mycare.IndividualControllerAPI;
import ru.astondevs.mycare.dto.id.IndividualIdDto;
import ru.astondevs.mycare.dto.individual.archive.IndividualArchiveDto;
import ru.astondevs.mycare.dto.individual.IndividualDto;
import ru.astondevs.mycare.service.IndividualArchiveService;
import ru.astondevs.mycare.service.IndividualService;

/**
 * Контроллер для управления данными физ.лиц
 *
 * @author Artem Kondratovich
 */
@Validated
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/user-service")
@Tag(name = "IndividualController", description = "Контроллер для управления физ.лицами")
public class IndividualController implements IndividualControllerAPI {

    /**
     * Сервис-интерфейс для работы с физ.лицами
     */
    private final IndividualService service;

    /**
     * Сервис для архивирования данных индивидуальных пользователей
     */
    private final IndividualArchiveService archiveService;

    /**
     * Возвращает информацию о физ.лице по его id
     *
     * @param individualId id физ.лица в формате UUID
     * @return Объект IndividualDTO, в случае успешного поиска
     */
    @GetMapping("/{individualId}")
    public ResponseEntity<IndividualDto> get(@PathVariable
    @Parameter(description = "id пользователя") UUID individualId) {
        return ResponseEntity.ok(service.get(individualId));
    }

    /**
     * Метод обновления данных паспорта физ.лица
     *
     * @param individualId id физ.лица
     * @param archiveDto   данные архива физ.лица
     * @return ответ с кодом успешного выполнения
     */
    @PutMapping("/individuals/{individualId}")
    public ResponseEntity<Void> updateIndividualPassportData(@PathVariable
    @Parameter(description = "id пользователя") UUID individualId,
            @Valid @RequestBody IndividualArchiveDto archiveDto) {

        archiveService.updateIndividualData(individualId, archiveDto);

        return ResponseEntity.ok().build();
    }

    /**
     * Метод для добавления нового физического лица.
     *
     * @param dto DTO объект физического лица, которого необходимо добавить.
     * @return ResponseEntity с созданным DTO объектом физического лица и HTTP статусом CREATED (201).
     */
    @PostMapping("/individuals")
    public ResponseEntity<IndividualIdDto> add(@RequestBody @Valid IndividualDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.add(dto));
    }

    /**
     * Метод для регистрации нового физического лица.
     *
     * @param dto объект физического лица, которого необходимо добавить.
     * @return ResponseEntity с созданным DTO объектом физического лица и HTTP статусом CREATED (201).
     */
    @PostMapping("/individuals/registration")
    public ResponseEntity<IndividualIdDto> registration(@RequestBody @Valid IndividualDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(dto));
    }
}
