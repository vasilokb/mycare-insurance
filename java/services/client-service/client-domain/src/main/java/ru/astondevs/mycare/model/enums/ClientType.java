package ru.astondevs.mycare.model.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author Mikhail Snikhovskii
 */
@AllArgsConstructor
@Getter
public enum ClientType {

    INDIVIDUAL("Физическое лицо - пользователь услуг страховой компании"),
    REPRESENTATIVE("Представитель"),
    REPRESENTATIVE_ADMIN("Админ представителя");

    private final String description;
}
