package ru.astondevs.mycare.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.time.LocalDateTime;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.ColumnTransformer;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OutboxEvent {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    /**
     * Связь с доменной сущностью Block
     */
    @Column(name = "aggregate_id", nullable = false)
    private UUID aggregateId;

    /**
     * Тип сущности ("Block")
     */
    @Column(name = "aggregate_type", nullable = false)
    private String aggregateType;

    /**
     * Тип события "FeedbackStatusChange"
     */
    @Column(name = "event_type", nullable = false)
    private String eventType;

    /**
     * JSON-сообщение для отправки в Kafka
     */
    @Column(name = "event_payload", columnDefinition = "jsonb", nullable = false)
    @ColumnTransformer(write = "?::jsonb")
    private String eventPayload;

    /**
     * Время создания события
     */
    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    /**
     * Флаг, указывающий, было ли событие отправлено
     */
    @Column(name = "processed", nullable = false)
    private boolean processed = false;

    /**
     * Время успешной отправки события
     */
    @Column(name = "processed_at")
    private LocalDateTime processedAt;
}
