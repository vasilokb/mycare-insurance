
package ru.astondevs.mycare.model.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum OperatingMode {
    OFFICE_WORK("Работа в офисе"),
    WORK_IS_REMOTE("Работа удаленно"),
    HYBRID("Гибрид");

    private final String description;
}
