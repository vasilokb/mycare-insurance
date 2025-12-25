package ru.astondevs.mycare.util;

import lombok.AllArgsConstructor;

/**
 * Перечисление с текстовыми константами
 *
 * @author Egor Chagorov
 */
@AllArgsConstructor
public enum TextConstants {

    COMPANY_NOT_FOUND("Компания не найдена"),
    AUTHORITY_NOT_FOUND("Документ-основание не найден"),
    INDIVIDUAL_NOT_FOUND("Физ.лицо не найдено"),
    CLIENT_NOT_FOUND("Застрахованный клиент не найден"),
    AUTHORITY_NOT_UPDATED("Документ-основание не обновлен"),
    PERSON_FOR_CONTACT_NOT_FOUND("Контактное лицо не найдено"),
    COMPANY_NOT_UPDATED("Данные компании не обновлены"),
    ADDRESS_NOT_UPDATED("Адрес компании не обновлен");

    private final String description;

    public String get() {
        return description;
    }
}
