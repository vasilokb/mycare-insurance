package ru.astondevs.mycare.starterexceptionhandler.exception.marker;

import org.springframework.http.HttpStatus;

/**
 * Интерфейс-миксин для исключений, желающих явно управлять своим HTTP-статусом.
 * <p>
 * Если кастомное исключение реализует этот интерфейс, глобальный обработчик
 * будет использовать возвращаемый статус приоритетно перед другими стратегиями.
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
public interface HasHttpStatus {

    /**
     * Возвращает желаемый HTTP-статус.
     * @return статус ответа.
     */
    HttpStatus getStatus();
}
