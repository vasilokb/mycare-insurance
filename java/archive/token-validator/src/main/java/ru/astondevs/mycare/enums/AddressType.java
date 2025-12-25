package ru.astondevs.mycare.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Тип адреса
 *
 * @author Filipp Stavcev
 */
@Getter
@AllArgsConstructor
public enum AddressType {

    LEGAL("Юридический адрес."),
    FACT("Фактический адрес."),
    PRODUCTION("Адрес производства."),
    REGISTRATION("Адрес регистрации по месту жительства."),
    RESIDENCE("Адрес фактического проживания.");

    private final String description;
}
