package ru.astondevs.mycare.controller;

import jakarta.validation.Valid;
import java.util.UUID;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import reactor.core.publisher.Mono;
import ru.astondevs.mycare.model.dto.ModeratorDTO;

@RequestMapping("api/v1/promo-service/moderator")
public interface ModeratorController {

  @PostMapping
  Mono<ResponseEntity<UUID>> updateModerator(@Valid @RequestBody ModeratorDTO moderator);

  @GetMapping("/{moderatorId}")
  Mono<ModeratorDTO> getModeratorById(@PathVariable UUID moderatorId);
}
