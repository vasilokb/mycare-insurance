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
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import ru.astondevs.mycare.model.enums.ClientStatus;

/**
 * Сущность для истории изменений статуса клиента.
 * <p>
 * Хранит записи об изменениях статуса клиента, включая старый и новый статус, время изменения и
 * причину.
 *
 * @author Александр Зуев
 * @since 1.0
 */
@Entity
@Table(name = "clients_statuses_history", schema = "client_service")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ClientStatusHistory {

    /**
     * Уникальный идентификатор записи истории.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id")
    private UUID id;

    /**
     * Старый статус клиента.
     */
    @Column(name = "old_status")
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    private ClientStatus oldStatus;

    /**
     * Новый статус клиента.
     */
    @Column(name = "new_status", nullable = false)
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    private ClientStatus newStatus;

    /**
     * Дата и время изменения статуса.
     */
    @Column(name = "changed_at", nullable = false)
    private LocalDateTime changedAt;

    /**
     * Причина изменения статуса.
     */
    @Column(name = "reason")
    private String reason;

    /**
     * Связанный клиент.
     */
    @ManyToOne
    @JoinColumn(name = "client_id", nullable = false)
    private Client client;
}