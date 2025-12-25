package ru.astondevs.mycare.model.enums

/**
 * Периодичность платежей по полису
 *
 * @author Azimov Ruslan
 */
enum class PaymentFrequency(val description: String) {

    ONCE_IN_MONTH("Раз в месяц"),
    ONCE_IN_THREE_MONTHS("Раз в три месяца"),
    ONCE_IN_SIX_MONTHS("Раз в пол года"),
    ONCE_IN_TWELVE_MONTHS("Раз в год")
}
