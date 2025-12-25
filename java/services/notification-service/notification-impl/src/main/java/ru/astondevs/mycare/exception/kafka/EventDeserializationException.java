package ru.astondevs.mycare.exception.kafka;

import org.springframework.http.HttpStatus;
import ru.astondevs.mycare.starterexceptionhandler.exception.marker.LoggableAsError;

/**
 * Кастомное непроверяемое (Runtime) исключение,
 * сигнализирующее о фатальной ошибке
 * десериализации (Poison Pill).
 *
 * <p>Это исключение выбрасывается консьюмером
 * (e.g., {@code InsuranceApplicationEventConsumer}),
 * когда {@link com.fasterxml.jackson.databind.ObjectMapper}
 * не может распарсить "сырой" JSON-payload в DTO.</p>
 *
 * <p>Оно является {@link RuntimeException}, чтобы
 * {@code DefaultErrorHandler} мог его поймать,
 * откатить транзакцию и отправить "отравленное" сообщение в DLT (Dead Letter Topic),
 * а не блокировать партицию бесконечными ретраями.</p>
 *
 * <p>Реализует {@link LoggableAsError} для интеграции
 * с {@code starterexceptionhandler}.</p>
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
public class EventDeserializationException extends RuntimeException
    implements LoggableAsError {

    public EventDeserializationException(String message, Throwable throwable) {
        super(message, throwable);
    }

    /**
     * @return {@link HttpStatus#INTERNAL_SERVER_ERROR},
     * так как это внутренняя, неожиданная ошибка
     * обработки данных.
     */
    @Override
    public HttpStatus getStatus() {
        return HttpStatus.INTERNAL_SERVER_ERROR;
    }
}
