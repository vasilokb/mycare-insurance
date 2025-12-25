package ru.astondevs.mycare.model.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Предоставляет выбранный тариф
 *
 * @author Dmitrii Baltashov
 */
@AllArgsConstructor
@Getter
public enum InsuranceType {

    BASIC("Базовая", 1),
    CLASSIC ("Полная", 2),
    MAXIMUM("Максимальная", 3);

    private final String description;
    private final Integer agreementNumber;
}
