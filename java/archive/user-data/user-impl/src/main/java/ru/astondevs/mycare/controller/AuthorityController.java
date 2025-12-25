package ru.astondevs.mycare.controller;

import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.astondevs.mycare.AuthorityControllerAPI;
import ru.astondevs.mycare.dto.authority.AuthorityUpdateDto;
import ru.astondevs.mycare.service.AuthorityService;

/**
 * Контроллер для управления документами-основаниями
 *
 * @author Azimov Ruslan
 */
@Validated
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/user-service")
@Tag(name = "AuthorityController", description = "Контроллер для управления документами-основаниями")
public class AuthorityController implements AuthorityControllerAPI {

    private final AuthorityService service;

    /**
     * Обновляет документ-основания
     *
     * @param companyId id компании чей документ-основания будет изменен
     * @param dto       DTO для обновления документа-основания
     * @return в случае успешного обновления возращает статус OK
     */
    @PutMapping("/authority/{companyId}")
    public ResponseEntity<Void> updateAuthority(
        @PathVariable @Parameter(description =
            "id компании для обновления документа-основания") UUID companyId,
        @Valid @RequestBody AuthorityUpdateDto dto) {
        service.updateAuthority(companyId, dto);

        return ResponseEntity.ok().build();
    }
}
