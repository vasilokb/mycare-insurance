package ru.astondevs.mycare.model.enums

/**
 * Тип риска
 *
 * @author Azimov Ruslan
 */
enum class RiskTypeConstruction(val description: String) {

    BASIC("Базовый"),
    COMPREHENSIVE("Полный"),
    MAXIMUM("Максимальный")
}
