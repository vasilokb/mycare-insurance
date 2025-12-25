package ru.astondevs.mycare.exception.kafka;


import org.springframework.http.HttpStatus;
import ru.astondevs.mycare.starterexceptionhandler.exception.marker.LoggableAsError;

/**
 * Исключение, выбрасываемое в случае отсутствия обязательного идентификатора Outbox-записи
 * во входящем сообщении или событии (обычно в заголовках Kafka).
 * <p>
 * Данная ошибка указывает на нарушение контракта обмена данными: потребитель ожидает,
 * что каждое сообщение содержит ID, но продюсер его не передал.
 * <p>
 * Особенности:
 * <ul>
 * <li>Является {@link RuntimeException}, так как указывает на программную ошибку или нарушение целостности данных.</li>
 * <li>Маркируется интерфейсом {@link LoggableAsError}, что обеспечивает логирование на уровне ERROR.</li>
 * <li>Приводит к ответу со статусом {@link HttpStatus#INTERNAL_SERVER_ERROR} (500).</li>
 * </ul>
 *
 * @author Ivan Sakharov
 * @since 12/18/2025
 */

public class MissingOutboxIdException extends RuntimeException
    implements LoggableAsError {

    public MissingOutboxIdException(String message) {
        super(message);
    }

    @Override
    public HttpStatus getStatus() {
        return HttpStatus.INTERNAL_SERVER_ERROR;
    }
}
