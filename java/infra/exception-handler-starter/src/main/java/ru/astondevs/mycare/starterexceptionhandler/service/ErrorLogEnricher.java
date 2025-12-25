package ru.astondevs.mycare.starterexceptionhandler.service;

import org.springframework.http.HttpStatus;

/**
 * Контракт для сервиса структурного логирования ошибок.
 * <p>
 * Отвечает за формирование записи в лог (JSON/Text) с правильным уровнем (WARN/ERROR)
 * и добавление контекстных полей (MDC), таких как HTTP-статус, user-id и т.д.
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
public interface ErrorLogEnricher {

    /**
     * Обогащает лог информацией об исключении.
     *
     * @param e      перехваченное исключение.
     * @param status финальный HTTP-статус, который будет возвращен клиенту.
     */
    void enrich(Throwable e, HttpStatus status);
}
