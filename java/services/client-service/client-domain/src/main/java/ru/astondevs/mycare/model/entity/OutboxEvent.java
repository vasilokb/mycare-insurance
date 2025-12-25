package ru.astondevs.mycare.model.entity;

import jakarta.persistence.*;

import java.time.Instant;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import ru.astondevs.mycare.model.enums.OutboxStatus;

/**
 * Событие, подготовленное к публикации через Debezium (Transactional Outbox).
 */
@Entity
@Table(name = "outbox", schema = "client_service")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EntityListeners(AuditingEntityListener.class)
@EqualsAndHashCode(of = "outboxId")
@ToString(of = {"outboxId", "topic", "outboxStatus"})
public class OutboxEvent {

    /**
     * Уникальный идентификатор события в outbox (Primary Key).
     */
    @Id
    @Column(name = "outbox_id", nullable = false, updatable = false)
    @Builder.Default
    private UUID outboxId = UUID.randomUUID();

    /**
     * Идентификатор агрегата (бизнес-сущности), к которой относится событие.
     * Используется в качестве ключа партиционирования Kafka для
     * сохранения порядка сообщений для конкретной сущности.
     */
    @Column(name = "aggregate_id", nullable = false)
    private UUID aggregateId;

    /**
     * Тип агрегата. Используется на стороне потребителя для корректной
     * маршрутизации или десериализации.
     */
    @Column(name = "aggregate_type", nullable = false)
    private String aggregateType;

    /**
     * Назначение Kafka-топика, куда должно быть отправлено событие.
     */
    @Column(name = "topic", nullable = false)
    private String topic;

    /**
     * Полезная нагрузка события.
     */
    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "payload", nullable = false, columnDefinition = "jsonb")
    private String payload;

    /**
     * Дополнительные заголовки Kafka.
     */
    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "headers", columnDefinition = "json")
    private String headers;

    /**
     * Текущий статус обработки события.
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    @Builder.Default
    private OutboxStatus outboxStatus = OutboxStatus.PENDING;

    /**
     * Время успешной обработки события
     */
    @Column(name = "processed_at")
    private Instant processedAt;

    /**
     * Число попыток обработки.
     */
    @Column(name = "retry_count", nullable = false)
    @Builder.Default
    private int retryCount = 0;

    /**
     * Последняя ошибка обработки.
     */
    @Column(name = "last_error")
    private String lastError;

    /**
     * Время создания записи.
     */
    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;
}
