package ru.astondevs.mycare.model.entity;

import jakarta.persistence.CascadeType;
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
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import ru.astondevs.mycare.model.enums.Instalment;
import ru.astondevs.mycare.model.enums.InsuranceStatus;

/**
 * Заявление на страхование.
 *
 * @author Dmitrii Baltashov
 */
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TravelInsurance {

    /**
     * Id заявления
     */
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID travelInsuranceId;

    /**
     * Id пользователя
     */
    @Column(nullable = false)
    private UUID individualId;

    /**
     * Дата и время подачи заявления
     */
    @Column(nullable = false)
    private LocalDateTime creationDate;

    /**
     * Статус заявления на полис
     */
    @Column(nullable = false)
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    private InsuranceStatus insuranceStatus;

    /**
     * Письмо с причинами отказа
     */
    private String rejectionReport;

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
     * Является ли заявление удаленным пользователем
     */
    @Column
    private Boolean isDeleted;

    /**
     * Страховая сумма
     */
    private BigDecimal sumInsured;

    /**
     * id программы страхования
     */
    @OneToOne
    @JoinColumn(name = "travel_program_id")
    private TravelProgram travelProgram;

    /**
     * Стоимость полиса(цена, за которую страхователь приобретает полис)
     */
    @Column(nullable = false)
    private BigDecimal cost;

    /**
     * Рассрочка
     */
    @Column(nullable = false)
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    private Instalment instalment;

    /**
     * id программы страхования воздушного судна
     */
    @OneToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(name = "aviation_program_id")
    private AviationProgram aviationProgram;
}
