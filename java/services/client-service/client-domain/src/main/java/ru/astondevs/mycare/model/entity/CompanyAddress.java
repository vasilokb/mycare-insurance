package ru.astondevs.mycare.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import ru.astondevs.mycare.model.enums.OfficeType;

/**
 * Сущность для связи компании с адресом офиса.
 * <p>
 * Хранит тип офиса (например, головной, филиал) и номер офиса для конкретного адреса компании.
 *
 * @author Александр Зуев
 * @since 1.0
 */
@Entity
@Table(name = "companies_addresses", schema = "client_service")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CompanyAddress {

    /**
     * Уникальный идентификатор связи.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id")
    private UUID id;

    /**
     * Связанная компания.
     */
    @ManyToOne
    @JoinColumn(name = "company_id", nullable = false)
    private Company company;

    /**
     * Связанный адрес.
     */
    @ManyToOne
    @JoinColumn(name = "address_id", nullable = false)
    private Address address;

    /**
     * Тип офиса.
     */
    @Column(name = "office_type", nullable = false)
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    private OfficeType officeType;

    /**
     * Номер офиса.
     */
    @Column(name = "office_number", length = 50, nullable = false)
    private String officeNumber;
}