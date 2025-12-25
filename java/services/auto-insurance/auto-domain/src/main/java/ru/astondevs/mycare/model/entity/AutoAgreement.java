package ru.astondevs.mycare.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import ru.astondevs.mycare.model.enums.PaymentStatus;
import java.time.LocalDate;
import java.util.UUID;

/**
 * Договор страхования
 *
 * @author Victor Vityushov
 */
@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AutoAgreement {

    /**
     * Id договор страхования
     */
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID autoAgreementId;

    /**
     * Id заявления
     */
    @OneToOne
    @JoinColumn(name = "auto_insurance_id", nullable = false)
    private AutoInsurance autoInsurance;

    /**
     * Является ли договор действующим
     */
    @Column(nullable = false)
    private Boolean isActive;

    /**
     * Статус оплаты
     */
    @Column(nullable = false)
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    private PaymentStatus paymentStatus;

    /**
     * Номер договора страхования. Номер договора страхования (присваивается системой, когда
     * dms_insurance.insurance_status = "APPROVED").
     */
    @Column(nullable = false, length = 13)
    private String agreementNumber;

    /**
     * Дата создания договора (=полиса)
     */
    @Column(nullable = false)
    private LocalDate date;
}
