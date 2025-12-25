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
 * Сущность, хранящая настройки каналов доставки для клиента.
 *
 * <p>Определяет, какие каналы для клиента активны и куда
 * (на какой адрес) по ним отправлять. Эта таблица является
 * "справочником" для {@code ChannelSelectionService}.</p>
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
@Entity
@Table(name = "client_channel_preferences", schema = "notification_service")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ToString(of = {"id", "clientId", "channelType", "isActive"})
@EqualsAndHashCode(of = "id")
@EntityListeners(AuditingEntityListener.class)
public class ClientChannelPreference {

    /**
     * Первичный ключ, генерируется приложением при создании.
     */
    @Id
    @Column(name = "id", nullable = false, updatable = false)
    @Builder.Default
    private UUID id = UUID.randomUUID();

    /**
     * Идентификатор клиента, к которому привязана эта настройка.
     */
    @Column(name = "client_id", nullable = false, updatable = false)
    private UUID clientId;

    /**
     * Тип канала (EMAIL, PUSH, SMS, ...).
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "channel_type", nullable = false)
    private ChannelType channelType;

    /**
     * Адрес доставки (email, ID ЛК, номер телефона и т.д.).
     * <p>Поле является полиморфным, его интерпретация зависит
     * от значения {@code channelType}.</p>
     */
    @Column(name = "recipient_address", nullable = false)
    private String recipientAddress;

    /**
     * Флаг, указывающий, активна ли эта настройка.
     * <p>{@code false} означает, что клиент отписался или канал был
     * деактивирован административно.</p>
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
