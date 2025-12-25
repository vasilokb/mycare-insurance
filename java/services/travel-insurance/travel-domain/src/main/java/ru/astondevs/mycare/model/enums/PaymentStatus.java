package ru.astondevs.mycare.model.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Предоставляет статус оплаты
 *
 * @author Dmitrii Baltashov
 */
@Getter
@AllArgsConstructor
public enum PaymentStatus {

    PAID("Оплачено"),
    PENDING("Ожидает оплаты"),
    FAILED("Неудачная оплата");

    private final String description;
}
