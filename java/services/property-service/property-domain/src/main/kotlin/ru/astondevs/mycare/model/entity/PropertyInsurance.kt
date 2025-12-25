package ru.astondevs.mycare.model.entity

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.OneToOne
import org.hibernate.annotations.CreationTimestamp
import org.hibernate.annotations.JdbcTypeCode
import org.hibernate.type.SqlTypes
import ru.astondevs.mycare.model.enums.InsuranceStatus
import ru.astondevs.mycare.model.enums.PaymentFrequency
import java.math.BigDecimal
import java.time.LocalDate
import java.time.LocalDateTime
import java.util.UUID

/**
 * Страховка для недвижимости
 *
 * @author Vladislav Averin
 */
@Entity
class PropertyInsurance {
    /**
     * id страховки
     */
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    var propertyInsuranceId: UUID? = null

    /**
     * id адреса
     */
    @OneToOne
    @JoinColumn(name = "address_id")
    var address: Address? = null

    /**
     * Стоимость страховки
     */
    @Column(nullable = false)
    var cost: BigDecimal? = null

    /**
     * Дата и время подачи заявления
     */
    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    var creationDate: LocalDateTime? = null

    /**
     * ID Физ. лица из User-Service
     */
    @Column(nullable = false)
    var individualId: UUID? = null

    /**
     * Дата начала действия полиса
     */
    @Column(nullable = false)
    var startDate: LocalDate? = null

    /**
     * Дата окончания действия полиса
     */
    @Column(nullable = false)
    var endDate: LocalDate? = null

    /**
     * Статус страховки
     */
    @Column(nullable = false)
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    var insuranceStatus: InsuranceStatus? = null

    /**
     * Идентификационный номер продленной заявки
     */
    @Column(nullable = false)
    var parentInsuranceId: UUID? = null

    /**
     * Письмо с причинами отказа
     */
    var rejectionReport: String? = null

    /**
     * Дата отклонения заявки Пользователя Сотрудником СК
     */
    var rejectionDate: LocalDate? = null

    /**
     * Страховая сумма
     */
    var sumInsured: BigDecimal? = null

    /**
     * Страхуется ли от кражи
     */
    @Column(nullable = false)
    var risksTheft = false

    /**
     * Страхуется ли от пожара
     */
    @Column(nullable = false)
    var risksFire = false

    /**
     * Страхуется ли от затопления
     */
    @Column(nullable = false)
    var risksFlooding = false

    /**
     * Страхуется ли от стихийных бедствий
     */
    @Column(nullable = false)
    var risksDisasters = false

    /**
     * URL документа или путь к документу, который был загружен пользователем.
     */
    @Column(nullable = false)
    var documents: String? = null

    /**
     * Периодичность платежей по полису
     */
    @Column(nullable = false)
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    var paymentFrequency: PaymentFrequency? = null

    /**
     * Сумма платежа
     */
    @Column(nullable = false)
    var paymentSum: BigDecimal? = null

    /**
     * ID Юр. лица из User-Service
     */
    var companyId: UUID? = null

    /**
     * ID типа страхуемого имущества
     */
    @OneToOne
    @JoinColumn(name = "property_id")
    var propertyId: Property? = null
}
