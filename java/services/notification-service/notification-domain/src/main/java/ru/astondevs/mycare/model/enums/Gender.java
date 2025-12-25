package ru.astondevs.mycare.model.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * Пол пользователя.
 * <p>
 * Перечисление для представления пола пользователя в системе
 * </p>
 *
 * @author Aleksandr Zuev
 * @since 1.0.0
 */
@Getter
@RequiredArgsConstructor
public enum Gender {
    MALE("Мужской"),
    FEMALE("Женский");

    private final String description;
}
