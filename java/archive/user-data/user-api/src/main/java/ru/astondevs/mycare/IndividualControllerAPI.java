package ru.astondevs.mycare;

import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.UUID;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import ru.astondevs.mycare.dto.id.IndividualIdDto;
import ru.astondevs.mycare.dto.individual.IndividualDto;
import ru.astondevs.mycare.dto.individual.archive.IndividualArchiveDto;

/**
 * Контроллер для управления физическими лицами
 *
 * <p>Предоставляет API для получения информации о пользователях, обновления данных, добавления
 * новых пользователей
 * и регистрации физических лиц</p>
 *
 * <p>Конечные точки:</p>
 * <ul>
 *     <li>Получение информации о физическом лице</li>
 *     <li>Обновление паспортных данных физического лица</li>
 *     <li>Добавление нового физического лица</li>
 *     <li>Регистрация физического лица</li>
 * </ul>
 *
 * @author Pavel Zhykhar
 */
@RequestMapping("/api/v1/user-service")
@Tag(name = "IndividualController", description = "Контроллер для управления физ.лицами")
public interface IndividualControllerAPI {

    @GetMapping("/{individualId}")
    ResponseEntity<IndividualDto> get(
        @PathVariable @Parameter(description = "id пользователя") UUID individualId);

    @PutMapping("/individuals/{individualId}")
    ResponseEntity<Void> updateIndividualPassportData(
        @PathVariable @Parameter(description = "id пользователя") UUID individualId,
        @Valid @RequestBody IndividualArchiveDto archiveDto);

    @PostMapping("/individuals")
    ResponseEntity<IndividualIdDto> add(
        @RequestBody @Valid IndividualDto dto);

    @PostMapping("/individuals/registration")
    ResponseEntity<IndividualIdDto> registration(
        @RequestBody @Valid IndividualDto dto);
}
