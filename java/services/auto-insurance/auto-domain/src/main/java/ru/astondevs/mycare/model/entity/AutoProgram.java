package ru.astondevs.mycare.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.UUID;

/**
 * Программы страхования автомобиля
 *
 * @author Victor Vityushov
 */
@Entity
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
public class AutoProgram {

    /**
     * Id программы страхования
     */
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID autoProgramId;

    /**
     * ДТП
     */
    @Column(nullable = false)
    private Boolean trafficAccident;

    /**
     * Угон
     */
    @Column(nullable = false)
    private Boolean autoTheft;

    /**
     * Вандализм
     */
    @Column(nullable = false)
    private Boolean vandalism;

    /**
     * Возгорание
     */
    @Column(nullable = false)
    private Boolean fire;

    /**
     * Природные катаклизмы
     */
    @Column(nullable = false)
    private Boolean disaster;

    /**
     * Падение деревьев и пр.
     */
    @Column(nullable = false)
    private Boolean fallingObjects;

    /**
     * Столкновение с животными
     */
    @Column(nullable = false)
    private Boolean animalCollision;

    /**
     * Ответственность
     */
    @Column(nullable = false)
    private Boolean responsibility;
}
