package ru.astondevs.mycare.model.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum DocumentStatus {
    ACTIVE("Активен"),
    INACTIVE("Неактивен"),
    PENDING("На проверке"),
    EXPIRED("Истек срок действия");

    private final String description;
}
