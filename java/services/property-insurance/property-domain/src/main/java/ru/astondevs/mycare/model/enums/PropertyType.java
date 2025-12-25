package ru.astondevs.mycare.model.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Представляет типы нежилых помещейний
 *
 * @author Azimov Ruslan
 */
@AllArgsConstructor
@Getter
public enum PropertyType {
    HOUSE_PROPERTY("Дом"),
    APARTMENT_PROPERTY("Квартира"),
    BUILDING_PROPERTY("Здание"),
    COMMERCIAL_PROPERTY("Коммерческая недвижимость");
    private final String description;
}
