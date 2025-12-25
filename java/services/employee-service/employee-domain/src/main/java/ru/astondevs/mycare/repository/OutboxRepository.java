package ru.astondevs.mycare.repository;


import java.time.Instant;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import ru.astondevs.mycare.model.entity.OutboxEvent;

/**
 * Репозиторий для управления жизненным циклом событий {@link OutboxEvent} (Transactional Outbox
 * Pattern).
 * <p>
 * Предоставляет методы для изменения статусов событий (PENDING -> SENT/FAILED) и очистки устаревших
 * записей из таблицы outbox.
 *
 * @author Ivan Sakharov
 * @since 11/29/2025
 */

@Repository
public interface OutboxRepository extends JpaRepository<OutboxEvent, UUID> {

    /**
     * Атомарно обновляет статус события на 'SENT' (Отправлено).
     * <p>
     * Обновление происходит только в том случае, если текущий статус события — 'PENDING'. Это
     * предотвращает повторную отправку уже обработанных событий в многопоточной среде.
     *
     * @param outboxId    уникальный идентификатор события (UUID).
     * @param processedAt время, когда событие было успешно обработано.
     * @return количество обновленных записей (1 — если успешно, 0 — если событие не найдено или
     * статус не был 'PENDING').
     */
    @Modifying
    @Transactional
    @Query("""
        UPDATE OutboxEvent o
        SET    o.outboxStatus = 'SENT',
               o.processedAt = :processedAt
        WHERE  o.outboxId = :outboxId
        AND    o.outboxStatus = 'PENDING'
        """)
    int updateStatusToSent(
        @Param("outboxId") UUID outboxId,
        @Param("processedAt") Instant processedAt
    );

    /**
     * Удаляет успешно отправленные события, которые старше указанной даты.
     * <p>
     * Использует нативный SQL запрос с подзапросом и ограничением {@code LIMIT} для пакетного
     * удаления, чтобы избежать длительных блокировок таблицы и переполнения логов транзакций.
     *
     * @param retentionDate дата и время, до которых события считаются устаревшими (все, что старше
     *                      — удаляется).
     * @param batchSize     максимальное количество записей, удаляемых за один вызов метода.
     * @return количество удаленных записей.
     */
    @Modifying
    @Transactional
    @Query(value = """
        DELETE FROM employee_service.outbox
        WHERE outbox_id IN (
            SELECT outbox_id
            FROM employee_service.outbox
            WHERE status = 'SENT'
            AND processed_at < :retentionDate
            LIMIT :batchSize
        )
        """, nativeQuery = true)
    int deleteSentEventsOlderThan(
        @Param("retentionDate") Instant retentionDate,
        @Param("batchSize") int batchSize);

    /**
     * Переводит событие в статус 'FAILED' (Ошибка) и сохраняет сообщение об ошибке.
     *
     * @param outboxId     уникальный идентификатор события (UUID).
     * @param errorMessage текст ошибки, возникшей при попытке обработки события.
     * @param processedAt  время, когда произошла попытка обработки.
     */
    @Modifying
    @Transactional
    @Query("""
              UPDATE OutboxEvent o
              SET o.outboxStatus = 'FAILED', o.lastError = :errorMessage, o.processedAt = :processedAt
              WHERE o.outboxId = :outboxId
        """)
    void updateStatusToFailed(
        @Param("outboxId") UUID outboxId,
        @Param("errorMessage") String errorMessage,
        @Param("processedAt") Instant processedAt
    );
}
