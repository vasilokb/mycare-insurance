package ru.astondevs.mycare.model.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Статус Вакансии
 *
 * @author AlexeyRbnk
 */
@Getter
@AllArgsConstructor
public enum VacancyStatus {
    DRAFTED("Черновик"),
    PUBLISHED("Опубликована"),
    CLOSED("Закрыта");


    private final String description;
}
