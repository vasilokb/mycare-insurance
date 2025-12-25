package ru.astondevs.mycare.starterexceptionhandler.service.impl;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import ru.astondevs.mycare.starterexceptionhandler.exception.marker.LoggableAsError;
import ru.astondevs.mycare.starterexceptionhandler.exception.marker.LoggableAsWarning;
import ru.astondevs.mycare.starterexceptionhandler.service.ErrorLogEnricher;
import static net.logstash.logback.argument.StructuredArguments.keyValue;

/**
 * Реализация сервиса обогащения логов с динамическим определением уровня логирования.
 * <p>
 * Класс принимает решение о том, использовать уровень {@code ERROR} или {@code WARN},
 * основываясь на HTTP-статусе ответа и наличии маркерных интерфейсов у исключения.
 * Это позволяет снизить зашумленность логов ошибок (например, алерт на 404).
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
@Slf4j
public class DefaultErrorLogEnricher implements ErrorLogEnricher {

    /**
     * Обогащает лог информацией об ошибке, выбирая подходящий уровень логирования.
     *
     * @param e      перехваченное исключение, контекст которого нужно залогировать.
     * @param status финальный HTTP-статус, который будет возвращен клиенту.
     */
    @Override
    public void enrich(Throwable e, HttpStatus status) {

        if (shouldLogAsError(e, status)) {
            log.error("Request failed with server error",
                keyValue("http_status", status.value()),
                keyValue("exception", e.getClass().getSimpleName()),
                keyValue("message", e.getMessage()),
                e
            );
        } else {
            log.warn("Request failed with client error or expected condition",
                keyValue("http_status", status.value()),
                keyValue("exception", e.getClass().getSimpleName()),
                keyValue("message", e.getMessage())
            );
        }
    }

    /**
     * Определяет, следует ли логировать данное исключение с уровнем ERROR.
     * <p>
     * Логика принятия решения:
     * <ul>
     * <li>Если исключение реализует {@link LoggableAsError} -> {@code true}.</li>
     * <li>Если исключение реализует {@link LoggableAsWarning} -> {@code false}.</li>
     * <li>Иначе: {@code true} для серверных ошибок (5xx), {@code false} для клиентских (4xx).</li>
     * </ul>
     *
     * @param e      анализируемое исключение.
     * @param status HTTP-статус ответа.
     * @return {@code true}, если требуется уровень ERROR, иначе {@code false}.
     */
    private boolean shouldLogAsError(Throwable e, HttpStatus status) {

        if (e instanceof LoggableAsError) {
            return true;
        }

        if (e instanceof LoggableAsWarning) {
            return false;
        }

        return status.is5xxServerError();
    }
}
