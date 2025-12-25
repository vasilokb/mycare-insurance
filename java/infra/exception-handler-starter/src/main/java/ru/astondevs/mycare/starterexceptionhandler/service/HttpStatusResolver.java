package ru.astondevs.mycare.starterexceptionhandler.service;

import org.springframework.http.HttpStatus;

/**
 * Стратегия определения HTTP-статуса ответа.
 * <p>
 * Является ключевым компонентом логики обработки ошибок, преобразующим
 * Java-исключения в коды протокола HTTP.
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
public interface HttpStatusResolver {

    /**
     * Определяет подходящий HTTP-статус для заданного исключения.
     *
     * @param e исключение для анализа.
     * @return HTTP-статус (не null).
     */
    HttpStatus determineHttpStatus(Throwable e);
}
