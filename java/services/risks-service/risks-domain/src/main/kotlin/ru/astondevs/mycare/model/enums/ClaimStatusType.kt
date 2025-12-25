package ru.astondevs.mycare.model.enums

/**
 * Статус заявки
 *
 * @author Aleksandr Bratchin
 */
enum class ClaimStatusType(val description: String) {

    PENDING("На рассмотрении"),
    APPROVED("Одобрено"),
    CANCELLED ("Отменено"),
    REJECTED ("Отклонено"),
}
