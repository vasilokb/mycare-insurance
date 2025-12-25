package ru.astondevs.mycare.model.enums

/**
 * Материал из которого преимущественно стостоит объект недвижимости
 * @author Vladislav Averin
 */
enum class WallMaterial(val description: String) {
    WOODEN("Деревянное"),
    BRICK("Кирпич"),
    FERROCONCRETE("Железобетон"),
    MIXED("Смешанное");
}
