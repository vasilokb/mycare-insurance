package ru.astondevs.mycare.model.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Предоставляет статус заявки
 *
 * @author Victor Vityushov
 */
@Getter
@AllArgsConstructor
public enum ClaimStatus {

    PENDING("На рассмотрении"),
    APPROVED("Одобрено"),
    CANCELLED("Отменено"),
    REJECTED("Отклонено"),
    CLARIFICATION("На уточнении");

    private final String description;
}
