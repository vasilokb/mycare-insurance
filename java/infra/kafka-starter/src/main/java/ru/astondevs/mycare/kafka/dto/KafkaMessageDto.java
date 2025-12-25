package ru.astondevs.mycare.kafka.dto;

/**
 * Интерфейс для ДТО сообщения, отправляемого в Кафка
 *
 * @author Mikhail Snikhovskii
 */
public interface KafkaMessageDto {

    /**
     * Метод для получения ключа сообщения.
     * @return ключ сообщения типа String
     */
    String key();

}
