package ru.astondevs.mycare.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import ru.astondevs.mycare.model.enums.InsuranceStatus;
import ru.astondevs.mycare.model.enums.InsuranceType;
import ru.astondevs.mycare.model.enums.PaymentFrequency;

/**
 * Заявление на страхование
 *
 * @author Victor Vityushov
 */
@Entity
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AutoInsurance {

    /**
     * Id заявления
     */
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID autoInsuranceId;

    /**
     * Id пользователя
     */
    @Column(nullable = false)
    private UUID individualId;

    /**
     * Id программа страхования автомобиля
     */
    @ManyToOne
    @JoinColumn(name = "auto_program_id")
    private AutoProgram autoProgram;

    /**
     * Дата и время подачи заявления
     */
    @Column(insertable = false, nullable = false)
    private LocalDateTime creationDate;

    /**
     * Статус заявления на полис
     */
    @Column(nullable = false)
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    private InsuranceStatus insuranceStatus;

    /**
     * Письмо с причинами отказа (приходит от страховой компании, если insurance_status="REJECTED")
     */
    private String rejectionReport;

    /**
     * Отметка, является ли заявление удаленным пользователем.
     */
    private Boolean isDeleted;

    /**
     * Страховая сумма
     */
    @Column(nullable = false)
    private BigDecimal sumInsured;

    /**
     * Стоимость полиса (цена, за которую страхователь приобретает полис)
     */
    @Column(nullable = false)
    private BigDecimal cost;

    /**
     * Тип страхования
     */
    @Column(nullable = false)
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    private InsuranceType insuranceType;

    /**
     * Id транспортного средства
     */
    @ManyToOne
    @JoinColumn(name = "auto_id")
    private Auto auto;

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
     * Периодичность платежей по полису
     */
    @Column(nullable = false)
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    private PaymentFrequency paymentFrequency;

    /**
     * сумма платежа
     */
    @Column(nullable = false)
    private BigDecimal paymentSum;
}
