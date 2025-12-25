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
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.UpdateTimestamp;
import org.hibernate.type.SqlTypes;
import ru.astondevs.mycare.model.enums.Role;

/**
 * Сущность для представления представителя компании.
 * <p>
 * Хранит информацию о представителе юридического лица, включая роль, должность и контактные
 * данные.
 *
 * @author Александр Зуев
 * @since 1.0
 */
@Entity
@Table(name = "representatives", schema = "client_service")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Representative {

    /**
     * Уникальный идентификатор представителя.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id")
    private UUID id;

    /**
     * Связанный клиент (физическое лицо).
     */
    @ManyToOne
    @JoinColumn(name = "client_id", nullable = false, unique = true)
    private Client client;

    /**
     * Связанная компания.
     */
    @ManyToOne
    @JoinColumn(name = "company_id", nullable = false)
    private Company company;

    /**
     * Роль представителя в компании.
     */
    @Column(name = "role", nullable = false)
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    private Role role;

    /**
     * Должность представителя.
     */
    @Column(name = "job_title", nullable = false, length = 200)
    private String jobTitle;

    /**
     * Рабочий телефон представителя.
     */
    @Column(name = "work_phone", length = 17)
    private String workPhone;

    /**
     * Факс представителя.
     */
    @Column(name = "fax", length = 17)
    private String fax;

    /**
     * Дата и время создания записи.
     */
    @CreationTimestamp
    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    /**
     * Дата и время последнего обновления записи.
     */
    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;
}