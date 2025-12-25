package ru.astondevs.mycare.starterexceptionhandler.exception.marker;

/**
 * Маркерный интерфейс для принудительного логирования с уровнем ERROR.
 * <p>
 * Используется, когда необходимо подсветить в логах ошибку, которая технически
 * может иметь статус 4xx (клиентская), но бизнес-критична для мониторинга.
 * Наследует {@link HasHttpStatus} для удобства реализации в enum-подобных исключениях.
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
public interface LoggableAsError extends HasHttpStatus {}
