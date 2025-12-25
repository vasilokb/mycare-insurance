package ru.astondevs.mycare.model.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Представляет типы статусов заявки
 *
 * @author Valerii Remizov
 */
@AllArgsConstructor
@Getter
public enum ClaimStatus {
    APPROVED("Одобрено"),
    REJECTED("Отклонено");

    private final String description;
}
