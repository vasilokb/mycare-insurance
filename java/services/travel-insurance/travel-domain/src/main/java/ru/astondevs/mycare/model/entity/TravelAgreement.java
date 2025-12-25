package ru.astondevs.mycare.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import java.time.LocalDate;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import ru.astondevs.mycare.model.enums.PaymentStatus;

/**
 * Договор страхования для TravelInsurance.
 *
 * @author Dmitrii Baltashov
 */
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TravelAgreement {

    /**
     * id договора
     */
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID travelAgreementId;

    /**
     * id заявления
     */
    @OneToOne
    @JoinColumn(name = "travel_insurance_id", nullable = false)
    private TravelInsurance travelInsurance;

    /**
     * Дата заключения договора
     */
    @Column(nullable = false)
    private LocalDate date;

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
     * Номер договора страхования
     */
    @Column(nullable = false, length = 13)
    private String agreementNumber;
}
