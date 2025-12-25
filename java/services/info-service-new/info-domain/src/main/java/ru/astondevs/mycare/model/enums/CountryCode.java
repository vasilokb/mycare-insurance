package ru.astondevs.mycare.model.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum CountryCode {
    RUSSIA("+7"),
    BELARUS("+375"),
    USA("+1"),
    CANADA("+1"),
    UK("+44"),
    GERMANY("+49"),
    JAPAN("+81");

    private final String code;
}
