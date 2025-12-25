package ru.astondevs.mycare.model.entity

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import java.util.UUID

/**
 * Представляет адрес недвижимости
 *
 * @author Vladislav Averin
 */
@Entity
class Address (
    /**
     * id адреса
     */
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    var addressId: UUID? = null,

    /**
     * Номер дома
     */
    @Column(length = 40, nullable = false)
    var country: String? = null,

    /**
     * Регион или область
     */
    @Column(length = 40)
    var region: String? = null,

    /**
     * Район или округ
     */
    @Column(length = 40)
    var district: String? = null,

    /**
     * Город
     */
    @Column(length = 40, nullable = false)
    var city: String? = null,

    /**
     * Улица
     */
    @Column(length = 40, nullable = false)
    var street: String? = null,

    /**
     * Номер дома
     */
    @Column(length = 10, nullable = false)
    var houseNumber: String? = null,

    /**
     * Номер корпуса
     */
    @Column(length = 10)
    var buildNumber: String? = null,

    /**
     * Номер квартиры
     */
    @Column(length = 10)
    var apartmentNumber: String? = null,
)
