package ru.astondevs.mycare.model.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Представляет статус оплаты
 *
 * @author Egor Chagorov
 */
@AllArgsConstructor
@Getter
public enum PaymentStatus {

    PAID("Оплачен"),
    PENDING("На рассмотрении"),
    FAILED("Не удалось");

    private final String description;
}
