package ru.astondevs.mycare.model.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Предоставляет статус оплаты
 *
 * @author Nazar Darvesh
 */
@Getter
@AllArgsConstructor
public enum Status {

    PENDING("Ожидание"),
    SUCCESS("Успешная отправка"),
    ERROR("Ошибка отправки");

    private final String description;
}
