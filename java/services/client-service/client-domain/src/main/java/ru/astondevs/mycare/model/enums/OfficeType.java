package ru.astondevs.mycare.model.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum OfficeType {
    MAIN("Главный"),
    SECONDARY("Филиал");

    private final String description;
}
