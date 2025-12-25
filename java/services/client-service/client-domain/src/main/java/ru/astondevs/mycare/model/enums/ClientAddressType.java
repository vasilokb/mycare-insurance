package ru.astondevs.mycare.model.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ClientAddressType {
    REGISTRATION("Адрес регистрации"),
    RESIDENCE("Адрес проживания");

    private final String description;
}
