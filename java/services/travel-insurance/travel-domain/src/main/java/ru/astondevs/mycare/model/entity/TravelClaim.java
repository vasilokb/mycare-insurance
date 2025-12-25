package ru.astondevs.mycare.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import ru.astondevs.mycare.model.enums.InsuranceStatus;

/**
 * Заявление на страховую выплату
 *
 * @author Nazar Darvesh
 */
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TravelClaim {

    /**
     * id заявления
     */
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID travelClaimId;

    /**
     * id страхового полиса, по которому подано заявление
     */
    @ManyToOne
    @JoinColumn(name = "travel_agreement_id", nullable = false)
    private TravelAgreement travelAgreement;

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
    @OneToMany(mappedBy = "travelClaim")
    private List<TravelClaimDocument> documents;
}
