package ru.astondevs.mycare.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDateTime;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

/**
 * Сущность для представления адреса.
 * <p>
 * Хранит информацию об адресе, включая страну, регион, город, улицу и т.д. Используется для
 * хранения адресов клиентов, компаний и других сущностей.
 *
 * @author Александр Зуев
 * @since 1.0
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Builder
@Table(name = "addresses", schema = "client_service")
public class Address {

    /**
     * Уникальный идентификатор адреса.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id")
    private UUID id;

    /**
     * Страна адреса.
     */
    @Column(name = "country", nullable = false, length = 50)
    private String country;

    /**
     * Регион адреса.
     */
    @Column(name = "region", length = 50)
    private String region;

    /**
     * Район адреса.
     */
    @Column(name = "district", length = 50)
    private String district;

    /**
     * Город адреса.
     */
    @Column(name = "city", nullable = false, length = 50)
    private String city;

    /**
     * Улица адреса.
     */
    @Column(name = "street", length = 50)
    private String street;

    /**
     * Номер дома.
     */
    @Column(name = "house_number", length = 20)
    private String houseNumber;

    /**
     * Номер корпуса.
     */
    @Column(name = "building_number", length = 20)
    private String buildingNumber;

    /**
     * Номер подъезда.
     */
    @Column(name = "porch_number", length = 20)
    private String porchNumber;

    /**
     * Номер квартиры.
     */
    @Column(name = "flat_number", length = 20)
    private String flatNumber;

    /**
     * Номер комнаты.
     */
    @Column(name = "room_number", length = 20)
    private String roomNumber;

    /**
     * Почтовый индекс.
     */
    @Column(name = "postal_code", length = 6)
    private String postalCode;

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