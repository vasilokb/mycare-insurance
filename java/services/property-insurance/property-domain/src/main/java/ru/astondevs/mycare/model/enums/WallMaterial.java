package ru.astondevs.mycare.model.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Материал из которого преимущественно стостоит объект недвижимости
 *
 * @author Alexandr Vasilev
 */
@AllArgsConstructor
@Getter
public enum WallMaterial {
    WOODEN("Деревянное"),
    BRICK("Кирпич"),
    FERROCONCRETE("Железобетон"),
    MIXED("Смешанное");
    private final String description;
}
