package ru.astondevs.mycare.model.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * Период блокировки пользователя
 *
 * @author Igor Borzenkov
 */
@Getter
@RequiredArgsConstructor
public enum BlockingPeriod {
    MONTH("блокировка на один месяц"),
    YEAR("блокировка на один год"),
    INDEFINITELY("бессрочная блокировка");

    private final String description;
}

