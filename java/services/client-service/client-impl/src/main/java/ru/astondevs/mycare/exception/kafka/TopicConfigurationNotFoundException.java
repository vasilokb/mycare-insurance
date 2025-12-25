package ru.astondevs.mycare.exception.kafka;

import org.springframework.http.HttpStatus;
import ru.astondevs.mycare.starterexceptionhandler.exception.marker.LoggableAsError;
import ru.astondevs.mycare.starterexceptionhandler.exception.marker.HasHttpStatus;

public class TopicConfigurationNotFoundException extends RuntimeException
        implements LoggableAsError {

    public TopicConfigurationNotFoundException(String message) {
        super(message);
    }

    /**
     * {@inheritDoc}
     * <p>
     * Реализует обязательный метод из интерфейса {@link HasHttpStatus}.
     *
     * @return {@link HttpStatus#INTERNAL_SERVER_ERROR} (500), так как
     * это ошибка инициализации сервера.
     */
    @Override
    public HttpStatus getStatus() {
        return HttpStatus.INTERNAL_SERVER_ERROR;
    }
}