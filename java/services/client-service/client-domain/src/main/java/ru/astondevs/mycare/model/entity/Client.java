package ru.astondevs.mycare.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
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
import ru.astondevs.mycare.model.enums.ClientStatus;
import ru.astondevs.mycare.model.enums.ClientType;
import ru.astondevs.mycare.model.enums.Gender;

/**
 * Базовая сущность клиента. Общая для всех типов пользователей.
 * <p>
 * Хранит личные данные клиента, включая контактную информацию, статус и связи с документами,
 * паспортами, адресами и историей статусов.
 *
 * @author Mikhail Snikhovskii
 * @since 1.0
 */
@Entity
@Table(name = "clients", schema = "client_service")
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
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id")
    private UUID id;

    /**
     * Идентификатор клиента в Keycloak.
     */
    @Column(name = "keycloak_id", unique = true, nullable = false)
    private UUID keycloakId;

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
     * СНИЛС клиента.
     */
    @Column(name = "snils", length = 11, unique = true, nullable = false)
    private String snils;

    /**
     * Тип клиента (физическое или юридическое лицо).
     */
    @Column(name = "client_type", nullable = false)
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
    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    /**
     * Дата и время последнего обновления записи.
     */
    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    /**
     * Статус клиента.
     */
    @Column(name = "status")
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    @Builder.Default
    private ClientStatus status = ClientStatus.INACTIVE;

    /**
     * Список документов клиента.
     */
    @OneToMany(mappedBy = "client")
    private List<Document> documents = new ArrayList<>();

    /**
     * Список паспортов клиента.
     */
    @OneToMany(mappedBy = "client")
    private List<Passport> passports = new ArrayList<>();

    /**
     * История изменений статуса клиента.
     */
    @OneToMany(mappedBy = "client")
    private List<ClientStatusHistory> clientStatusHistories = new ArrayList<>();

    /**
     * Список адресов клиента.
     */
    @OneToMany(mappedBy = "client")
    private List<ClientAddress> clientAddresses = new ArrayList<>();

    /**
     * Список FCM-токенов клиента.
     */
    @OneToMany(mappedBy = "client")
    private List<FcmToken> fcmTokens = new ArrayList<>();
}