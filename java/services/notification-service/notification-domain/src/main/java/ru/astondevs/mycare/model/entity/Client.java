package ru.astondevs.mycare.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import ru.astondevs.mycare.model.enums.ClientStatus;
import ru.astondevs.mycare.model.enums.ClientType;
import ru.astondevs.mycare.model.enums.Gender;

/**
 * Базовая сущность клиента. Общая для всех типов пользователей.
 * <p>
 * Хранит личные данные клиента, включая контактную информацию, статус и связи с документами,
 * паспортами, адресами и историей статусов.
 *
 * @author Aleksandr Zuev
 * @since 1.0.0
 */
@Entity
@Table(name = "clients")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Client {

    /**
     * Уникальный идентификатор клиента.
     */
    @Id
    @Column(name = "id")
    private UUID id;

    /**
     * Email клиента.
     */
    @Column(name = "email", unique = true, nullable = false)
    private String email;

    /**
     * Номер телефона клиента.
     */
    @Column(name = "phone", length = 17, unique = true, nullable = false)
    private String phone;

    /**
     * Тип клиента (физическое или юридическое лицо).
     */
    @Column(name = "client_type", nullable = false)
    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    private ClientType clientType;

    /**
     * Имя клиента.
     */
    @Column(name = "first_name", nullable = false, length = 40)
    private String firstName;

    /**
     * Фамилия клиента.
     */
    @Column(name = "last_name", nullable = false, length = 40)
    private String lastName;

    /**
     * Отчество клиента.
     */
    @Column(name = "middle_name", length = 40)
    private String middleName;

    /**
     * Пол клиента.
     */
    @Column(name = "gender", nullable = false)
    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    private Gender gender;

    /**
     * Дата рождения клиента.
     */
    @Column(name = "birth_date", nullable = false)
    private LocalDate birthDate;

    /**
     * Дата и время создания записи.
     */
    @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    /**
     * Дата и время последнего обновления записи.
     */
    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    /**
     * Статус клиента.
     */
    @Column(name = "status")
    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    private ClientStatus status;
}