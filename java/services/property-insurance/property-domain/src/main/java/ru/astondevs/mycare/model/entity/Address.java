package ru.astondevs.mycare.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Представляет адрес недвижимости
 *
 * @author Egor Chagorov
 */
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Address {

    /**
     * id адреса
     */
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID addressId;

    /**
     * Номер дома
     */
    @Column(length = 40, nullable = false)
    private String country;

    /**
     * Регион или область
     */
    @Column(length = 40)
    private String region;

    /**
     * Район или округ
     */
    @Column(length = 40)
    private String district;

    /**
     * Город
     */
    @Column(length = 40, nullable = false)
    private String city;

    /**
     * Улица
     */
    @Column(length = 40, nullable = false)
    private String street;

    /**
     * Номер дома
     */
    @Column(length = 10, nullable = false)
    private String houseNumber;

    /**
     * Номер корпуса
     */
    @Column(length = 10)
    private String buildNumber;

    /**
     * Номер квартиры
     */
    @Column(length = 10)
    private String apartmentNumber;
}
