package ru.astondevs.mycare.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import ru.astondevs.mycare.model.enums.InsuranceStatus;
import ru.astondevs.mycare.model.enums.PaymentFrequency;

/**
 * Страховка для недвижимости
 *
 * @author Egor Chagorov
 */
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PropertyInsurance {

    /**
     * id страховки
     */
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID propertyInsuranceId;

    /**
     * id адреса
     */
    @OneToOne
    @JoinColumn(name = "address_id")
    private Address address;

    /**
     * Стоимость страховки
     */
    @Column(nullable = false)
    private BigDecimal cost;

    /**
     * Дата и время подачи заявления
     */
    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private LocalDateTime creationDate;

    /**
     * ID Физ. лица из User-Service
     */
    @Column(nullable = false)
    private UUID individualId;

    /**
     * Дата начала действия полиса
     */
    @Column(nullable = false)
    private LocalDate startDate;

    /**
     * Дата окончания действия полиса
     */
    @Column(nullable = false)
    private LocalDate endDate;

    /**
     * Статус страховки
     */
    @Column(nullable = false)
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    private InsuranceStatus insuranceStatus;

    /**
     * Идентификационный номер продленной заявки
     */
    @Column(nullable = false)
    private UUID parentInsuranceId;

    /**
     * Письмо с причинами отказа
     */

    private String rejectionReport;

    /**
     * Дата отклонения заявки Пользователя Сотрудником СК
     */
    private LocalDate rejectionDate;

    /**
     * Страховая сумма
     */
    private BigDecimal sumInsured;

    /**
     * Страхуется ли от кражи
     */
    @Column(nullable = false)
    private boolean risksTheft;

    /**
     * Страхуется ли от пожара
     */
    @Column(nullable = false)
    private boolean risksFire;

    /**
     * Страхуется ли от затопления
     */
    @Column(nullable = false)
    private boolean risksFlooding;

    /**
     * Страхуется ли от стихийных бедствий
     */
    @Column(nullable = false)
    private boolean risksDisasters;

    /**
     * URL документа или путь к документу, который был загружен пользователем.
     */
    @Column(nullable = false)
    private String documents;

    /**
     * Периодичность платежей по полису
     */
    @Column(nullable = false)
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    private PaymentFrequency paymentFrequency;

    /**
     * Сумма платежа
     */
    @Column(nullable = false)
    private BigDecimal paymentSum;

    /**
     * ID Юр. лица из User-Service
     */
    private UUID companyId;

    /**
     * ID типа страхуемого имущества
     */
    @OneToOne
    @JoinColumn(name = "property_id")
    private Property propertyId;
}
