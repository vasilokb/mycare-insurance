package ru.astondevs.mycare.service;

import java.util.UUID;
import reactor.core.publisher.Mono;
import ru.astondevs.mycare.model.dto.ModeratorDTO;

public interface ModeratorService {
    Mono<UUID> updateModerator(ModeratorDTO moderator);
    Mono<ModeratorDTO> getModeratorById(UUID id);
}
