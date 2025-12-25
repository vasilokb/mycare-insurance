package ru.astondevs.mycare.model.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Представляет цель полета.
 *
 * @author Ruslan Radevich
 */
@Getter
@AllArgsConstructor
public enum FlightPurpose {

    AON("авиация общего назначения"),
    AWORK("авиаработы"),
    COMMERC("коммерческие перевозки"),
    TRAIN("учебно-тренировочные полёты");

    private final String description;
}

