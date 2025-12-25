package ru.astondevs.mycare.model.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * График - гибкий, сменный, стандартный
 *
 * @author AlexeyRbnk
 */
@Getter
@AllArgsConstructor
public enum ScheduleType {
    FLEXIBLE("Гибкий график"),
    SHIFT("Сменный график"),
    STANDARD("Стандартный график");

    private final String description;
}
