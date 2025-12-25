package ru.astondevs.mycare.kafka;

import ru.astondevs.mycare.dto.UserBlockMessage;

public interface KafkaService {

    void send(UserBlockMessage dto);
}
