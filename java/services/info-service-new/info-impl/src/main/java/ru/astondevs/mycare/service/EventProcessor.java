package ru.astondevs.mycare.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import ru.astondevs.mycare.model.entity.OutboxEvent;

public interface EventProcessor {
    void process(OutboxEvent event) throws JsonProcessingException;
}
