package ru.astondevs.mycare.model.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum Role {
    REPRESENTATIVE("Работник компании клиента"),
    REPRESENTATIVE_ADMIN("Представитель компании клиента");

    private final String description;
}
