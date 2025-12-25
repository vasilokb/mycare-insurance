package ru.astondevs.mycare.model.enums


/**
 * Представляет типы статусов страхования
 *
 * @author Vladislav Averin
 */
enum class InsuranceStatus(val description: String) {

    PENDING("На рассмотрении"),
    APPROVED("Одобрено"),
    CANCELLED("Отменено"),
    REJECTED("Отклонено");
}
