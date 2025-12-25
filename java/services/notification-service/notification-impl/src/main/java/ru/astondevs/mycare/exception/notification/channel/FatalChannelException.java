package ru.astondevs.mycare.exception.notification.channel;

import org.springframework.http.HttpStatus;
import ru.astondevs.mycare.starterexceptionhandler.exception.marker.LoggableAsError;

/**
 * Фатальная (non-retryable) ошибка канала отправки.
 * <p>
 * Сигнализирует, что отправка не удалась по необратимой
 * причине (e.g., 4xx, "Невалидный email").
 * Диспетчер должен поймать ее и выставить статус ERROR.
 * <p>
 * Реализует {@link LoggableAsError}, т.к. это фатальная
 * ошибка, требующая внимания.
 */
public class FatalChannelException extends RuntimeException
    implements LoggableAsError {

    public FatalChannelException(String message) {
        super(message);
    }

    public FatalChannelException(String message, Throwable cause) {
        super(message, cause);
    }

    /**
     * Возвращает 500 INTERNAL_SERVER_ERROR, т.к. с точки
     * зрения нашего сервиса - это внутренняя ошибка
     * обработки бизнес-логики (мы не смогли выполнить задачу).
     */
    @Override
    public HttpStatus getStatus() {
        return HttpStatus.INTERNAL_SERVER_ERROR;
    }
}
