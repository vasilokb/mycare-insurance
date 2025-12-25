package ru.astondevs.mycare;

import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.List;
import java.util.UUID;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import ru.astondevs.mycare.dto.client.ClientDto;
import ru.astondevs.mycare.dto.client.ClientIdDto;

/**
 * Контроллер для управления застрахованными клиентами
 *
 * <p>Предоставляет API для получения информации о клиентах, добавления новых клиентов и получения
 * данных о
 * нескольких клиентах по их идентификаторам</p>
 *
 * <p>Конечные точки:</p>
 * <ul>
 *     <li>Получение информации о застрахованном клиенте по идентификатору</li>
 *     <li>Получение информации о нескольких клиентах по их идентификаторам</li>
 *     <li>Добавление нового застрахованного клиента</li>
 * </ul>
 *
 * @author Pavel Zhykhar
 */
@RequestMapping("/api/v1/user-service")
@Tag(name = "ClientController", description = "Контроллер для управления застрахованными клиентами")
public interface ClientControllerAPI {

    @GetMapping("client")
    ResponseEntity<ClientDto> getClientById(
        @RequestParam("clientId")
        @Parameter(description = "id застрахованного клиента") UUID clientId);

    @PostMapping("clients")
    ResponseEntity<List<ClientDto>> clientsByIds(
        @RequestBody @Valid List<UUID> clientIds);

    @PostMapping("client")
    ResponseEntity<ClientIdDto> add(
        @RequestBody @Valid ClientDto dto);
}
