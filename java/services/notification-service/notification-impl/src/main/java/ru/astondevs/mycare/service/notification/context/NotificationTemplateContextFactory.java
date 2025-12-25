package ru.astondevs.mycare.service.notification.context;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import ru.astondevs.mycare.model.entity.NotificationTask;
import org.thymeleaf.context.Context;
import org.thymeleaf.context.IContext;
import java.util.Map;

/**
 * Фабрика, отвечающая за создание "контекста" (модели данных)
 * для шаблонизатора (e.g., Thymeleaf).
 * <p>
 * Инкапсулирует логику преобразования JSON-строки
 * из {@link NotificationTask#getEventPayload()} в
 * {@link IContext}, который шаблонизатор использует для
 * подстановки переменных (e.g., ${insuranceApplicationStatus}, ${clientId}).
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
@Component
@RequiredArgsConstructor
public class NotificationTemplateContextFactory {

    /**
     * Инжектированный Spring-бин для десериализации
     * {@code eventPayload} (JSON-строки) в {@link Map}.
     */
    private final ObjectMapper objectMapper;

    /**
     * Статическая ссылка на целевой тип {@code Map<String, Object>}.
     * <p>
     * <b>Архитектурное решение:</b>
     * Используется для {@link TypeReference}, чтобы Jackson
     * мог корректно десериализовать "плоский" JSON
     * с сохранением обобщенных типов.
     */
    private static final TypeReference<Map<String, Object>> PAYLOAD_TYPE_REF =
        new TypeReference<>() {};

    /**
     * Создает и наполняет контекст для рендеринга шаблона.
     * <p>
     * <b>Важно:</b> этот метод "пробрасывает" {@link JsonProcessingException}
     * (проверяемое исключение), которое должно быть поймано и
     * обработано вызывающим сервисом
     * ({@link ru.astondevs.mycare.service.notification.rule.TemplateRenderingService}).
     *
     * @param task Задача {@link NotificationTask},
     * содержащая {@code eventPayload}.
     * @return {@link IContext}, готовый для рендеринга.
     * @throws JsonProcessingException если JSON в 'eventPayload' поврежден.
     */
    public IContext createContext(NotificationTask task) throws JsonProcessingException {

        Map<String, Object> payloadData = objectMapper.readValue(
            task.getEventPayload(),
            PAYLOAD_TYPE_REF
        );

        Context context = new Context();
        context.setVariables(payloadData);
        context.setVariable("clientId", task.getClientId());
        context.setVariable("taskId", task.getId());

        return context;
    }
}
