package ru.astondevs.mycare.service.client.impl;

import static net.logstash.logback.argument.StructuredArguments.keyValue;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.TransactionDefinition;
import org.springframework.transaction.support.TransactionTemplate;
import ru.astondevs.mycare.event.client.ClientCreateEvent;
import ru.astondevs.mycare.mapper.ClientMapper;
import ru.astondevs.mycare.model.entity.Client;
import ru.astondevs.mycare.repository.ClientRepository;
import ru.astondevs.mycare.service.client.ClientService;

/**
 * Реализация сервиса для управления жизненным циклом клиентов. Обеспечивает создание и обновление
 * данных клиента с использованием изолированных транзакций. Сервис обрабатывает дубликаты и
 * нарушения целостности данных, логируя ошибки без прерывания основного потока выполнения.
 *
 * @author Aleksandr Zuev
 * @since 1.0.0
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ClientServiceImpl implements ClientService {

    /**
     * Менеджер транзакций для управления транзакциями в Spring.
     */
    private final PlatformTransactionManager transactionManager;

    /**
     * Репозиторий для работы с сущностями клиентов в базе данных.
     */
    private final ClientRepository clientRepository;

    /**
     * Маппер для преобразования DTO событий в сущности клиентов.
     */
    private final ClientMapper clientMapper;

    /**
     * Создает нового клиента на основе события создания. Операция выполняется в новой транзакции.
     * Если клиент с такими уникальными данными уже существует, ошибка логируется, но не прерывает
     * выполнение. Метод проверяет существование клиента по ID перед созданием.
     *
     * @param clientCreateEvent DTO событие с данными для создания клиента. Не должно быть null.
     */
    @Override
    public void createClient(ClientCreateEvent clientCreateEvent) {
        if (clientRepository.existsById(clientCreateEvent.clientId())) {
            log.info("Client already exists, skipping creation",
                keyValue("clientId", clientCreateEvent.clientId()),
                keyValue("eventId", clientCreateEvent.eventId())
            );
            return;
        }

        Client client = clientMapper.changeEntity(clientCreateEvent);
        saveClientSafelyToDataBase(client, clientCreateEvent.eventId());
    }

    /**
     * Внутренний метод для безопасного сохранения клиента в базе данных. Использует новую
     * транзакцию для изоляции операции. Обрабатывает исключения дубликатов ключей и нарушений
     * целостности данных, логируя их и выбрасывая RuntimeException в случае критических ошибок.
     *
     * @param client  Сущность клиента для сохранения. Не должна быть null.
     * @param eventId ID события для логирования. Не должен быть null.
     * @throws RuntimeException если происходит нарушение целостности данных или неизвестная ошибка
     *                          дубликата ключа.
     */
    private void saveClientSafelyToDataBase(Client client, java.util.UUID eventId) {
        TransactionTemplate template = new TransactionTemplate(transactionManager);
        template.setPropagationBehavior(TransactionDefinition.PROPAGATION_REQUIRES_NEW);

        try {
            template.execute(status -> {
                clientRepository.saveAndFlush(client);
                log.info("Client saved successfully",
                    keyValue("clientId", client.getId()),
                    keyValue("eventId", eventId)
                );
                return null;
            });
        } catch (DuplicateKeyException e) {
            handleDuplicateKeyException(e, client, eventId);
        } catch (DataIntegrityViolationException e) {
            log.error("Data integrity violation while saving client",
                keyValue("clientId", client.getId()),
                keyValue("eventId", eventId),
                keyValue("error", e.getMessage()),
                e
            );
            throw new RuntimeException("Failed to save client due to data integrity violation", e);
        }
    }

    /**
     * Обрабатывает исключения дубликатов ключей при сохранении клиента. Анализирует сообщение
     * ошибки для определения типа дубликата (по email или телефону) и логирует соответствующее
     * предупреждение. В случае неизвестного дубликата выбрасывает RuntimeException.
     *
     * @param e       Исключение DuplicateKeyException. Не должно быть null.
     * @param client  Сущность клиента, вызвавшая исключение. Не должна быть null.
     * @param eventId ID события для логирования. Не должен быть null.
     * @throws RuntimeException если тип дубликата неизвестен.
     */
    private void handleDuplicateKeyException(
        DuplicateKeyException e,
        Client client,
        java.util.UUID eventId
    ) {
        String errorMsg = e.getMessage();

        if (errorMsg != null && errorMsg.contains("uc_clients_email")) {
            log.warn("Client with this email already exists",
                keyValue("email", client.getEmail()),
                keyValue("clientId", client.getId()),
                keyValue("eventId", eventId)
            );
        } else if (errorMsg != null && errorMsg.contains("uc_clients_phone")) {
            log.warn("Client with this phone already exists",
                keyValue("phone", client.getPhone()),
                keyValue("clientId", client.getId()),
                keyValue("eventId", eventId)
            );
        } else {
            log.error("Duplicate key violation",
                keyValue("clientId", client.getId()),
                keyValue("error", errorMsg),
                e
            );
            throw new RuntimeException("Failed to save client due to duplicate key", e);
        }
    }
}
