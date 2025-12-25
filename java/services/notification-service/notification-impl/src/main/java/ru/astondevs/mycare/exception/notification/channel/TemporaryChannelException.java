package ru.astondevs.mycare.exception.notification.channel;

import org.springframework.http.HttpStatus;
import ru.astondevs.mycare.starterexceptionhandler.exception.marker.LoggableAsWarning;

/**
 * Временная (retryable) ошибка канала отправки.
 * <p>
 * Сигнализирует, что внешний сервис (e.g., Mailersend) недоступен (5xx).
 * Диспетчер должен поймать ее и выставить статус RETRY.
 * <p>
 * Реализует {@link LoggableAsWarning}, т.к. это штатная
 * ситуация для ретрая, а не фатальная ошибка.
 */
public class TemporaryChannelException extends RuntimeException
    implements LoggableAsWarning {

    public TemporaryChannelException(String message, Throwable cause) {
        super(message, cause);
    }

    /**
     * Возвращает 502 BAD_GATEWAY, т.к. мы выступаем в роли
     * шлюза к внешнему сервису, который недоступен.
     */
    @Override
    public HttpStatus getStatus() {
        return HttpStatus.BAD_GATEWAY;
    }
}
