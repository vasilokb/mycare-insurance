package ru.astondevs.mycare.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Типы телефонов
 *
 * @author Filipp Stavcev
 */
@Getter
@AllArgsConstructor
public enum PhoneType {

    MOBILE("Мобильный телефон."),
    HOME("Домашний телефон."),
    WORK("Рабочий телефон."),
    MAIN("Основной телефон."),
    FAX("Факс.");

    private final String description;
}
