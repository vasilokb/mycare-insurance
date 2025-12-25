package ru.astondevs.mycare.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.astondevs.mycare.model.entity.Moderator;

import java.util.Optional;
import java.util.UUID;

public interface InfoModeratorRepository extends JpaRepository<Moderator, Long> {
    Optional<Moderator> findByUserId(UUID uuid);

    /**
     * Метод возвращает entity {@link Moderator} по insuranceSpecialistId
     *
     * @param insuranceSpecialistId уникальный идентификатор
     * @return entity {@link Moderator}
     */
    Optional<Moderator> findByInsuranceSpecialistId(UUID insuranceSpecialistId);
}

