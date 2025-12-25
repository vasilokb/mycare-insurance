package ru.astondevs.mycare;

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.UUID;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import ru.astondevs.mycare.dto.person.PersonForContactUpdateDto;

/**
 * Контроллер для управления представителями компаний
 *
 * <p>Предоставляет API для создания и обновления данных о представителях компаний</p>
 *
 * <p>Конечные точки:</p>
 * <ul>
 *     <li>Обновление представителя компании</li>
 *     <li>Добавление нового представителя компании</li>
 * </ul>
 *
 * @author Pavel Zhykhar
 */
@RequestMapping("/api/v1/user-service")
@Tag(name = "PersonForContactController",
    description = "Контроллер для управления представителями компаний")
public interface PersonForContactControllerAPI {

    @PutMapping("/personForContact/{companyId}")
    ResponseEntity<Void> updatePersonForContact(
        @PathVariable UUID companyId,
        @Valid @RequestBody PersonForContactUpdateDto dto);

    @PostMapping("/personForContact/{companyId}")
    ResponseEntity<Void> add(
        @PathVariable UUID companyId,
        @Valid @RequestBody PersonForContactUpdateDto dto);
}
