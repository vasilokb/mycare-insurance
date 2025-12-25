package ru.astondevs.mycare.starterexceptionhandler.exception.marker;

/**
 * Маркерный интерфейс для принудительного логирования с уровнем WARN.
 * <p>
 * Полезен для подавления алертов по техническим ошибкам (например, 500),
 * которые являются ожидаемыми в конкретном бизнес-сценарии и не требуют
 * немедленной реакции дежурного.
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
public interface LoggableAsWarning extends HasHttpStatus {}
