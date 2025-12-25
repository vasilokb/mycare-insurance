package ru.astondevs.mycare.model.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Программа страхования
 *
 * @author Pavel Zhykhar
 */
@AllArgsConstructor
@Getter
public enum Program {

    BASE("Базовая"),
    COMPLETE("Полная"),
    MAX("Максимальная");

    private final String description;
}
