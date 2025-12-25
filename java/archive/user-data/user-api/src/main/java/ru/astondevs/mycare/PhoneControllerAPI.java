package ru.astondevs.mycare;

import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.UUID;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import ru.astondevs.mycare.dto.phone.PhoneAddDto;
import ru.astondevs.mycare.dto.phone.PhoneDto;
import ru.astondevs.mycare.dto.phone.PhoneIdDto;
import ru.astondevs.mycare.dto.phone.PhoneToCreateDto;

/**
 * Контроллер для управления телефонами пользователей
 *
 * <p>Предоставляет API для добавления телефонов и получения информации о них</p>
 *
 * <p>Конечные точки:</p>
 * <ul>
 *     <li>Добавление телефона к физическому лицу</li>
 *     <li>Добавление телефона в компанию</li>
 *     <li>Добавление телефона для клиента</li>
 * </ul>
 *
 * @author Pavel Zhykhar
 */
@RequestMapping("/api/v1/user-service")
@Tag(name = "PhoneController", description = "Контроллер для управления телефонами пользователей")
public interface PhoneControllerAPI {

    @PostMapping("/individuals/{individualId}/phones")
    ResponseEntity<PhoneToCreateDto> addPhoneToIndividual(
        @PathVariable @Parameter(description = "id физ.лица") UUID individualId,
        @Valid @RequestBody PhoneToCreateDto phoneToCreateDto);

    @PostMapping("/phones/{companyId}")
    ResponseEntity<Void> add(
        @PathVariable UUID companyId,
        @Valid @RequestBody PhoneDto dto);

    @PostMapping("/client/phones")
    ResponseEntity<PhoneIdDto> addPhone(
        @Valid @RequestBody PhoneAddDto dto);
}
