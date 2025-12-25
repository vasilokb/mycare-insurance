package ru.astondevs.mycare.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.UpdateTimestamp;
import org.hibernate.type.SqlTypes;
import ru.astondevs.mycare.model.enums.FeedbackStatus;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Feedback {

    /**
     * ID отзыва
     */
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID feedbackId;

    /**
     * ID пользователя
     */
    @Column(nullable = false)
    private UUID userId;

    /**
     * Имя физ. или юр. лица
     */
    private String shortName;

    /**
     * Текст отзыва
     */
    @Column(nullable = false, length = 500)
    private String text;

    /**
     * Рейтинг (от 1 до 5)
     */
    @Column(nullable = false)
    private String rating;

    /**
     * Дата получения отзыва
     */
    @CreationTimestamp
    @Column(nullable = false)
    private LocalDateTime startDatetime;

    /**
     * Модератор
     */
    @ManyToOne
    @JoinColumn(name = "insurance_specialist_id", nullable = false)
    private Moderator moderator;

    /**
     * Последняя дата обновления статуса отзыва
     */
    @UpdateTimestamp
    @Column(nullable = false)
    private LocalDateTime updateDatetime;

    /**
     * Текст ответа компании
     */
    private String insResponse;

    /**
     * Статус отзыва (NEW, PUBLISHED, BLOCKED)
     */
    @Column(nullable = false)
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    private FeedbackStatus status;

    /**
     * Является ли автор отзыва физ. лицом
     */
    @Column(nullable = false)
    private Boolean isIndividual;
}
