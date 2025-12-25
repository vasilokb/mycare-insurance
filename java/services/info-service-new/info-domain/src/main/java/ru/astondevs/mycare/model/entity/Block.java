package ru.astondevs.mycare.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import java.time.LocalDateTime;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import ru.astondevs.mycare.model.enums.BlockStatus;
import ru.astondevs.mycare.model.enums.BlockingPeriod;


/**
 * Блокировки/разблокировки пользователей
 *
 * @author Igor Borzenkov
 */

@Entity
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Block {

    /**
     * ID блокировки/разблокировки
     */
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID blockId;

    /**
     * Id юзера должно быть из таблицы user_service.users
     */
    @Column(nullable = false)
    private UUID userId;

    /**
     * ID отзыва
     */
    @ManyToOne
    @JoinColumn(name = "feedback_id")
    private Feedback feedback;

    /**
     * тип операции из перечисления {BLOCK, UNBLOCK,AUTO_UNBLOCK}
     */
    @Column(name = "operation", nullable = false)
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    private BlockStatus blockStatus;

    /**
     * Дата операции блокировки/разблокировки
     */
    @CreationTimestamp
    @Column(name = "operation_datetime", nullable = false)
    private LocalDateTime operationDateTime;

    /**
     * ID модератора
     */
    @ManyToOne
    @JoinColumn(name = "insurance_specialist_id")
    private Moderator moderator;

    /**
     * Причина блокировки
     */
    @Column(nullable = false)
    private String blockReason;

    /**
     * Период блокировки из перечисления {MONTH,YEAR,INDEFINITELY}
     */
    @Column(name = "block_timeout",
        columnDefinition = "info_service_new.blocktimeout", nullable = false)
    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    private BlockingPeriod blockingPeriod;
}
