package ru.astondevs.mycare.model.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Предоставляет статус заявления на полис
 *
 * @author Victor Vityushov
 */
@Getter
@AllArgsConstructor
public enum InsuranceStatus {

    PENDING("На рассмотрении"),
    APPROVED("Одобрено"),
    CANCELLED("Отменено"),
    REJECTED("Отклонено");

    private final String description;
}
