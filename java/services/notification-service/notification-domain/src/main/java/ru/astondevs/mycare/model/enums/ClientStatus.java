package ru.astondevs.mycare.model.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * Статус клиента
 * <p>
 * Перечисление для представления пола пользователя в системе
 * </p>
 *
 * @author Aleksandr Zuev
 * @since 1.0.0
 */
@Getter
@RequiredArgsConstructor
public enum ClientStatus {
    ACTIVE("Активный аккаунт"),
    INACTIVE("Отключенный аккаунт"),
    BLOCKED("Заблокированный аккаунт"),
    EXPIRED("Аккаунт с истекшим сроком");

    private final String description;
}
