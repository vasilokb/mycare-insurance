package ru.astondevs.mycare.service.notification.rule.impl;

import static net.logstash.logback.argument.StructuredArguments.keyValue;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import ru.astondevs.mycare.exception.notification.rule.RuleProcessingException;
import ru.astondevs.mycare.model.entity.NotificationTask;
import ru.astondevs.mycare.model.entity.TemplateSelectionRule;
import ru.astondevs.mycare.repository.TemplateSelectionRuleRepository;
import ru.astondevs.mycare.service.notification.rule.TemplateSelectionService;

/**
 * Реализация {@link TemplateSelectionService}.
 * <p>
 * Использует {@link TemplateSelectionRuleRepository} для получения списка правил.
 * <p>
 * <b>Архитектурное решение:</b>
 * Мы удалили локальный кэш условий (conditionsCache). Теперь мы полагаемся на
 * L1-кэш (Caffeine) на уровне репозитория. Парсинг JSON-условий происходит
 * "на лету", что устраняет проблему "Poison Pill"
 * (вечного бана ошибочных правил) и упрощает инвалидацию через Pub/Sub.
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
@Service
@Slf4j
@RequiredArgsConstructor
public class TemplateSelectionServiceImpl implements TemplateSelectionService {

    /**
     * Инжектированный бин Jackson для парсинга JSON-строк.
     */
    private final ObjectMapper objectMapper;

    /**
     * Репозиторий для доступа к правилам.
     * <p>
     * Вызов findAllByEventTypeOrderByPriorityDesc теперь кэшируется
     * в L1 (Caffeine) благодаря аннотации @Cacheable в самом репозитории.
     */
    private final TemplateSelectionRuleRepository ruleRepository;

    /**
     * {@inheritDoc}
     * <p>
     * Реализует логику первого совпадения.
     * Запрашивает все правила для {@code eventType} (быстрое чтение из L1)
     * и возвращает {@code templateKey} первого правила,
     * которое рекурсивно подходит под условия в {@code eventPayload}.
     *
     * @throws RuleProcessingException если 'eventPayload' в задаче
     * поврежден, или если правила не найдены / ни одно не подошло.
     */
    @Override
    public String selectTemplateKey(NotificationTask notificationTask) {

        String eventType = notificationTask.getEventType();

        List<TemplateSelectionRule> matchingRules =
            ruleRepository.findAllByEventTypeOrderByPriorityDesc(eventType);

        if (matchingRules.isEmpty()) {
            String errorMsg = "Ошибка конфигурации: Не найдено ни одного правила";
            log.error(errorMsg,
                keyValue("eventType", eventType),
                keyValue("taskId", notificationTask.getId())
            );
            throw new RuleProcessingException(errorMsg);
        }

        final JsonNode payloadNode = parsePayload(notificationTask);

        return matchingRules
            .stream()
            .filter(rule -> isRuleApplicable(rule, payloadNode))
            .findFirst()
            .map(TemplateSelectionRule::getTemplateKeyToUse)
            .orElseThrow(() -> {
                String errorMsg =
                    "Ошибка конфигурации: Ни одно из правил не подошло (нет 'default' правила?)";
                log.error(errorMsg,
                    keyValue("eventType", eventType),
                    keyValue("taskId", notificationTask.getId()),
                    keyValue("rulesChecked", matchingRules.size())
                );
                return new RuleProcessingException(errorMsg);
            });
    }

    /**
     * Инкапсулирует логику проверки одного правила.
     * <p>
     * Парсит JSON-условия "на лету". Если JSON в правиле битый,
     * мы логируем ошибку и пропускаем правило, но не кэшируем этот сбой.
     *
     * @param rule        Правило ({@link TemplateSelectionRule}) для проверки.
     * @param payloadNode Распарсенный JSON из {@link NotificationTask}.
     * @return {@code true}, если правило подходит, иначе {@code false}.
     */
    private boolean isRuleApplicable(TemplateSelectionRule rule, JsonNode payloadNode) {

        String conditionsJson = rule.getConditionsJson();

        if (conditionsJson == null || conditionsJson.isBlank()) {
            return true;
        }

        try {
            JsonNode conditionsNode = objectMapper.readTree(conditionsJson);
            return payloadMatchesConditions(payloadNode, conditionsNode);

        } catch (JsonProcessingException e) {
            log.error("Ошибка конфигурации: Невалидный JSON в правиле. Пропускаем.",
                keyValue("ruleId", rule.getId()),
                keyValue("templateKeyToUse", rule.getTemplateKeyToUse()),
                keyValue("invalidJson", conditionsJson),
                e
            );
            return false;
        }
    }

    /**
     * Вспомогательный метод для парсинга {@code eventPayload}
     * с трансляцией исключения.
     *
     * @param notificationTask Задача, содержащая 'eventPayload'.
     * @return Распарсенный {@link JsonNode}.
     * @throws RuleProcessingException если JSON в payload поврежден.
     */
    private JsonNode parsePayload(NotificationTask notificationTask) {
        try {
            return objectMapper.readTree(notificationTask.getEventPayload());
        } catch (JsonProcessingException e) {
            String errorMsg = "Фатальная ошибка: Не удалось распарсить eventPayload";
            log.error(errorMsg,
                keyValue("taskId", notificationTask.getId()),
                e
            );
            throw new RuleProcessingException(errorMsg, e);
        }
    }

    /**
     * Выполняет рекурсивный матчинг "Данные" (Actual) vs "Условия" (Expected).
     * <p>
     * <b>Логика сравнения:</b>
     * <ul>
     * <li><b>Объекты:</b> Проверяется вхождение. Все поля из {@code expected} должны присутствовать
     * в {@code actual} и совпадать по значениям.</li>
     * <li><b>Массивы:</b> Строгое равенство. Размеры массивов и элементы (по индексам) должны совпадать.</li>
     * <li><b>Примитивы:</b> Сравнение строковых представлений ({@code asText()}).</li>
     * </ul>
     *
     * @param actual   JSON-узел из payload (Данные).
     * @param expected JSON-узел из правила (Условия).
     * @return {@code true}, если actual соответствует expected.
     */
    private boolean payloadMatchesConditions(JsonNode actual, JsonNode expected) {

        if (expected.isObject()) {
            if (!actual.isObject()) {
                return false;
            }

            Iterator<Map.Entry<String, JsonNode>> fields = expected.fields();

            while (fields.hasNext()) {
                Map.Entry<String, JsonNode> field = fields.next();
                String key = field.getKey();
                JsonNode expectedVal = field.getValue();
                JsonNode actualVal = actual.get(key);

                if (actualVal == null || actualVal.isNull()) {
                    return false;
                }

                if (!payloadMatchesConditions(actualVal, expectedVal)) {
                    return false;
                }
            }
            return true;

        } else if (expected.isArray()) {

            if (!actual.isArray() || actual.size() != expected.size()) {
                return false;
            }
            for (int i = 0; i < expected.size(); i++) {
                if (!payloadMatchesConditions(actual.get(i), expected.get(i))) {
                    return false;
                }
            }
            return true;

        } else {
            return actual.asText().equals(expected.asText());
        }
    }
}
