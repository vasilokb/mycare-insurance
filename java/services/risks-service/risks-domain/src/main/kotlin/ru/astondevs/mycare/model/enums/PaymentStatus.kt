package ru.astondevs.mycare.model.enums

/**
 * Статус оплаты
 *
 * @author Azimov Ruslan
 */
enum class PaymentStatus(val description: String) {

    PAID("Оплачено"),
    PENDING("Ожидает оплаты"),
    FAILED("Неудачная оплата")
}
