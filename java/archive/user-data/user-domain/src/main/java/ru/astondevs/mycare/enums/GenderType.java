package ru.astondevs.mycare.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Тип пола
 *
 * @author Filipp Stavcev
 */
@Getter
@AllArgsConstructor
public enum GenderType {

    FEMALE("Женский пол."),
    MALE("Мужской пол.");

    private final String description;
}
