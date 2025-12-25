package ru.astondevs.mycare.model.enums

/**
 * Тип груза
 *
 * @author Azimov Ruslan
 */
enum class CargoType(val description: String) {

    STANDART("Стандартный"),
    OVERSIZED("Негабаритный"),
    PERISHABLE("Скоропортящийся"),
    DANGEROUS("Опасный")
}
