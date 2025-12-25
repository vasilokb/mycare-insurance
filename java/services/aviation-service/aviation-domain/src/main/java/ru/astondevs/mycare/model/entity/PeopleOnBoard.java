package ru.astondevs.mycare.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.math.BigDecimal;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Страхование людей на борту
 *
 * @author Ruslan Radevich
 */
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PeopleOnBoard {

    /**
     * id людей на борту
     */
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID peopleOnBoardId;

    /**
     * Количество членов экипажа на борту
     */
    @Column(nullable = false)
    private Integer crewCount;

    /**
     * Страховая сумма, приходящая на 1 члена экипажа
     */
    @Column(nullable = false)
    private BigDecimal amountOneCrew;

    /**
     * Колличество пассажирских мест
     */
    @Column(nullable = false)
    private Integer passengersCount;

    /**
     * Сумма страхового покрытия для членов экипажа
     */
    @Column(nullable = false)
    private BigDecimal amountOnePass;

    /**
     * Страхование личных вещей
     */
    private Boolean personalItems;

    /**
     * Страхование расходов на неотложную медицинскую помощь
     */
    private Boolean medicalExpenses;
}
