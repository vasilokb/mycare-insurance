package ru.astondevs.mycare.model.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Географическое расположение
 *
 * @author Pavel Zhykhar
 */
@AllArgsConstructor
@Getter
public enum Geography {

    CITY_CENTER("Центр города"),
    SUBURB("Пригород"),
    OUTSKIRTS("Окраина города"),
    REMOTE_AREA("Удаленные районы");

    private final String description;
}
