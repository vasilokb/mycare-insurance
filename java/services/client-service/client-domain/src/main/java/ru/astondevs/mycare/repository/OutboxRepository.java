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
 * Репозиторий для работы с сущностями (событиями) таблицы {@code outbox}.
 * <p>
 * Таблица {@code outbox} используется для реализации паттерна Transactional Outbox,
 * который обеспечивает надежную доставку событий в Kafka через Debezium.
 * <p>
 * События создаются со статусом {@code PENDING}, затем Debezium отслеживает изменения
 * и отправляет их в Kafka. После успешной отправки статус обновляется на {@code SENT}
 * через метод {@link #updateStatusToSent}, который вызывается Kafka-консьюмером
 * для подтверждения доставки.
 *
 * @see ru.astondevs.mycare.model.entity.OutboxEvent
 */
@Repository
public interface OutboxRepository extends JpaRepository<OutboxEvent, UUID> {

    /**
     * Атомарно обновляет статус события на {@code SENT} по его ID.
     * <p>
     * Вызывается Kafka-консьюмером для подтверждения успешной доставки события в Kafka.
     * <p>
     * <b>Идемпотентность:</b> Обновляет только события в статусе {@code PENDING},
     * что гарантирует безопасную повторную обработку одного и того же сообщения.
     * <p>
     * Если событие уже в статусе {@code SENT}, метод вернет 0 обновленных строк,
     * что сигнализирует об идемпотентной повторной доставке.
     *
     * @param outboxId    ID события (извлекается из заголовка {@code outbox_id} Kafka-сообщения)
     * @param processedAt Текущее время обработки (время подтверждения доставки)
     */
    @Modifying
    @Transactional
    @Query("UPDATE OutboxEvent o " +
            "SET o.outboxStatus = 'SENT', o.processedAt = :processedAt " +
            "WHERE o.outboxId = :outboxId AND o.outboxStatus = 'PENDING'")
    int updateStatusToSent(
            @Param("outboxId") UUID outboxId,
            @Param("processedAt") Instant processedAt
    );

    /**
     * Атомарно обновляет статус события на {@code FAILED}
     * и записывает текст ошибки.
     * <p>
     * Вызывается DLT-консьюмером для изоляции
     * "отравленного" сообщения (Poison Pill).
     * Обновляет запись независимо от текущего статуса
     * (т.к. FAILED - терминальный статус).
     *
     * @param outboxId     ID события (из Kafka-заголовка)
     * @param errorMessage Текст исключения, приведшего к сбою
     * @param processedAt  Текущее время обработки сбоя
     */
    @Modifying
    @Transactional
    @Query("UPDATE OutboxEvent o " +
            "SET o.outboxStatus = 'FAILED', o.lastError = :errorMessage, o.processedAt = :processedAt " +
            "WHERE o.outboxId = :outboxId")
    void updateStatusToFailed(
            @Param("outboxId") UUID outboxId,
            @Param("errorMessage") String errorMessage,
            @Param("processedAt") Instant processedAt
    );
}
