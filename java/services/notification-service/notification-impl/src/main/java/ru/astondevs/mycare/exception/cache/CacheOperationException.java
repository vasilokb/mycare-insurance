package ru.astondevs.mycare.exception.cache;

import org.springframework.http.HttpStatus;
import ru.astondevs.mycare.starterexceptionhandler.exception.marker.LoggableAsError;

/**
 * Исключение, сигнализирующее о сбое при работе с инфраструктурой кэширования (Redis).
 * <p>
 * Выбрасывается, когда невозможно выполнить операцию записи или инвалидации,
 * что в контексте транзакционных методов требует отката транзакции.
 * <p>
 * Реализует {@link LoggableAsError} для корректной обработки глобальным хендлером.
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
public class CacheOperationException extends RuntimeException implements LoggableAsError {

    public CacheOperationException(String message, Throwable cause) {
        super(message, cause);
    }

    /**
     * Возвращает 500 INTERNAL_SERVER_ERROR.
     * Сбой кэша при операции записи (Write-Through или Invalidation) — это
     * внутренняя ошибка системы, не позволяющая завершить бизнес-операцию консистентно.
     */
    @Override
    public HttpStatus getStatus() {
        return HttpStatus.INTERNAL_SERVER_ERROR;
    }
}
