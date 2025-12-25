package ru.astondevs.mycare.exception.notification.rule;

import org.springframework.http.HttpStatus;
import ru.astondevs.mycare.starterexceptionhandler.exception.marker.LoggableAsError;

/**
 * Фатальная (non-retryable) ошибка обработки правил или payload.
 * <p>
 * Сигнализирует, что JSON-конфигурация (в {@code TemplateSelectionRule}) или
 * JSON-данные (в {@code NotificationTask.eventPayload}) повреждены.
 * <p>
 * Диспетчер должен поймать это исключение и выставить статус ERROR.
 * <p>
 * Реализует {@link LoggableAsError} для интеграции
 * с {@code starterexceptionhandler}.
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
public class RuleProcessingException extends RuntimeException
    implements LoggableAsError {

    public RuleProcessingException(String message) {
        super(message);
    }

    public RuleProcessingException(String message, Throwable cause) {
        super(message, cause);
    }

    /**
     * Возвращает {@link HttpStatus#INTERNAL_SERVER_ERROR}, так как
     * это ошибка конфигурации или данных на стороне сервера.
     */
    @Override
    public HttpStatus getStatus() {
        return HttpStatus.INTERNAL_SERVER_ERROR;
    }
}
