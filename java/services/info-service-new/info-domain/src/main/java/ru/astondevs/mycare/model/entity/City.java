package ru.astondevs.mycare.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.UUID;


/**
 * Города офисов
 *
 * @author Igor Borzenkov
 */
@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class City {

    /**
     * ID города
     */
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID cityId;

    /**
     * Город
     */
    @Column(nullable = false, length = 50)
    private String name;

    /**
     * Страна
     */
    @Column(nullable = false, length = 50)
    private String country;

    /**
     * Регион/Область
     */
    @Column(length = 100)
    private String region;

    /**
     * Район
     */
    @Column(length = 50)
    private String district;
}
