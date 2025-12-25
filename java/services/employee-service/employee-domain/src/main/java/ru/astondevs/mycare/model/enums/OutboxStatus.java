package ru.astondevs.mycare.model.enums;


import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Перечисление, описывающее технический статус доставки события из таблицы Outbox.
 *
 * @author Ivan Sakharov
 * @since 11/29/2025
 */

@Getter
@AllArgsConstructor
public enum OutboxStatus {

    /**
     * Событие ожидает обработки.
     * Debezium отслеживает события с этим статусом.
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

