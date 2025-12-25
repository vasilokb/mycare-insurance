package ru.astondevs.mycare.model.entity

import jakarta.persistence.CascadeType
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.OneToMany
import jakarta.persistence.OneToOne
import java.time.LocalDate
import java.util.UUID
import org.hibernate.annotations.JdbcTypeCode
import org.hibernate.type.SqlTypes
import ru.astondevs.mycare.model.enums.PaymentStatus

/**
 * Сущность подтвержденной заявки
 *
 * @author Azimov Ruslan
 */
@Entity
class RiskAgreement(

    /**
     * Id подтвержденной заявки
     */
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    var riskAgreementId: UUID? = null,

    /**
     * Заявка на страхование
     */
    @OneToOne
    @JoinColumn(name = "risk_insurance_id", nullable = false)
    var riskInsurance: RiskInsurance,

    /**
     * Дата подтвержденной заявки
     */
    @Column(name = "date", nullable = false)
    var date: LocalDate = LocalDate.now(),

    /**
     * Активность подтвержденной заявки
     */
    @Column(name = "is_active", nullable = false)
    var isActive: Boolean = false,

    /**
     * Статус оплаты подтвержденной заявки
     */
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    @Column(name = "payment_status", nullable = false)
    var paymentStatus: PaymentStatus = PaymentStatus.PENDING,

    /**
     * Номер подтвержденной заявки
     */
    @Column(name = "agreement_number", nullable = false, length = 13)
    var agreementNumber: String,

    /**
     * Связанные заявки на страховые выплаты
     */
    @OneToMany(mappedBy = "riskAgreement", cascade = [CascadeType.ALL], fetch = FetchType.LAZY)
    var insuranceClaims: List<RiskInsuranceClaim> = mutableListOf(),
)
