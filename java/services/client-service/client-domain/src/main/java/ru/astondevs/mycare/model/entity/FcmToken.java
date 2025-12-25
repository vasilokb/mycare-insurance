package ru.astondevs.mycare.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.LocalDateTime;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

/**
 * Сущность для хранения FCM-токенов клиентов.
 * <p>
 * FCM-токены используются для отправки push-уведомлений клиентам через Firebase Cloud Messaging.
 *
 * @author Александр Зуев
 * @since 1.0
 */
@Entity
@Table(name = "fcm_tokens", schema = "client_service")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class FcmToken {

    /**
     * Уникальный идентификатор токена.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id")
    private UUID id;

    /**
     * FCM-токен клиента.
     */
    @Column(name = "token", unique = true, nullable = false)
    private String token;

    /**
     * Дата и время создания токена.
     */
    @CreationTimestamp
    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    /**
     * Связанный клиент.
     */
    @ManyToOne
    @JoinColumn(name = "client_id", nullable = false)
    private Client client;
}