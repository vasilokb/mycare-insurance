package ru.astondevs.mycare.model.entity

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.OneToMany
import jakarta.persistence.Table
import jakarta.persistence.CascadeType
import org.hibernate.annotations.CreationTimestamp
import java.math.BigDecimal
import java.time.LocalDate
import java.time.LocalDateTime
import java.util.UUID
import org.hibernate.annotations.JdbcTypeCode
import org.hibernate.type.SqlTypes
import ru.astondevs.mycare.model.enums.ClaimStatusType

/**
 * Заявление на страховую выплату
 *
 * @author Aleksandr Bratchin
 */
@Entity
@Table(name = "risk_insurance_claim")
class RiskInsuranceClaim(

    /**
     * Id заявления на страховую выплату
     */
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "claim_id", nullable = false, unique = true)
    var claimId: UUID?,

    /**
     * Договор страхования, по которому подано заявление
     */
    @ManyToOne
    @JoinColumn(name = "risk_agreement_id", nullable = false)
    var riskAgreement: RiskAgreement,

    /**
     * Сумма страховой выплаты
     */
    @Column(name = "claim_amount", nullable = false, precision = 13, scale = 2)
    var claimAmount: BigDecimal,

    /**
     * Описание повреждений
     */
    @Column(name = "description_of_damage", nullable = false, columnDefinition = "TEXT")
    var descriptionOfDamage: String,

    /**
     * Дата инцидента, приведшего к страховой выплате
     */
    @Column(name = "date_of_incident", nullable = false)
    var dateOfIncident: LocalDate,

    /**
     * Дата и время подачи заявки на страховую выплату
     */
    @CreationTimestamp
    @Column(name = "date_of_claim", nullable = false, updatable = false)
    var dateOfClaim: LocalDateTime?,

    /**
     * Статус заявки на страховую выплату
     */
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    @Column(name = "claim_status", nullable = false)
    var claimStatus: ClaimStatusType,

    /**
     * Причина отклонения заявки (заполняется, если статус = REJECTED)
     */
    @Column(name = "reason_for_rejection", columnDefinition = "TEXT")
    var reasonForRejection: String? = null,

    /**
     * Документы, связанные с заявкой на страховую выплату
     */
    @OneToMany(mappedBy = "claim", cascade = [CascadeType.PERSIST])
    var documents: List<ClaimDocument> = mutableListOf(),
)
