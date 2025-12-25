package ru.astondevs.mycare.model.enums

/**
 * Представляет типы нежилых помещейний
 *
 * @author Vladislav Averin
 */
enum class PropertyType(val description: String) {
    HOUSE_PROPERTY("Дом"),
    APARTMENT_PROPERTY("Квартира"),
    BUILDING_PROPERTY("Здание"),
    COMMERCIAL_PROPERTY("Коммерческая недвижимость");
}
