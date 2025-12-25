package ru.astondevs.mycare.model.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Тип занятости - полная, частичная
 *
 * @author AlexeyRbnk
 */
@Getter
@AllArgsConstructor
public enum EmploymentType {
    FULL_TIME("Полная занятость"),
    PART_TIME("Частичная занятость");

    private final String description;
}
