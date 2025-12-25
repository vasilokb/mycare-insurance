package ru.astondevs.mycare.model.entity

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import org.hibernate.annotations.JdbcTypeCode
import org.hibernate.type.SqlTypes
import ru.astondevs.mycare.model.enums.InsuranceStatus
import java.math.BigDecimal
import java.time.LocalDate
import java.time.LocalDateTime
import java.util.UUID

/**
 * Представляет страховое требование.
 *
 * @author Vladislav Averin
 */
@Entity
class InsuranceClaim (
    /**
     * Уникальный идентификатор требования.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    var claimId: UUID? = null,

    /**
     * Id страхового договора, к которому относится это требование
     */
    @ManyToOne
    @JoinColumn(name = "property_agreement_id")
    var propertyAgreement: Agreement? = null,

    /**
     * Сумма требования.
     */
    @Column(nullable = false)
    var claimAmount: BigDecimal?  = null,

    /**
     * Описание повреждений, связанных с требованием
     */
    @Column(nullable = false)
    var descriptionOfDamage: String?  = null,

    /**
     * Дата инцидента, по которому сделано требование
     */
    @Column(nullable = false)
    var dateOfIncident: LocalDate? = null,

    /**
     * Дата инцидента, по которому сделано требование
     */
    @Column(nullable = false)
    var dateOfClaim: LocalDateTime? = null,

    /**
     * Статус платежа, связанный с требованием
     */
    @Column(nullable = false)
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    var claimStatus: InsuranceStatus? = null,

    /**
     * Причина отклонения требования
     */
    var reasonForRejection: String? = null
)
