package ru.astondevs.mycare.repository;

import jakarta.persistence.LockModeType;
import jakarta.persistence.QueryHint;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.QueryHints;
import org.springframework.stereotype.Repository;
import java.time.Instant;
import java.util.List;
import java.util.UUID;
import org.springframework.transaction.annotation.Transactional;
import ru.astondevs.mycare.model.entity.NotificationTask;

/**
 * Репозиторий для управления {@link NotificationTask}.
 * <p>
 * Обеспечивает доступ к данным и реализует
 * логику пессимистической блокировки ({@code SKIP LOCKED})
 * для {@code NotificationDispatcher}.
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
@Repository
public interface NotificationTaskRepository
    extends JpaRepository<NotificationTask, UUID> {

    /**
     * Проверяет существование задачи по уникальному идентификатору события
     * для обеспечения идемпотентности консьюмера.
     * <p>
     * Вызывается из {@code IdempotentRecordFilter} до
     * основной обработки.
     *
     * @param originalEventId Уникальный UUID из Kafka-события.
     * @return {@code true}, если задача с таким eventId уже существует.
     */
    boolean existsByOriginalEventId(UUID originalEventId);

    /**
     * Находит и пессимистически блокирует (FOR UPDATE SKIP LOCKED)
     * пачку необработанных задач для NotificationDispatcher.
     * <p>
     * Этот запрос ищет три типа задач:
     * <ol>
     * <li>'PENDING' - Новые ({@code nextRetryAt} установлен в {@code now()}).</li>
     * <li>'RETRY' - Готовые к повторной попытке ({@code nextRetryAt <= now}).</li>
     * <li>'PROCESSING' (Zombie) - "Зависшие" ({@code processingStartedAt < zombieTimeout}).</li>
     * </ol>
     * <p>
     * Аннотация {@link Transactional} необходима, так как
     * {@link LockModeType#PESSIMISTIC_WRITE} требует наличия
     * активной транзакции для установки блокировки.
     *
     * @param now             Текущее время (для 'RETRY').
     * @param zombieTimeout   Время, ранее которого задачи 'PROCESSING' считаются зависшими.
     * @param pageable        Объект Pageable (для {@code LIMIT}).
     * @return Список заблокированных задач.
     */
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Transactional
    @QueryHints({
        @QueryHint(name = "jakarta.persistence.lock.timeout", value = "-2") // (SKIP LOCKED)
    })
    @Query("""
        SELECT nt FROM NotificationTask nt
        WHERE nt.taskStatus = 'PENDING'
           OR (nt.taskStatus = 'RETRY' AND nt.nextRetryAt <= :now)
           OR (nt.taskStatus = 'PROCESSING' AND nt.processingStartedAt < :zombieTimeout)
        ORDER BY nt.createdAt ASC
        """)
    List<NotificationTask> findAndLockPendingTasks(
        Instant now,
        Instant zombieTimeout,
        Pageable pageable
    );
}
