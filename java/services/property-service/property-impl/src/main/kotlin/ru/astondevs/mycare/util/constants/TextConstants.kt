package ru.astondevs.mycare.util.constants


/**
 * Перечисление с текстовыми константами.
 *
 * @author Filipp Stavcev
 */
enum class TextConstants(val description: String) {
    THE_APPLICATION_WAS_NOT_FOUND_OR_DOES_NOT_BELONG_TO_THIS_AGREEMENT(
        "Заявка не найдена или не принадлежит данному договору"
    ),
    PROPERTY_INSURANCE_NOT_FOUND("Список заявок не найден"),
    CLAIM_NOT_FOUND("Заявка не найдена"),
    AGREEMENT_NOT_FOUND("Полис страхования не найден"),
    ADDRESS_NOT_FOUND("Адрес не найден"),
    APARTMENT_PROPERTY_NOT_FOUND(
        """
        Разновидность недвижимости для квартир не найдена
        
        """.trimIndent()
    ),
    HOUSE_PROPERTY_NOT_FOUND(
        """
        Разновидность недвижимости для домов не найдена
        
        """.trimIndent()
    ),
    BUILDING_PROPERTY_NOT_FOUND(
        """
        Разновидность недвижимости для зданий не найдена
        
        """.trimIndent()
    ),
    COMMERCIAL_PROPERTY_NOT_FOUND(
        """
        Разновидность коммерческого обхекта не найдена
        
        """.trimIndent()
    ),
    INSURANCE_NOT_FOUND_BY_INDIVIDUAL_ID_AND_TYPE(
        "Заявления на страхование пользователя по id=%s и типу недвижимости «%s» не найдено"
    );

}
