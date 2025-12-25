package ru.astondevs.mycare.service.notification.rule;

import ru.astondevs.mycare.dto.notification.RenderedTemplate;
import ru.astondevs.mycare.model.entity.NotificationTask;

/**
 * Сервис-помощник, отвечающий на вопрос: "Что отправлять?"
 * <p>
 * Инкапсулирует логику рендеринга (подстановки данных
 * в шаблон) с использованием шаблонизатора Thymeleaf.
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
public interface TemplateRenderingService {

    /**
     * Находит шаблон по ключу, рендерит его с данными из задачи.
     *
     * @param templateKey Ключ шаблона (e.g., "application_approved_email").
     * @param task        Задача, содержащая данные (payload).
     * @return DTO {@link RenderedTemplate} с готовыми 'subject' и 'body'.
     */
    RenderedTemplate render(String templateKey, NotificationTask task);
}
