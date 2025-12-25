package ru.astondevs.mycare.exception.kafka;


import org.springframework.http.HttpStatus;
import ru.astondevs.mycare.event.DomainEvent;
import ru.astondevs.mycare.starterexceptionhandler.exception.marker.HasHttpStatus;
import ru.astondevs.mycare.starterexceptionhandler.exception.marker.LoggableAsError;

/**
 * Системное Runtime-исключение, выбрасываемое при критической ошибке сериализации
 * {@link DomainEvent} в JSON.
 * <p>
 *
 * @author Ivan Sakharov
 * @since 11/29/2025
 */

public class EventSerializationException extends RuntimeException implements LoggableAsError {

    public EventSerializationException(String message, Throwable throwable) {
        super(message, throwable);
    }

    /**
     * {@inheritDoc}
     * <p>
     * Реализует обязательный метод из интерфейса {@link HasHttpStatus}.
     *
     * @return {@link HttpStatus#INTERNAL_SERVER_ERROR} (500).
     */
    @Override
    public HttpStatus getStatus() {
        return HttpStatus.INTERNAL_SERVER_ERROR;
    }
}
