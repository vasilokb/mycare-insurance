package ru.astondevs.mycare.repository;

import java.util.UUID;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Mono;
import ru.astondevs.mycare.model.entity.Moderator;

public interface ModeratorRepository extends ReactiveCrudRepository<Moderator, UUID> {
  Mono<Moderator> findFirstByUserId(UUID userId);

  /**
   * Метод возвращает entity {@link Moderator} по insuranceSpecialistId
   *
   * @param insuranceSpecialistId уникальный идентификатор
   * @return entity {@link Moderator}
   */
  Mono<Moderator> findByInsuranceSpecialistId(UUID insuranceSpecialistId);
}
