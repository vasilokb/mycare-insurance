package ru.astondevs.mycare.model.enums

/**
 * Статус заявки
 *
 * @author Azimov Ruslan
 */
enum class InsuranceStatus(val description: String) {

    PENDING("На рассмотрении"),
    APPROVED("Одобрено"),
    CANCELLED("Отменено"),
    REJECTED("Отклонено")
}
