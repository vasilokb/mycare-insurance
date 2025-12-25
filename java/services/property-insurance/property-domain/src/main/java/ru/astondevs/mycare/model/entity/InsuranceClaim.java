package ru.astondevs.mycare.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import ru.astondevs.mycare.model.enums.InsuranceStatus;

/**
 * Представляет страховое требование.
 *
 * @author Pavel Zhykhar
 */
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class InsuranceClaim {

    /**
     * Уникальный идентификатор требования.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID claimId;

    /**
     * Id страхового договора, к которому относится это требование
     */
    @ManyToOne
    @JoinColumn(name = "property_agreement_id")
    private Agreement propertyAgreement;

    /**
     * Сумма требования.
     */
    @Column(nullable = false)
    private BigDecimal claimAmount;

    /**
     * Описание повреждений, связанных с требованием
     */
    @Column(nullable = false)
    private String descriptionOfDamage;

    /**
     * Дата инцидента, по которому сделано требование
     */
    @Column(nullable = false)
    private LocalDate dateOfIncident;

    /**
     * Дата инцидента, по которому сделано требование
     */
    @Column(nullable = false)
    private LocalDateTime dateOfClaim;

    /**
     * Статус платежа, связанный с требованием
     */
    @Column(nullable = false)
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    private InsuranceStatus claimStatus;

    /**
     * Причина отклонения требования
     */
    private String reasonForRejection;
}
