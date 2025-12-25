package ru.astondevs.mycare.model.entity

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.OneToOne
import jakarta.persistence.Table
import org.hibernate.annotations.JdbcTypeCode
import org.hibernate.type.SqlTypes
import ru.astondevs.mycare.model.enums.PaymentStatus
import java.time.LocalDate
import java.util.UUID

/**
 * Полис страхования
 *
 * @author Vladislav Averin
 */
@Entity
@Table(name = "agreement", schema = "property_service")
class Agreement(
    /**
     * id полиса
     */
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    var propertyAgreementId: UUID? = null,

    /**
     * Связанное страхование недвижимости
     */
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "property_insurance_id")
    var propertyInsuranceId: PropertyInsurance? = null,

    /**
     * Номер полиса
     */
    @Column(nullable = false, length = 13)
    var agreementNumber: String? = null,

    /**
     * Дата полиса
     */
    @Column(nullable = false)
    var date: LocalDate? = null,

    /**
     * Флаг активности полиса
     */
    @JdbcTypeCode(SqlTypes.BOOLEAN)
    @Column(nullable = false)
    var isActive: Boolean = false,

    /**
     * Статус оплаты полиса
     */
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    @Column(nullable = false)
    var paymentStatus: PaymentStatus? = null,
)