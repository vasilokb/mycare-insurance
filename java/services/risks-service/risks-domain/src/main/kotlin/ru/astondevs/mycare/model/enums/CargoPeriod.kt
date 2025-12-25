package ru.astondevs.mycare.model.enums

/**
 * Переодичность грузоперевозок
 *
 * @author Azimov Ruslan
 */
enum class CargoPeriod(val description: String) {

    ONE_TIME("Разовая"),
    MANY_TIME("постоянная")
}
