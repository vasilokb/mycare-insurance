package ru.astondevs.mycare.starterexceptionhandler.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import ru.astondevs.mycare.starterexceptionhandler.config.ErrorMessagesProperties;
import ru.astondevs.mycare.starterexceptionhandler.config.ErrorMessagesProperties.ErrorTitle;
import ru.astondevs.mycare.starterexceptionhandler.model.ErrorResponse;
import ru.astondevs.mycare.starterexceptionhandler.service.ErrorResponseFactory;

/**
 * Стандартная реализация фабрики для построения тел ответов (DTO).
 * <p>
 * Класс отвечает за преобразование пары "Техническое исключение + HTTP-статус"
 * в унифицированный контракт API {@link ErrorResponse}.
 * <p>
 * <b>Особенности реализации:</b>
 * <ul>
 * <li>Использует внешнюю конфигурацию {@link ErrorMessagesProperties} для подстановки
 * человекочитаемых заголовков (Title), что позволяет управлять текстами без перекомпиляции.</li>
 * <li>Обеспечивает Null-safety для поля {@code detail}, гарантируя, что клиенту
 * никогда не вернется {@code null} вместо строки описания.</li>
 * </ul>
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
@RequiredArgsConstructor
public class ErrorResponseFactoryImpl implements ErrorResponseFactory {

    /**
     * Конфигурационный компонент, содержащий маппинг кодов статусов на текстовые заголовки.
     */
    private final ErrorMessagesProperties messagesProperties;

    /**
     * Создает и заполняет DTO ответа.
     * <p>
     * Метод выполняет сборку финального объекта:
     * <ol>
     * <li>Определяет наиболее подходящий заголовок ошибки (из конфига или fallback).</li>
     * <li>Безопасно извлекает сообщение из исключения (превращая {@code null} в пустую строку).</li>
     * <li>Формирует иммутабельный рекорд {@link ErrorResponse}.</li>
     * </ol>
     *
     * @param e      перехваченное исключение (источник деталей).
     * @param status HTTP-статус (источник кода и заголовка).
     * @return готовый к сериализации объект ответа.
     */
    @Override
    public ErrorResponse create(Throwable e, HttpStatus status) {

        ErrorTitle errorTitle = messagesProperties.getErrorTitleForStatus(status);
        String title = errorTitle.getTitle();

        String detail = (e.getMessage() != null) ? e.getMessage() : "";

        return new ErrorResponse(
            status.name(),
            status.value(),
            title,
            detail
        );
    }
}
