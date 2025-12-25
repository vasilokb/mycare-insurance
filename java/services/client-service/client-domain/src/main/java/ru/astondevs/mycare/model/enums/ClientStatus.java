package ru.astondevs.mycare.model.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ClientStatus {
    ACTIVE("Активный аккаунт"),
    INACTIVE("Отключенный аккаунт"),
    BLOCKED("Заблокированный аккаунт"),
    EXPIRED("Аккаунт с истекшим сроком");

    private final String description;
}
