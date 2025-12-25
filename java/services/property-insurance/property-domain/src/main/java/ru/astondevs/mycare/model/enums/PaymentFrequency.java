package ru.astondevs.mycare.model.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Представляет частоту платежей
 *
 * @author Egor Chagorov
 */
@AllArgsConstructor
@Getter
public enum PaymentFrequency {

    ONCE_IN_MONTH("Оплата раз в месяц"),
    ONCE_IN_THREE_MONTHS("Оплата раз в 3 месяца"),
    ONCE_IN_SIX_MONTHS("Оплата раз в 6 месяцев"),
    ONCE_IN_TWELVE_MONTHS("Оплата раз в 12 месяцев");

    private final String description;
}
