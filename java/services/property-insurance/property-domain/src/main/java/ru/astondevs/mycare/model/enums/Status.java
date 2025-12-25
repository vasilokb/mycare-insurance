package ru.astondevs.mycare.model.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Статус отправки сообщения
 *
 * @author Alexandr Vasilev
 */

@AllArgsConstructor
@Getter
public enum Status {
    PENDING("Ожидание"),
    SUCCESS("Успешная отправка"),
    ERROR("Ошибка отправки");
    private final String description;
}
