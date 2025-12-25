package ru.astondevs.mycare.model.enums


/**
 * Представляет статус оплаты
 *
 * @author Vladislav Averin
 */
enum class PaymentStatus(val description: String) {
    PAID("Оплачен"),
    PENDING("На рассмотрении"),
    FAILED("Не удалось");
}
