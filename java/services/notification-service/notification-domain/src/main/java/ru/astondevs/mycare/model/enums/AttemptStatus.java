package ru.astondevs.mycare.model.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * Финальный статус конкретной попытки отправки (для аудита
 * в {@link ru.astondevs.mycare.model.entity.NotificationAttempt}).
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
@Getter
@RequiredArgsConstructor
public enum AttemptStatus {

    /**
     * Попытка была успешно отправлена провайдеру канала
     * (e.g., MailerSend вернул 2xx).
     */
    SENT("Успешно отправлено"),

    /**
     * Провайдер канала вернул ошибку
     * (e.g., 4xx, 5xx, таймаут, невалидный email).
     */
    ERROR("Ошибка при отправке");

    /**
     * Описание статуса.
     */
    private final String description;
}
