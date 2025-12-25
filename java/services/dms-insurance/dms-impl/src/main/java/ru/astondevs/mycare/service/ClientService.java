package ru.astondevs.mycare.service;


import ru.astondevs.mycare.event.client.ClientCreateEvent;
import ru.astondevs.mycare.event.client.ClientChangeEvent;

/**
 * @author Ivan Sakharov
 * @since 11/26/2025
 */

public interface ClientService {

    void createClient(ClientCreateEvent event);

    void changeClient(ClientChangeEvent event);

}
