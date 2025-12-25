package ru.astondevs.mycare.model.enums

/**
 * Статус отправки сообщения
 *
 * @author Vladislav Averin
 */
enum class Status(val description: String) {
    PENDING("Ожидание"),
    SUCCESS("Успешная отправка"),
    ERROR("Ошибка отправки");
}
