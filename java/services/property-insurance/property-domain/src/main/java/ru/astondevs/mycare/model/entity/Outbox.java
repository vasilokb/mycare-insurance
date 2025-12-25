package ru.astondevs.mycare.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.util.Date;
import java.util.Map;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.Type;
import ru.astondevs.mycare.model.enums.InsuranceStatus;
import ru.astondevs.mycare.model.enums.Status;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Outbox {

    /**
     * id записи
     */
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    /**
     * Сообщение для отправки
     */
    @Column(name = "load_message", columnDefinition = "json", nullable = false)
    private String loadMessage;

    /**
     * Статус заявки/полиса страхования
     */
    @Column(nullable = false)
    private InsuranceStatus insuranceStatus;

    /**
     * Дата и время создания сообщения
     */
    @Column(nullable = false)
    private Date creationDate;

    /**
     * Статус отправки сообщения
     */
    @Column(nullable = false)
    private Status status;
}
