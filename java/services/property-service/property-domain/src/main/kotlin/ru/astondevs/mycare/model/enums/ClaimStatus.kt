package ru.astondevs.mycare.model.enums

/**
 * Представляет типы статусов заявки
 *
 * @author Vladislav Averin
 */
enum class ClaimStatus(val description: String) {
    APPROVED("Одобрено"),
    REJECTED("Отклонено");
}
