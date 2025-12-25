package ru.astondevs.mycare.service.constants;

import lombok.AllArgsConstructor;

@AllArgsConstructor
public enum TextConstants {

    INVALID_DATA("Получены некорректные данные"),
    REGISTRATION_SUCCESS_SUBJECT("Регистрация прошла успешно"),
    REGISTRATION_SUCCESS_BODY(
        ", вы были успешно зарегистрированы, приятного пользования нашим сервисом"),
    INSURANCE_EXPIRATION_SUBJECT("Заканчивается срок действия полиса"),
    INSURANCE_EXPIRATION_BODY(
        ", напоминаем вам, что срок действия вашего страхового полиса заканчивается ");

    private final String description;

    public String get() {
        return description;
    }
}
