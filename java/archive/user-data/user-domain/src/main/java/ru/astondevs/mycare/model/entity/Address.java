package ru.astondevs.mycare.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import java.util.UUID;
import ru.astondevs.mycare.enums.AddressType;

/**
 * Адреса юр.лиц и физ.лиц
 *
 * @author Filipp Stavcev
 */
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Address {

    /**
     * id адреса
     */
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID addressId;

    /**
     * Юр.лицо, связанное с адресом
     */
    @ManyToOne
    @JoinColumn(name = "company_id")
    private Company company;

    /**
     * Физ.лицо, связанное с адресом
     */
    @ManyToOne
    @JoinColumn(name = "individual_id")
    private Individual individual;

    /**
     * Страхуемое лицо
     */
    @ManyToOne
    @JoinColumn(name = "client_id")
    private Client client;

    /**
     * Тип адреса
     */
    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    @Column(nullable = false)
    private AddressType type;

    /**
     * Страна, в которой находится адрес
     */
    @Column(length = 50, nullable = false)
    private String country;

    /**
     * Регион или область
     */
    @Column(length = 50)
    private String region;

    /**
     * Район или округ
     */
    @Column(length = 50)
    private String district;

    /**
     * Город
     */
    @Column(length = 50, nullable = false)
    private String city;

    /**
     * Улица
     */
    @Column(length = 50)
    private String street;

    /**
     * Номер дома
     */
    @Column(length = 50)
    private String houseNumber;

    /**
     * Номер корпуса
     */
    @Column(length = 50)
    private String buildNumber;

    /**
     * Номер квартиры физ.лица
     */
    @Column(length = 50)
    private String apartNumber;

    /**
     * Номер офиса юр.лица
     */
    @Column(length = 50)
    private String office;
}
