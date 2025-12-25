package ru.astondevs.mycare.service.impl;

import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.data.r2dbc.core.R2dbcEntityTemplate;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;
import ru.astondevs.mycare.model.dto.ModeratorDTO;
import ru.astondevs.mycare.mapper.ModeratorMapper;
import ru.astondevs.mycare.model.entity.Moderator;
import ru.astondevs.mycare.repository.ModeratorRepository;
import ru.astondevs.mycare.service.ModeratorService;

@Service
@RequiredArgsConstructor
public class ModeratorServiceImpl implements ModeratorService {
  final ModeratorRepository moderatorRepository;
  final ModeratorMapper moderatorMapper;
  final R2dbcEntityTemplate entityTemplate;

  @Override
  public Mono<UUID> updateModerator(ModeratorDTO moderator) {
    Moderator entity = moderatorMapper.map(moderator);
    return entityTemplate.insert(Moderator.class)
        .using(entity)
        .map(Moderator::getInsuranceSpecialistId);
  }

  @Override
  public Mono<ModeratorDTO> getModeratorById(UUID id) {
    return moderatorRepository.findById(id).map(moderatorMapper::map);
  }
}
