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
import org.hibernate.annotations.UpdateTimestamp;
import org.hibernate.type.SqlTypes;
import ru.astondevs.mycare.model.enums.DocumentStatus;

/**
 * Сущность для представления документа клиента.
 * <p>
 * Хранит информацию о документе, включая имя, номер, статус, даты и связь с клиентом. Документы
 * хранятся в MongoDB, здесь только метаданные.
 *
 * @author Александр Зуев
 * @since 1.0
 */
@Entity
@Table(name = "documents", schema = "client_service")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Document {

    /**
     * Уникальный идентификатор документа.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id")
    private UUID id;

    /**
     * Название документа.
     */
    @Column(name = "name", nullable = false)
    private String name;

    /**
     * Номер документа.
     */
    @Column(name = "number", length = 40, nullable = false)
    private String number;

    /**
     * Статус документа.
     */
    @Column(name = "status", nullable = false)
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    private DocumentStatus status;

    /**
     * Идентификатор документа в MongoDB.
     */
    @Column(name = "mongo_id", nullable = false)
    private String mongoId;

    /**
     * Дата загрузки документа.
     */
    @Column(name = "loaded_at", nullable = false)
    private LocalDateTime loadedAt;

    /**
     * Дата истечения срока действия документа.
     */
    @Column(name = "expired_at")
    private LocalDateTime expiredAt;

    /**
     * Дата и время последнего обновления записи.
     */
    @UpdateTimestamp
    @Column(name = "update_at", nullable = false)
    private LocalDateTime updatedAt;

    /**
     * Связанный клиент.
     */
    @ManyToOne
    @JoinColumn(name = "client_id", nullable = false)
    private Client client;

    /**
     * Дата регистрации документа.
     */
    @Column(name = "registration_date", nullable = false)
    private LocalDateTime registrationDate;
}