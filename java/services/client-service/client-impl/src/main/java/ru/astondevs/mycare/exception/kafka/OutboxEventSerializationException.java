package ru.astondevs.mycare.exception.kafka;

/**
 * Ошибка сериализации доменного события перед сохранением в outbox.
 */
public class OutboxEventSerializationException extends RuntimeException {

    public OutboxEventSerializationException(String message, Throwable cause) {
        super(message, cause);
    }
}
