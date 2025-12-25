package ru.astondevs.mycare.controller;

import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ru.astondevs.mycare.ClientControllerAPI;
import ru.astondevs.mycare.dto.client.ClientDto;
import ru.astondevs.mycare.dto.client.ClientIdDto;
import ru.astondevs.mycare.service.impl.ClientService;

/**
 * Контроллер для управления застрахованными пользователями
 *
 * @author Filipp Stavcev
 */
@Validated
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/user-service")
@Tag(name = "ClientController", description = "Контроллер для управления застрахованными клиентами")
public class ClientController implements ClientControllerAPI {

    private final ClientService service;

    /**
     * Получает застрахованного клиента по id
     *
     * @param clientId id застрахованного клиента
     * @return DTO застрахованного клиента
     */
    @GetMapping("client")
    public ResponseEntity<ClientDto> getClientById(
        @RequestParam("clientId")
        @Parameter(description = "id застрахованного клиента") UUID clientId) {
        return ResponseEntity.ok(service.getClientById(clientId));
    }

    /**
     * Получает застрахованного клиента по id
     *
     * @param clientIds id застрахованного клиента
     * @return DTO застрахованного клиента
     */
    @PostMapping("clients")
    public ResponseEntity<List<ClientDto>> clientsByIds(
        @RequestBody @Valid List<UUID> clientIds) {
        return ResponseEntity.ok(service.clientsByIdIn(clientIds));
    }

    /**
     * Добавляет нового клиента
     *
     * @param dto данные клиента для добавления
     */
    @PostMapping("client")
    public ResponseEntity<ClientIdDto> add(@RequestBody @Valid ClientDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.add(dto));
    }
}
