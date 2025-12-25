package ru.astondevs.mycare.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import java.time.LocalDate;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import ru.astondevs.mycare.model.enums.PaymentStatus;

/**
 * Полис страхования
 *
 * @author Egor Chagorov
 */
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "agreement", schema = "property_service")
public class Agreement {

    /**
     * id полиса
     */
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID propertyAgreementId;

    /**
     * Связанное страхование недвижимости
     */
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "property_insurance_id")
    private PropertyInsurance propertyInsuranceId;

    /**
     * Номер полиса
     */
    @Column(nullable = false, length = 13)
    private String agreementNumber;

    /**
     * Дата полиса
     */
    @Column(nullable = false)
    private LocalDate date;

    /**
     * Флаг активности полиса
     */
    @JdbcTypeCode(SqlTypes.BOOLEAN)
    @Column(nullable = false)
    private boolean isActive;

    /**
     * Статус оплаты полиса
     */
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    @Column(nullable = false)
    private PaymentStatus paymentStatus;
}
