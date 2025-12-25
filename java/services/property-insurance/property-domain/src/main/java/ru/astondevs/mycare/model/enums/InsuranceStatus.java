package ru.astondevs.mycare.model.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Представляет типы статусов страхования
 *
 * @author Egor Chagorov
 */
@AllArgsConstructor
@Getter
public enum InsuranceStatus {

    PENDING("На рассмотрении"),
    APPROVED("Одобрено"),
    CANCELLED("Отменено"),
    REJECTED("Отклонено");

    private final String description;
}
