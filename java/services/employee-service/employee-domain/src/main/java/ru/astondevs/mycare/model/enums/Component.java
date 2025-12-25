package ru.astondevs.mycare.model.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum Component {
    BANK("Банк"),
    INSURANCE("Страхование"),
    ADMIN("Администратор");

    private final String description;
}