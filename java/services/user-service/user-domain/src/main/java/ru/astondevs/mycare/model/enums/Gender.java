package ru.astondevs.mycare.model.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author Mikhail Snikhovskii
 */
@AllArgsConstructor
@Getter
public enum Gender {
    MALE("Мужской"),
    FEMALE("Женский");

    private final String description;
}
