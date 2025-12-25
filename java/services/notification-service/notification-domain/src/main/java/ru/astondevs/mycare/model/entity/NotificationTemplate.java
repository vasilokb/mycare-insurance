package ru.astondevs.mycare.model.entity;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import java.time.Instant;
import java.util.UUID;
import ru.astondevs.mycare.model.enums.ChannelType;

/**
 * Сущность, хранящая конкретный шаблон для отправки.
 *
 * <p>Содержит "сырой" шаблон (e.g., Thymeleaf, FreeMarker или
 * простой текст со Spring EL ${...}) для темы и тела сообщения.</p>
 * <p>Является "целью" для {@link TemplateSelectionRule}.</p>
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
@Entity
@Table(name = "notification_templates", schema = "notification_service")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ToString(of = {"id", "templateKey", "channelType", "isActive"})
@EqualsAndHashCode(of = "id")
@EntityListeners(AuditingEntityListener.class)
public class NotificationTemplate {

    /**
     * Первичный ключ, генерируется приложением.
     */
    @Id
    @Column(name = "id", nullable = false, updatable = false)
    @Builder.Default
    private UUID id = UUID.randomUUID();

    /**
     * Уникальный бизнес-ключ шаблона, на который будут ссылаться правила.
     * (например, "application_approved_email").
     */
    @Column(name = "template_key", nullable = false, unique = true)
    private String templateKey;

    /**
     * Канал, для которого предназначен этот шаблон (EMAIL, PUSH и т.д.).
     * <p>Позволяет иметь разные шаблоны (e.g., HTML для EMAIL,
     * короткий текст для PUSH) для одного и того же события.</p>
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "channel_type", nullable = false)
    private ChannelType channelType;

    /**
     * Нетехническое описание шаблона (для бизнес-пользователей/аналитиков).
     */
    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    /**
     * "Сырой" шаблон для темы письма.
     * (e.g., "Ваше заявление ${payload.insuranceApplicationNumber} одобрено").
     */
    @Column(name = "subject_template", nullable = false, columnDefinition = "TEXT")
    private String subjectTemplate;

    /**
     * "Сырой" шаблон для тела сообщения (e.g., HTML для Thymeleaf).
     */
    @Column(name = "body_template", nullable = false, columnDefinition = "TEXT")
    private String bodyTemplate;

    /**
     * Флаг, указывающий, можно ли использовать этот шаблон.
     * (true = используется, false = архивный/отключен).
     */
    @Column(name = "is_active", nullable = false)
    @Builder.Default
    private boolean isActive = true;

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
