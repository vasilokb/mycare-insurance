package ru.astondevs.mycare.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Страховой специалист(СК)(менеджер или модератор)
 *
 * @author Filipp Stavcev
 */
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class InsuranceSpecialist {

    /**
     * id специалиста СК
     */
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID insuranceSpecialistId;

    /**
     * Имя специалиста СК
     */
    @Column(length = 40, nullable = false)
    private String firstName;

    /**
     * Фамилия специалиста СК
     */
    @Column(length = 40, nullable = false)
    private String lastName;

    /**
     * Отчество специалиста СК
     */
    @Column(length = 40)
    private String middleName;

    /**
     * Должность специалиста СК
     */
    @Column(length = 50, nullable = false)
    private String position;

    /**
     * Электронная почта специалиста СК
     */
    @Column(length = 130, nullable = false)
    private String email;

    /**
     * Дата регистрации специалиста СК
     */
    @Column(nullable = false)
    private LocalDateTime registrationDate;

    /**
     * Является ли специалист модератором
     */
    @Column(nullable = false)
    private boolean isModerator;

    /**
     * Список компаний, связанных с данным специалистом СК
     */
    @OneToMany(mappedBy = "insuranceSpecialist")
    private List<Company> companies;

    /**
     * Список телефонов, связанных с данным специалистом СК
     */
    @OneToMany(mappedBy = "insuranceSpecialist")
    private List<Phone> phones;
}
