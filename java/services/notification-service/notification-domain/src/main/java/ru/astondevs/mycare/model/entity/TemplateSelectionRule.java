package ru.astondevs.mycare.model.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import java.time.Instant;
import java.util.UUID;

/**
 * Сущность, определяющая правила выбора {@link NotificationTemplate}.
 *
 * <p>Позволяет аналитикам гибко настраивать, какой шаблон
 * ({@code templateKeyToUse}) использовать для какого события
 * ({@code eventType}) при определенных условиях ({@code conditionsJson}).</p>
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
@Entity
@Table(name = "template_selection_rules", schema = "notification_service")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ToString(of = {"id", "eventType", "priority"})
@EqualsAndHashCode(of = "id")
@EntityListeners(AuditingEntityListener.class)
public class TemplateSelectionRule {

    /**
     * Первичный ключ, генерируется приложением.
     */
    @Id
    @Column(name = "id", nullable = false, updatable = false)
    @Builder.Default
    private UUID id = UUID.randomUUID();

    /**
     * Тип события (e.g., "ApplicationStatusChanged"),
     * для которого это правило срабатывает.
     */
    @Column(name = "event_type", nullable = false)
    private String eventType;

    /**
     * Гибкое поле для условий (SpEL, JSONPath или JSONB).
     * <p>Хранит JSON, описывающий условия, которые должны
     * совпасть с {@code eventPayload} из {@link NotificationTask}.</p>
     * <p>Например: {@code {"initialStatus": "APPROVED", "clientType": "INDIVIDUAL"}}</p>
     */
    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "conditions_json", columnDefinition = "jsonb")
    private String conditionsJson;

    /**
     * Приоритет правила. Если несколько правил подходят
     * под одно событие, будет выбрано правило с наивысшим
     * значением {@code priority}.
     */
    @Column(name = "priority", nullable = false)
    @Builder.Default
    private int priority = 0;

    /**
     * Ссылка на {@code template_key} из таблицы {@link NotificationTemplate},
     * который будет использован, если это правило будет выбрано.
     */
    @Column(name = "template_key_to_use", nullable = false)
    private String templateKeyToUse;

    /**
     * Версия для оптимистичной блокировки (Optimistic Locking).
     */
    @Version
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
