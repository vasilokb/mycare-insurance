package ru.astondevs.mycare.exception.kafka;

import org.springframework.http.HttpStatus;
import ru.astondevs.mycare.starterexceptionhandler.exception.marker.LoggableAsError;

/**
 * Исключение, выбрасываемое при отсутствии заголовка 'outbox_id'
 * в сообщении Kafka, что делает невозможным подтверждение события.
 * <p>
 * Это исключение используется в {@link ru.astondevs.mycare.consumer.outbox.OutboxEventAcknowledger}
 * для обработки критических ошибок при подтверждении событий из outbox.
 * <p>
 * При выбрасывании этого исключения Kafka автоматически перенаправляет
 * сообщение в Dead Letter Queue (DLT) согласно настройкам консьюмера.
 *
 * @see ru.astondevs.mycare.consumer.outbox.OutboxEventAcknowledger
 */
public class MissingOutboxIdException extends RuntimeException implements
        LoggableAsError {

    /**
     * Создает новое исключение с указанным сообщением.
     *
     * @param message описание ошибки
     */
    public MissingOutboxIdException(String message) {
        super(message);
    }

    /**
     * Возвращает HTTP статус для этого исключения.
     * Используется системой обработки исключений для формирования ответа.
     *
     * @return HTTP статус {@code INTERNAL_SERVER_ERROR} (500)
     */
    @Override
    public HttpStatus getStatus() {
        return HttpStatus.INTERNAL_SERVER_ERROR;
    }
}
