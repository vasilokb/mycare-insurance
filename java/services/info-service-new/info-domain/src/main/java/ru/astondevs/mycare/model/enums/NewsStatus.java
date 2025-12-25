package ru.astondevs.mycare.model.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Enum-класс для описания статуса новости
 */
@Getter
@AllArgsConstructor
public enum NewsStatus {

    DRAFTED("Добавлен новостной черновик"),
    PUBLISHED("Новость опубликована"),
    EDITED("Опубликованная новость изменена"),
    DELETED("Запись удалена");

    private final String description;

}
