package ru.astondevs.mycare.util.constants

/***
 * Описывает текст ошибок для исключений
 *
 * @author Artyom Karpuk
 */
enum class ExceptionMessage(val value: String) {
    AGREEMENT_NOT_FOUND("Договор {0} не найден"),
    AGREEMENT_NOT_FOUND_BY_COMPANY("Договор для компании с ID {0} не найден"),
    CLAIM_NOT_FOUND("Заявление на выплату {0} не найден"),
    INSURANCE_NOT_FOUND_BY_AGREEMENT_ID("Страховка с ID договора {0} не найдена"),
    INSURANCE_NOT_FOUND("Отсутствует ID договора"),
    CARGO_NOT_FOUND_BY_INSURANCE_ID("Груз со страховкой с ID {0} не найден"),
    CLAIM_NOT_FOUND_BY_COMPANY_ID("Заявления на выплату от компании с ID {0} не найдены"),
    CONSTRUCTION_INSTALLATION_NOT_FOUND_BY_INSURANCE_ID("Строительно-монтажные работы" +
            " со страховкой с ID {0} не найдены")
}