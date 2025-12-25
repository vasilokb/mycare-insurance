package ru.astondevs.mycare.model.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import ru.astondevs.mycare.model.enums.TaskStatus;
import java.time.Instant;
import java.util.UUID;

/**
 * "Источник Правды" и "Очередь Задач" нашего сервиса.
 * <p>
 * Эта сущность является полиморфной и может хранить
 * задачи для любого типа бизнес-агрегата
 * (e.g., "InsuranceApplication", "Policy")
 * благодаря полям 'aggregateId' и 'aggregateType'.
 * @author Ivan Sergienko
 * @since 1.0.0
 */
@Entity
@Table(name = "notification_tasks", schema = "notification_service")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ToString(of = {"id", "eventType", "taskStatus", "aggregateId", "aggregateType"})
@EqualsAndHashCode(of = "id")
@EntityListeners(AuditingEntityListener.class)
public class NotificationTask {

    /**
     * Первичный ключ, генерируется приложением.
     */
    @Id
    @Column(name = "id", nullable = false, updatable = false)
    @Builder.Default
    private UUID id = UUID.randomUUID();

    /**
     * Уникальный eventId из входящего Kafka-события.
     * (UNIQUE constraint в Liquibase для обеспечения идемпотентности).
     */
    @Column(name = "original_event_id", nullable = false, updatable = false)
    private UUID originalEventId;

    /**
     * Тип события (e.g., "ApplicationStatusChanged").
     * Используется {@code TemplateSelectionService} для выбора шаблона.
     */
    @Column(name = "event_type", nullable = false, updatable = false)
    private String eventType;

    /**
     * Cырой JSON изначального события Kafka.
     * <p>Используется {@code TemplateRenderingService} для
     * заполнения шаблонов (e.g., ${payload.insuranceApplicationNumber}).</p>
     * (columnDefinition = "jsonb").
     */
    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "event_payload", nullable = false, updatable = false, columnDefinition = "jsonb")
    private String eventPayload;

    /**
     * Заголовки Kafka (включая 'correlation-id', 'kafka_offset')
     * в формате JSON (columnDefinition = "jsonb").
     * Используется для сквозной трассировки и аудита.
     */
    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "headers", columnDefinition = "jsonb")
    private String headers;

    /**
     * ID клиента, связанного с событием.
     * Используется {@code ChannelSelectionService} для поиска настроек.
     */
    @Column(name = "client_id", nullable = false, updatable = false)
    private UUID clientId;

    /**
     * ID бизнес-сущности (агрегата), с которой связано событие.
     * (e.g., ID Заявления, ID Полиса).
     */
    @Column(name = "aggregate_id", nullable = false, updatable = false)
    private UUID aggregateId;

    /**
     * Тип бизнес-сущности (агрегата).
     * (e.g., "InsuranceApplication", "Policy").
     */
    @Column(name = "aggregate_type", nullable = false, updatable = false)
    private String aggregateType;

    /**
     * Текущий статус обработки задачи в нашей системе (PENDING, PROCESSING,
     * RETRY, COMPLETED, ERROR).
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    @Builder.Default
    private TaskStatus taskStatus = TaskStatus.PENDING;

    /**
     * Счетчик повторных попыток (только для Temporary-ошибок).
     */
    @Column(name = "retry_count", nullable = false)
    @Builder.Default
    private int retryCount = 0;

    /**
     * Время (UTC), когда должна быть предпринята
     * следующая повторная попытка.
     * <p>Для новых (PENDING) задач = createdAt.
     * Для RETRY задач = now() + (delay * multiplier).</p>
     */
    @Column(name = "next_retry_at")
    private Instant nextRetryAt;

    /**
     * Текст последней ошибки (для отладки).
     */
    @Column(name = "last_error", columnDefinition = "TEXT")
    private String lastError;

    /**
     * Время (UTC), когда {@code NotificationTaskProcessor}
     * захватил задачу (установил статус PROCESSING).
     * Используется для поиска "зависших" (zombie) задач.
     */
    @Column(name = "processing_started_at")
    private Instant processingStartedAt;

    /**
     * Время (UTC), когда задача была успешно завершена (COMPLETED).
     */
    @Column(name = "completed_at")
    private Instant completedAt;

    /**
     * Время (UTC), когда задача перешла в фатальную ошибку (ERROR).
     */
    @Column(name = "error_at")
    private Instant errorAt;

    /**
     * Версия для Оптимистической Блокировки (Optimistic Locking).
     */
    @Version
    @Column(name = "version")
    private int version;

    /**
     * Время (UTC) создания записи (управляется {@link AuditingEntityListener}).
     */
    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    /**
     * Время (UTC) последнего обновления записи (управляется {@link AuditingEntityListener}).
     */
    @LastModifiedDate
    @Column(name = "updated_at")
    private Instant updatedAt;
}
