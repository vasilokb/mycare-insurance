package ru.astondevs.mycare.kafka;

import ru.astondevs.mycare.kafka.dto.ClientBlockMessage;

public interface KafkaService {

    void send(ClientBlockMessage dto);
}
