package ru.astondevs.mycare.model.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author Mikhail Snikhovskii
 */
@AllArgsConstructor
@Getter
public enum UserType {

    INDIVIDUAL("Физическое лицо - пользователь услуг страховой компании"),
    COMPANY("Юридическое лицо - пользователь услуг страховой компании"),
    EMPLOYEE("Специалист - сотрудник страховой компании"),
    MODERATOR("Модератор системы - сотрудник страховой компании");
    private final String description;
}
