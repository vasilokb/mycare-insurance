package ru.astondevs.mycare.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.time.Year;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import ru.astondevs.mycare.model.enums.Category;

/**
 * Характеристики автомобиля
 *
 * @author Victor Vityushov
 */
@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Auto {

    /**
     * Id автомобиля
     */
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID autoId;

    /**
     * Гос. номер автомобиля
     */
    @Column(nullable = false, length = 20)
    private String autoRegNumber;

    /**
     * Поставлен на учёт
     */
    @Column(nullable = false)
    private Boolean registered;

    /**
     * Город регистрации
     */
    @Column(nullable = false, length = 50)
    private String registeredCity;

    /**
     * № ПТС (паспорта транспортного средства)
     */
    @Column(nullable = false, length = 10)
    private String pts;

    /**
     * VIN номер автомобиля
     */
    @Column(nullable = false, length = 17)
    private String vin;

    /**
     * Тип автомобиля
     */
    @Column(nullable = false)
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    private Category category;

    /**
     * Производитель автомобиля
     */
    @Column(nullable = false, length = 20)
    private String brand;

    /**
     * Модель автомобиля
     */
    @Column(nullable = false, length = 50)
    private String model;

    /**
     * Год производства автомобиля
     */
    @Column(nullable = false)
    @JdbcTypeCode(SqlTypes.INTEGER)
    private Year year;

    /**
     * Тип кузова автомобиля
     */
    @Column(nullable = false, length = 50)
    private String modification;

    /**
     * Мощность в л/с
     */
    @Column(nullable = false)
    private Integer power;
}
