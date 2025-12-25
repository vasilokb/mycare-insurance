package ru.astondevs.mycare.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import ru.astondevs.mycare.model.enums.InsuranceStatus;

/**
 * Заявление на страховую выплату
 *
 * @author Ruslan Radevich
 */
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AviationClaim {

    /**
     * id заявления
     */
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID aviationClaimId;

    /**
     * Сумма выплаты
     */
    @Column(nullable = false)
    private BigDecimal claimAmount;

    /**
     * Описание повреждений
     */
    @Column(nullable = false)
    private String descriptionOfDamage;

    /**
     * Дата инцидента
     */
    @Column(nullable = false)
    private LocalDate dateOfIncident;

    /**
     * Дата и время подачи заявки на страховую выплату
     */
    @Column(nullable = false)
    private LocalDateTime dateOfClaim;

    /**
     * Статус заявки
     */
    @Column(nullable = false)
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    private InsuranceStatus claimStatus;

    /**
     * Причина отклонения (если статус заявки = REJECTED)
     */
    @Column
    private String reasonForRejection;

    /**
     * Связь с таблицей travelClaimDocument
     */
    @OneToMany(mappedBy = "aviationClaim")
    private List<AviationClaimDocument> documents;
}
