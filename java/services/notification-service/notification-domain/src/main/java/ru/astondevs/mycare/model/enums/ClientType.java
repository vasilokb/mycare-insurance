package ru.astondevs.mycare.model.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * Тип клиента.
 * <p>
 * Имена констант (e.g., {@code INDIVIDUAL}) должны полностью совпадать со значениями, приходящими в
 * JSON-событиях, для корректной работы Jackson-десериализатора.
 * </p>
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
@Getter
@RequiredArgsConstructor
public enum ClientType {

    /**
     * Физическое лицо.
     */
    INDIVIDUAL("Физическое лицо"),

    /**
     * Представитель компании.
     */
    REPRESENTATIVE("Сотрудник компании"),

    /**
     * Представитель компании.
     */
    REPRESENTATIVE_ADMIN("Представитель компании");

    /**
     * Описание типа клиента.
     */
    private final String description;
}
