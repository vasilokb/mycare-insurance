package ru.astondevs.mycare.model.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum NumberType {
    PERSONAL_PHONE("Личный телефон"),
    WORKER_PHONE("Рабочий телефон"),
    EMERGENCY_PHONE("Экстренный телефон");

    private final String description;
}
