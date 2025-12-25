package ru.astondevs.mycare.kafkastarter.exception;

import lombok.NoArgsConstructor;

@NoArgsConstructor
public class KafkaProducerException extends RuntimeException {

    public KafkaProducerException(Throwable cause) {
        super(cause);
    }
}
