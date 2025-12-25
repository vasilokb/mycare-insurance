package ru.astondevs.mycare.starterexceptionhandler.config;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import java.util.HashMap;
import java.util.Map;

/**
 * Конфигурационные свойства для управления текстами ошибок.
 * <p>
 * Позволяет переопределять стандартные заголовки ошибок через {@code application.yml}
 * без необходимости перекомпиляции кода. Поддерживает валидацию структуры настроек
 * на этапе старта приложения.
 * <p>
 * <b>Пример использования:</b>
 * <pre>{@code
 * error:
 * messages:
 * codes:
 * "404":
 * title: "Сущность не найдена в системе"
 * fallback:
 * title: "Что-то пошло не так"
 * }</pre>
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
@Getter
@Setter
@NoArgsConstructor
@ConfigurationProperties(prefix = "error.messages")
@Validated
public class ErrorMessagesProperties {

    /**
     * Карта специфичных сообщений для HTTP-кодов.
     * <p>
     * Ключ карты — строковое представление HTTP-кода (обязательно 3 цифры, например, "400").
     * Значение — объект настройки сообщения.
     */
    @Valid
    private Map<@Pattern(regexp = "\\d{3}") String, @Valid ErrorTitle> codes = new HashMap<>();

    /**
     * Стандартные сообщения для типовых ошибок HTTP.
     * Используются как значения по умолчанию, если в конфигурации не переопределено иное.
     */
    private static final Map<String, ErrorTitle> DEFAULTS = Map.ofEntries(
        Map.entry("400", new ErrorTitle("Некорректный запрос")),
        Map.entry("401", new ErrorTitle("Требуется аутентификация")),
        Map.entry("403", new ErrorTitle("Доступ запрещен")),
        Map.entry("404", new ErrorTitle("Ресурс не найден")),
        Map.entry("408", new ErrorTitle("Время ожидания запроса истекло")),
        Map.entry("409", new ErrorTitle("Конфликт версий или данных")),
        Map.entry("415", new ErrorTitle("Неподдерживаемый тип данных")),
        Map.entry("422", new ErrorTitle("Ошибка валидации данных")),
        Map.entry("429", new ErrorTitle("Превышен лимит запросов")),
        Map.entry("500", new ErrorTitle("Внутренняя ошибка сервера")),
        Map.entry("503", new ErrorTitle("Сервис временно недоступен"))
    );

    /**
     * Сообщение по умолчанию (Fallback).
     * <p>
     * Используется в ситуациях, когда для возникшей ошибки не найдено соответствия
     * ни в пользовательской настройке {@link #codes}, ни в системных {@link #DEFAULTS}.
     */
    @NotNull(message = "Default error title configuration is required")
    @Valid
    private ErrorTitle fallback = new ErrorTitle("На сервере произошла непредвиденная ошибка");

    /**
     * Возвращает настройки заголовка ошибки для указанного статуса.
     * <p>
     * Поиск выполняется в следующем приоритете:
     * <ol>
     * <li>Кастомные настройки из {@code application.yml} ({@link #codes}).</li>
     * <li>Вшитые настройки по умолчанию ({@link #DEFAULTS}).</li>
     * <li>Fallback-значение.</li>
     * </ol>
     *
     * @param status HTTP-статус, для которого требуется сообщение.
     * @return объект {@link ErrorTitle} с текстом ошибки.
     */
    public ErrorTitle getErrorTitleForStatus(HttpStatus status) {

        String statusCode = String.valueOf(status.value());

        ErrorTitle customTitle = codes.get(statusCode);
        if (customTitle != null) {
            return customTitle;
        }

        return DEFAULTS.getOrDefault(statusCode, fallback);
    }

    /**
     * DTO для хранения текста ошибки.
     * Вынесен во внутренний статический класс для группировки конфигурации.
     */
    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ErrorTitle {

        /**
         * Человекочитаемый заголовок ошибки.
         * Не должен быть пустым.
         */
        @NotBlank(message = "Title can't be blank")
        private String title;
    }
}
