package ru.astondevs.mycare.model.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Предоставляет периодичность платежей по полису
 *
 * @author Victor Vityushov
 */
@Getter
@AllArgsConstructor
public enum PaymentFrequency {

    ONCE_IN_MONTH("Раз в месяц"),
    ONCE_IN_THREE_MONTHS("Раз в 3 месяца"),
    ONCE_IN_SIX_MONTHS("Раз в 6 месяцев"),
    ONCE_IN_TWELVE_MONTHS("Раз в 12 месяцев");

    private final String description;
}
