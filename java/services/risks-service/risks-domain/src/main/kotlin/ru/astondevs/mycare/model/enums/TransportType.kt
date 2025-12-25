package ru.astondevs.mycare.model.enums

/**
 * Тип транспорта для доставки
 *
 * @author Azimov Ruslan
 */
enum class TransportType(val description: String) {

    RAILWAY("Железнодоржный"),
    AIR("Воздушный"),
    AUTOMOBILE("Автомобильный"),
    COMBINED("Комбинированный")
}
