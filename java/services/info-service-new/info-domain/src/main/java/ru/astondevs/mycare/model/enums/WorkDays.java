package ru.astondevs.mycare.model.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.ToString;

import java.util.List;


/**
 * Рабочий график
 *
 * @author Ruslan Radevich
 */

@Getter
@RequiredArgsConstructor
@ToString
public enum WorkDays {
    SIX_ONE("6/1", List.of("Понедельник", "Вторник", "Среда", "Четверг", "Пятница", "Суббота"), List.of("Воскресенье")),
    FIVE_TWO("5/2", List.of("Понедельник", "Вторник", "Среда", "Четверг", "Пятница"), List.of("Суббота", "Воскресенье"));

    private final String scheduleName;
    private final List<String> workDays;
    private final List<String> daysOff;

}
