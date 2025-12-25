package ru.astondevs.mycare.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import java.time.LocalDateTime;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Профиль пользователя в компании
 *
 * @author Filipp Stavcev
 */
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Company {

    /**
     * id компании
     */
    @Id
    private UUID companyId;

    /**
     * Специалист по страхованию, связанный с данной компанией
     */
    @ManyToOne
    @JoinColumn(name = "insurance_specialist_id")
    private InsuranceSpecialist insuranceSpecialist;

    /**
     * Полное наименование компании
     */
    @Column(nullable = false)
    private String fullName;

    /**
     * Краткое наименование компании
     */
    @Column(nullable = false)
    private String shortName;

    /**
     * ИНН компании
     */
    @Column(nullable = false, length = 12)
    private String inn;

    /**
     * ОГРН компании
     */
    @Column(length = 15)
    private String ogrn;

    /**
     * КПП компании
     */
    @Column(length = 9)
    private String kpp;

    /**
     * Наименование банка компании
     */
    @Column(nullable = false, length = 100)
    private String bank;

    /**
     * Расчетный счет компании
     */
    @Column(nullable = false, length = 20)
    private String paymentAccount;

    /**
     * Электронная почта компании
     */
    @Column(nullable = false, length = 130)
    private String email;

    /**
     * Дата регистрации компании
     */
    @Column(nullable = false)
    private LocalDateTime registrationDate;

    /**
     * Разрешение на обратную связь для компании
     */
    @Column(nullable = false)
    private boolean isFeedbackAllowed;
}
