package ru.astondevs.mycare.model.enums

/**
 * Программа страхования
 *
 * @author Vladislav Averin
 */
enum class Program(val description: String) {
    BASE("Базовая"),
    COMPLETE("Полная"),
    MAX("Максимальная");
}
