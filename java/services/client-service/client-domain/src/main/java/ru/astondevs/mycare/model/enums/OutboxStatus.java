package ru.astondevs.mycare.model.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Статус события в таблице outbox
 */
@Getter
@AllArgsConstructor
public enum OutboxStatus {

    /**
     * Событие ожидает обработки (отправки). Debezium отслеживает события с этим статусом.
     */
    PENDING("в ожидании"),

    /**
     * Событие было успешно отправлено.
     */
    SENT("отправлено"),

    /**
     * Произошла ошибка при отправке события.
     */
    FAILED("отклонено");

    /**
     * Описание статуса.
     */
    private final String description;
}
