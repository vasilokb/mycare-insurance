package ru.astondevs.mycare.repository;

import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import ru.astondevs.mycare.model.entity.Outbox;
import ru.astondevs.mycare.model.enums.Status;

public interface OutboxRepository extends JpaRepository<Outbox, UUID> {

    /**
     * Находим пачку сообщений, которые ещё не отправлены или были с ошибкой.
     */
    List<Outbox> findTop100ByStatusInOrderByCreationDateAsc(List<Status> statuses);
}
