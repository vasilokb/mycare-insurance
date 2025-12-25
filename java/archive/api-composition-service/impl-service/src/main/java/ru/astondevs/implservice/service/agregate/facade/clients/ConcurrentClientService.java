package ru.astondevs.implservice.service.agregate.facade.clients;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import ru.astondevs.implservice.dto.ClientDto;

public interface ConcurrentClientService {

    CompletableFuture<Map<UUID, ClientDto>> getClientsByAgreements(UUID individualId);
}
