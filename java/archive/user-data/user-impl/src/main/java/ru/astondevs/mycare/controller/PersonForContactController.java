package ru.astondevs.mycare.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.astondevs.mycare.PersonForContactControllerAPI;
import ru.astondevs.mycare.dto.person.PersonForContactUpdateDto;
import ru.astondevs.mycare.service.impl.PersonForContactService;

/**
 * Контроллер для управления представителями компаний
 *
 * @author Egor Chagorov
 */
@Validated
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/user-service")
@Tag(name = "PersonForContactController",
        description = "Контроллер для управления представителями компаний")
public class PersonForContactController implements PersonForContactControllerAPI {

    private final PersonForContactService service;

    /**
     * Обновляет представителя компании
     *
     * @param companyId id представителя компании
     * @param dto Объект с информацией о представителе компании
     * @return ResponseEntity 200
     */
    @PutMapping("/personForContact/{companyId}")
    public ResponseEntity<Void> updatePersonForContact(
            @PathVariable UUID companyId,
            @Valid @RequestBody PersonForContactUpdateDto dto) {
        service.updatePersonForContact(companyId, dto);

        return ResponseEntity.ok().build();
    }

    /**
     * Добавляет представителя компании
     *
     * @param companyId id представителя компании
     * @param dto Объект с информацией о представителе компании
     * @return ResponseEntity 200
     */
    @PostMapping("/personForContact/{companyId}")
    public ResponseEntity<Void> add(
            @PathVariable UUID companyId,
            @Valid @RequestBody PersonForContactUpdateDto dto) {
        service.create(companyId, dto);

        return ResponseEntity.ok().build();
    }
}
