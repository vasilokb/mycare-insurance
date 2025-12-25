package ru.astondevs.mycare.model.entity;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import java.time.Instant;
import java.util.UUID;
import ru.astondevs.mycare.model.enums.AttemptStatus;
import ru.astondevs.mycare.model.enums.ChannelType;

/**
 * Сущность для аудита. Хранит запись о каждой
 * попытке отправки уведомления по каждому каналу.
 *
 * <p>Связана с {@link NotificationTask} отношением "один-ко-многим"
 * (одна задача -> много попыток).</p>
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
@Entity
@Table(name = "notification_attempts", schema = "notification_service")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ToString(of = {"id", "taskId", "channelType", "attemptStatus"})
@EqualsAndHashCode(of = "id")
@EntityListeners(AuditingEntityListener.class)
public class NotificationAttempt {

    /**
     * Первичный ключ, генерируется приложением.
     */
    @Id
    @Column(name = "id", nullable = false, updatable = false)
    @Builder.Default
    private UUID id = UUID.randomUUID();

    /**
     * Связь с родительской задачей (NotificationTask).
     *
     * <p>Мы не используем {@code @ManyToOne} на уровне JPA, чтобы
     * сохранить этот сервис максимально независимым (CQRS-like),
     * но FK в БД (через Liquibase) обязателен для целостности данных.</p>
     */
    @Column(name = "task_id", nullable = false, updatable = false)
    private UUID taskId;

    /**
     * Канал, по которому была предпринята попытка (EMAIL, PUSH и т.д.).
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "channel_type", nullable = false)
    private ChannelType channelType;

    /**
     * Фактический адрес, на который была предпринята отправка
     * (e.g., "example@google.com").
     */
    @Column(name = "recipient_address", nullable = false)
    private String recipientAddress;

    /**
     * Бизнес-ключ шаблона, который использовался для этой попытки
     * (e.g., "application_approved_email").
     */
    @Column(name = "template_key_used", nullable = false)
    private String templateKeyUsed;

    /**
     * Хэш (SHA-256) от отрендеренного тела.
     * <p>Необходимо, чтобы не хранить PII (конфиденциальные данные)
     * в логах аудита, но иметь возможность проверить уникальность контента.</p>
     */
    @Column(name = "rendered_body_hash", length = 64)
    private String renderedBodyHash;

    /**
     * Результат этой конкретной попытки (SENT, ERROR).
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private AttemptStatus attemptStatus;

    /**
     * Сообщение об ошибке от провайдера канала, если attemptStatus = ERROR.
     */
    @Column(name = "error_message", columnDefinition = "TEXT")
    private String errorMessage;

    /**
     * Время (UTC) создания записи (управляется {@link AuditingEntityListener}).
     */
    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;
}
