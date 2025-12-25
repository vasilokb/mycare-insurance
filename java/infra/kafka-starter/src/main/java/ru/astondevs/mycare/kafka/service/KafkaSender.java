package ru.astondevs.mycare.kafka.service;

import java.util.List;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.springframework.kafka.KafkaException;
import ru.astondevs.mycare.kafka.dto.KafkaMessageDto;

/**
 * Интерфейс для отправки сообщений в Kafka.
 *
 * @author Mikhail Snikhovskii
 */
public interface KafkaSender {

  /**
   * Метод для отправки сообщений в кафку асинхронно.
   *
   * @param topic   имя топика
   * @param message ДТО отправляемого сообщения
   */
  void sendAsync(String topic, KafkaMessageDto message);

  /**
   * Метод для отправки сообщений в кафку синхронно.
   *
   * @param topic   имя топика
   * @param message ДТО отправляемого сообщения
   * @throws KafkaException выбрасываются ошибки при неудачной отправке
   */
  void sendSync(String topic, KafkaMessageDto message) throws KafkaException;

  /**
   * Синхронная отправка батча сообщений в Kafka
   *
   * @param records список сообщений для отправки
   * @throws KafkaException если произошла ошибка при отправке
   */
  void sendBatchSync(List<ProducerRecord<String, KafkaMessageDto>> records) throws KafkaException;

}
