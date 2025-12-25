package ru.astondevs.mycare.model.enums

/**
 * Тип объекта
 *
 * @author Azimov Ruslan
 */
enum class ConstructionType(val description: String) {

    AN_OBJECT_OF_UNFINISHED_CONSTRUCTION("Объект незавершенного строительства"),
    CONSTRUCTION_SITES("Стройплощадки"),
    RESIDENTIAL_BUILDINGS("Жилые здания"),
    NON_RESIDENTIAL_BUILDINGS("не жилые здания")
}
