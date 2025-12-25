package ru.astondevs.mycare.starterexceptionhandler.service;

import org.springframework.http.HttpStatus;
import ru.astondevs.mycare.starterexceptionhandler.model.ErrorResponse;

/**
 * Фабрика для создания стандартизированных тел ответов (DTO).
 * <p>
 * Инкапсулирует логику преобразования технического исключения и HTTP-статуса
 * в публичный контракт API {@link ErrorResponse}, понятный фронтенду или другим сервисам.
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
public interface ErrorResponseFactory {

    /**
     * Создает объект ответа на основе исключения.
     *
     * @param e      перехваченное исключение (источник деталей).
     * @param status HTTP-статус (источник заголовка ошибки).
     * @return готовый к сериализации DTO.
     */
    ErrorResponse create(Throwable e, HttpStatus status);
}
