package ru.astondevs.mycare.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.astondevs.mycare.model.entity.NotificationAttempt;
import java.util.UUID;
import ru.astondevs.mycare.model.enums.AttemptStatus;

/**
 * Репозиторий для управления {@link NotificationAttempt}.
 * <p>
 * Основная задача — сохранение (аудит) каждой отдельной
 * попытки отправки.
 * @author Ivan Sergienko
 * @since 1.0.0
 */
@Repository
public interface NotificationAttemptRepository
    extends JpaRepository<NotificationAttempt, UUID> {

    /**
     * Находит все успешные попытки для конкретной задачи.
     * Используется NotificationTaskProcessor для предотвращения
     * повторной отправки (дубликатов) при ретраях.
     *
     * @param taskId ID родительской задачи.
     * @param status Статус (всегда AttemptStatus.SENT).
     * @return Список успешных попыток.
     */
    List<NotificationAttempt> findAllByTaskIdAndAttemptStatus(
        UUID taskId,
        AttemptStatus status
    );
}
