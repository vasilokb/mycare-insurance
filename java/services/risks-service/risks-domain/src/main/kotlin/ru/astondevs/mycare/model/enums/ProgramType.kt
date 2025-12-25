package ru.astondevs.mycare.model.enums

/**
 * Тип программы страхования рисков
 *
 * @author Azimov Ruslan
 */
enum class ProgramType(val prefix: Int, val description: String) {

    CONSTR(1, "Страхование строительно-монтажных работ"),
    CARGO(2, "Страхование грузов");

    companion object {
        fun fromValue(value: Int): ProgramType? {
            return entries.find { it.prefix == value }
        }
    }
}
