package ru.astondevs.mycare.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.time.LocalDateTime;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.astondevs.mycare.model.enums.InsuranceStatus;
import ru.astondevs.mycare.model.enums.Status;

/**
 * Outbox-событие для гарантированной доставки сообщений.
 *
 * Запись хранит бизнес-событие (например, изменение статуса полиса)
 * и технический статус его отправки во внешний брокер (Kafka, RabbitMQ и т.д.).
 *
 * @author Pavel Bakanov
 */
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Outbox {

    /**
     * Уникальный идентификатор события
     */
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID outboxId;

    /**
     * Сообщение для передачи во внешний брокер (в JSON формате)
     */
    @Column(nullable = false, columnDefinition = "json")
    private String loadMessage;

    /**
     * Статус страховой заявки/полиса
     */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private InsuranceStatus insuranceStatus;

    /**
     * Дата и время создания записи
     */
    @Column(nullable = false)
    private LocalDateTime creationDate;

    /**
     * Статус отправки сообщения
     */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private Status status = Status.PENDING;

    /**
     * Дата и время последней попытки отправки
     */
    private LocalDateTime lastAttempt;
}
