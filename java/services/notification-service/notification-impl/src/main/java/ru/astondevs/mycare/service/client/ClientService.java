package ru.astondevs.mycare.service.client;

import ru.astondevs.mycare.event.client.ClientCreateEvent;

/**
 * Интерфейс сервиса для управления жизненным циклом клиентов. Определяет методы для создания и
 * управления данными клиентов на основе событий.
 *
 * @author Aleksandr Zuev
 * @since 1.0.0
 */
public interface ClientService {

    /**
     * Создает нового клиента на основе предоставленного события создания. Метод обрабатывает логику
     * создания клиента, включая проверку существования и безопасное сохранение в базе данных.
     * Реализации могут логировать ошибки, но не прерывать выполнение в случае дубликатов.
     *
     * @param event DTO событие с данными для создания клиента. Не должно быть null.
     */
    void createClient(ClientCreateEvent event);

}
