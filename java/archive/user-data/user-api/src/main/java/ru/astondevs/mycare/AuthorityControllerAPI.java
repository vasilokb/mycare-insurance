package ru.astondevs.mycare;

import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.UUID;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import ru.astondevs.mycare.dto.authority.AuthorityUpdateDto;

/**
 * Контроллер для управления документами-основаниями
 *
 * <p>Предоставляет API для обновления данных документов-оснований для компаний</p>
 *
 * <p>Конечные точки:</p>
 * <ul>
 *     <li>Обновление документа-основания для компании</li>
 * </ul>
 *
 * @author Pavel Zhykhar
 */
@RequestMapping("/api/v1/user-service")
@Tag(name = "AuthorityController", description = "Контроллер для управления документами-основаниями")
public interface AuthorityControllerAPI {

    @PutMapping("/authority/{companyId}")
    ResponseEntity<Void> updateAuthority(
        @PathVariable @Parameter(description = "id компании для обновления документа-основания") UUID companyId,
        @Valid @RequestBody AuthorityUpdateDto dto);
}
