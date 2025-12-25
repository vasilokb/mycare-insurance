package ru.astondevs.mycare.model.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.UUID;

/**
 * Дополнительные опции по страхованию
 *
 * @author Nazar Darvesh
 */
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Options {

    /**
     * id дополнительного пакета опций
     */
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID optionsPackId;

    /**
     * Отмена поездки
     */
    @Column(nullable = false)
    private Boolean cancellation;

    /**
     * Страхование от несчастного случая
     */
    @Column(nullable = false)
    private Boolean accident;

    /**
     * Страхование личных вещей
     */
    @Column(nullable = false)
    private Boolean personalItem;

    /**
     * Страхование квартиры на время путешествия
     */
    @Column(nullable = false)
    private Boolean apartment;

    /**
     * Страхование на случай осложнения беременности
     */
    @Column(nullable = false)
    private Boolean pregnancyComplication;
}
