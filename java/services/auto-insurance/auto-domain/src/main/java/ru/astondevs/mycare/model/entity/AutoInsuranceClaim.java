package ru.astondevs.mycare.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import ru.astondevs.mycare.model.enums.ClaimStatus;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Заявление на страховую выплату
 *
 * @author Victor Vityushov
 */
@Entity
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AutoInsuranceClaim {

    /**
     * Id заявления
     */
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID claimId;

    /**
     * Id договора страхования, по которому подано заявление
     */
    @ManyToOne
    @JoinColumn(name = "auto_agreement_id")
    private AutoAgreement autoAgreement;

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
     * Дата аварийного события
     */
    @Column(nullable = false)
    private LocalDate dataOfAccident;

    /**
     * Дата и время подачи заявки на страховую выплату
     */
    @Column(insertable = false, nullable = false)
    private LocalDateTime dataOfClaim;

    /**
     * Статус заявки
     */
    @Column(nullable = false)
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    private ClaimStatus claimStatus;

    /**
     * Причина отклонения
     */
    private String reasonForRejection;

    @OneToMany(mappedBy = "claim")
    private List<AutoClaimDocument> documents;
}
