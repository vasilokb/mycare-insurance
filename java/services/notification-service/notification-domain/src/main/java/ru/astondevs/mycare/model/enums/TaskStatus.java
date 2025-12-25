package ru.astondevs.mycare.model.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * Определяет жизненный цикл задачи на отправку уведомления
 * {@link ru.astondevs.mycare.model.entity.NotificationTask}.
 * @author Ivan Sergienko
 * @since 1.0.0
 */
@Getter
@RequiredArgsConstructor
public enum TaskStatus {

    /**
     * Задача создана и ожидает обработки Диспетчером.
     * Начальное состояние.
     */
    PENDING("Ожидает обработки"),

    /**
     * Задача захвачена Диспетчером и в данный момент обрабатывается
     * Процессором (выполняется I/O вызов).
     */
    PROCESSING("В обработке"),

    /**
     * Задача успешно обработана по всем каналам.
     * Финальное успешное состояние.
     */
    COMPLETED("Обработка завершена"),

    /**
     * При обработке произошла временная ошибка (e.g., таймаут сети).
     * Задача будет повторно захвачена Диспетчером, когда
     * {@code nextRetryAt} станет <= {@code now()}.
     */
    RETRY("Ожидает повторной попытки"),

    /**
     * Произошла фатальная, неисправимая ошибка (e.g., невалидный email,
     * исчерпаны все попытки).
     * Финальное неуспешное состояние.
     */
    ERROR("Фатальная ошибка");

    /**
     * Описание статуса.
     */
    private final String description;
}
