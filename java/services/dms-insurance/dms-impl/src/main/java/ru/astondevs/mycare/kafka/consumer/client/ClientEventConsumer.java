package ru.astondevs.mycare.kafka.consumer.client;


import static net.logstash.logback.argument.StructuredArguments.keyValue;
import static ru.astondevs.mycare.util.constants.TextConstants.CLIENT_CHANGING_OPERATION_NAME;
import static ru.astondevs.mycare.util.constants.TextConstants.CLIENT_CREATING_OPERATION_NAME;

import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.MessageHeaders;
import org.springframework.messaging.handler.annotation.Headers;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Service;
import ru.astondevs.mycare.event.client.ClientChangeEvent;
import ru.astondevs.mycare.event.client.ClientCreateEvent;
import ru.astondevs.mycare.models.entity.Client;
import ru.astondevs.mycare.service.ClientService;

/**
 * Kafka consumer, обрабатывающий event на создание и изменение данных о клиентах. {@link Client} в
 * базу данных.
 *
 * @author Ivan Sakharov
 * @since 11/16/2025
 */

@Slf4j
@Service
@RequiredArgsConstructor
public class ClientEventConsumer {

    private final ClientService clientService;

    /**
     * Метод обработки списка событий создания новых клиентов из kafka
     *
     * @param clientCreateEvents список событий создания новых клиентов.
     */
    @KafkaListener(
        topics = "${app.kafka.topics.client-created}",
        groupId = "${starter.kafka.consumer.group-id}"
    )
    public void handleClientCreatedEvents(
        @Payload List<ClientCreateEvent> clientCreateEvents,
        @Headers List<MessageHeaders> clientCreateEventHeaders
    ) {
        for (ClientCreateEvent event : clientCreateEvents) {
            if (event == null) {
                continue;
            }
            handleSingleEvent(
                () -> clientService.createClient(event),
                CLIENT_CREATING_OPERATION_NAME.name(),
                event.clientId()
            );
        }
    }

    /**
     * Метод обработки списка событий обновления информации по имеющимся клиентам из kafka
     *
     * @param clientChangeEvents список событий изменения информации по имеющихся клиентов
     */
    @KafkaListener(
        topics = "${app.kafka.topics.client-updated}",
        groupId = "${starter.kafka.consumer.group-id}"
    )
    public void handleClientUpdatedEvents(
        @Payload List<ClientChangeEvent> clientChangeEvents,
        @Headers List<MessageHeaders> clientChangeEventHeaders
    ) {
        for (ClientChangeEvent event : clientChangeEvents) {
            if (event == null) {
                continue;
            }
            handleSingleEvent(
                () -> clientService.changeClient(event),
                CLIENT_CHANGING_OPERATION_NAME.name(),
                event.clientId()
            );
        }
    }

    /**
     * Универсальный метод для безопасной обработки отдельного события из пачки. Выполняет
     * переданное действие в блоке try-catch, предотвращая остановку обработки всего списка событий
     * при ошибке в одном из них.
     *
     * @param action        функциональный интерфейс с логикой обработки (вызов сервиса).
     * @param operationName название операции для идентификации контекста ошибки в логах.
     */
    private void handleSingleEvent(Runnable action, String operationName, UUID clientId) {
        try {
            action.run();
        } catch (RuntimeException e) {
            log.error("Failed to save client to database",
                keyValue("operation", operationName),
                keyValue("clientId", clientId),
                keyValue("error", e.getMessage()),
                e
            );
            throw e;
        }
    }
}
