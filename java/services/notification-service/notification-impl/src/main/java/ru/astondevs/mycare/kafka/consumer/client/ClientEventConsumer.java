package ru.astondevs.mycare.kafka.consumer.client;

import static net.logstash.logback.argument.StructuredArguments.keyValue;
import static ru.astondevs.mycare.util.constants.TextConstants.CLIENT_CREATING_OPERATION_NAME;

import jakarta.validation.Valid;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;
import ru.astondevs.mycare.event.client.ClientCreateEvent;
import ru.astondevs.mycare.model.entity.Client;
import ru.astondevs.mycare.service.client.ClientService;

/**
 * Kafka consumer, обрабатывающий события на создание и изменение данных о клиентах. {@link Client}
 * в базу данных. Потребитель слушает топик Kafka, получает батчи событий {@link ClientCreateEvent},
 * валидирует их и делегирует обработку сервису {@link ClientService}. Обеспечивает логирование
 * успешных операций и ошибок, отказоустойчивую пакетную обработку для дальнейшей обработки.
 *
 * @author Aleksandr Zuev
 * @since 1.0.0
 */
@Slf4j
@Service
@Validated
@RequiredArgsConstructor
public class ClientEventConsumer {

    /**
     * Сервис для управления жизненным циклом клиентов, используемый для создания клиентов на основе
     * событий.
     */
    private final ClientService clientService;

    /**
     * Метод обработки списка событий создания новых клиентов из Kafka. Получает батч событий,
     * проверяет на null и пустоту, затем обрабатывает каждое событие индивидуально с помощью
     * {@link #handleSingleEvent(Runnable, String, UUID)}. Логирует предупреждения для пустых батчей
     * или null событий.
     *
     * @param clientCreateEvents список событий создания новых клиентов. Может быть null или пустым,
     *                           в этом случае логируется предупреждение и метод завершается.
     */
    @KafkaListener(
        topics = "${app.kafka.topics.insurance-application-events}",
        groupId = "${starter.kafka.consumer.group-id}"
    )
    public void handleClientCreatedEvents(
        @Payload @Valid List<ClientCreateEvent> clientCreateEvents
    ) {
        if (clientCreateEvents == null || clientCreateEvents.isEmpty()) {
            log.warn("Received empty batch of client events");
            return;
        }

        for (ClientCreateEvent event : clientCreateEvents) {
            if (event == null) {
                log.warn("Received null event in batch");
                continue;
            }
            handleSingleEvent(
                () -> clientService.createClient(event),
                CLIENT_CREATING_OPERATION_NAME.get(),
                event.clientId()
            );
        }
    }

    /**
     * Безопасно обрабатывает одно событие с логированием и обработкой ошибок. Выполняет переданную
     * функцию действия, логирует успешное выполнение или ошибку. В случае исключения логирует
     * детали и продолжается без прерывания батча для дальнейшей обработки фреймворком.
     *
     * @param action        функция обработки события, представленная как Runnable. Не должна быть
     *                      null.
     * @param operationName название операции для логирования (например, "Client creation").
     * @param clientId      ID клиента, связанный с событием, для логирования.
     */
    private void handleSingleEvent(
        Runnable action,
        String operationName,
        UUID clientId
    ) {
        try {
            action.run();
            log.info("Event processed successfully",
                keyValue("operation", operationName),
                keyValue("clientId", clientId)
            );
        } catch (RuntimeException e) {
            log.error("Failed to process client event",
                keyValue("operation", operationName),
                keyValue("clientId", clientId),
                keyValue("error", e.getMessage()),
                e
            );
        }
    }
}
