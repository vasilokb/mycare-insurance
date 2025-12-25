package ru.astondevs.mycare.model.entity

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.OneToOne
import org.hibernate.annotations.CreationTimestamp
import java.math.BigDecimal
import java.time.LocalDate
import java.util.UUID
import org.hibernate.annotations.JdbcTypeCode
import org.hibernate.type.SqlTypes
import ru.astondevs.mycare.model.enums.InsuranceStatus
import ru.astondevs.mycare.model.enums.PaymentFrequency
import ru.astondevs.mycare.model.enums.ProgramType
import java.time.LocalDateTime

/**
 * Сущность заявки на страхование
 *
 * @author Azimov Ruslan
 */
@Entity
class RiskInsurance(
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    var riskInsuranceId: UUID?,

    @Column(name = "company_id", nullable = false)
    var companyId: UUID?,

    @Column(name = "cost", nullable = false)
    var cost: BigDecimal,

    @CreationTimestamp
    @Column(name = "creation_date", nullable = false, insertable = false)
    var creationDate: LocalDateTime?,

    @Column(name = "is_deleted", nullable = false)
    var isDeleted: Boolean = false,

    @Column(name = "start_date", nullable = false)
    var startDate: LocalDate,

    @Column(name = "end_date", nullable = false)
    var endDate: LocalDate,

    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    @Column(name = "insurance_status", nullable = false)
    var insuranceStatus: InsuranceStatus = InsuranceStatus.PENDING,

    @OneToOne
    @JoinColumn(name = "parent_insurance_id")
    var parentInsurance: RiskInsurance?,

    @Column(name = "rejection_report")
    var rejectionReport: String?,

    @Column(name = "sum_insured")
    var sumInsured: BigDecimal?,

    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    @Column(name = "payment_frequency", nullable = false)
    var paymentFrequency: PaymentFrequency,

    @Column(name = "payment_sum", nullable = false)
    var paymentSum: BigDecimal,

    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    @Column(name = "program_type", nullable = false)
    var programType: ProgramType
)
