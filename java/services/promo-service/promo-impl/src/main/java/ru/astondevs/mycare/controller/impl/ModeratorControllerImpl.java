package ru.astondevs.mycare.controller.impl;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;
import ru.astondevs.mycare.controller.ModeratorController;
import ru.astondevs.mycare.model.dto.ModeratorDTO;
import ru.astondevs.mycare.service.ModeratorService;

@RestController
@RequiredArgsConstructor
@Validated
@Tag(name = "ModeratorController", description = "Контроллер для управления модераторами")
public class ModeratorControllerImpl implements ModeratorController {

  private final ModeratorService moderatorService;

  @Override
  @Operation(summary = "Создание или обновление модератора", description = "Создаёт нового модератора или обновляет существующего")
  @ResponseStatus(HttpStatus.CREATED)
  public Mono<ResponseEntity<UUID>> updateModerator(@Valid @RequestBody ModeratorDTO moderator) {
    return moderatorService.updateModerator(moderator).map(ResponseEntity::ok);
  }

  @Override
  @Operation(summary = "Получение модератора по ID", description = "Возвращает информацию о модераторе по его идентификатору")
  @ResponseStatus(HttpStatus.OK)
  public Mono<ModeratorDTO> getModeratorById(@PathVariable UUID moderatorId) {
    return moderatorService.getModeratorById(moderatorId);
  }
}
