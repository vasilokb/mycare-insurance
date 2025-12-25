package ru.astondevs.mycare.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Уполномоченное лицо компании (представитель компании)
 *
 * @author Filipp Stavcev
 */
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "person_for_contact")
public class PersonForContact {

    /**
     * id уполномоченного лица
     */
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID personForContactId;

    /**
     * Имя уполномоченного лица
     */
    @Column(length = 40, nullable = false)
    private String firstName;

    /**
     * Фамилия уполномоченного лица
     */
    @Column(length = 40, nullable = false)
    private String lastName;

    /**
     * Отчество уполномоченного лица
     */
    @Column(length = 40)
    private String middleName;

    /**
     * Должность уполномоченного лица
     */
    @Column(length = 50, nullable = false)
    private String position;

    /**
     * Дата регистрации уполномоченного лица
     */
    @Column(nullable = false)
    private LocalDateTime registrationDate;

    /**
     * Разрешено ли подписание уполномоченному лицу
     */
    @Column(nullable = false)
    private boolean isSigningAllowed;

    /**
     * Заблокирован ли уполномоченный контакт
     */
    @Column(nullable = false)
    private boolean isBlocked;

    /**
     * Серия паспорта уполномоченного лица
     */
    @Column(nullable = false, length = 10)
    private String series;

    /**
     * Номер паспорта уполномоченного лица
     */
    @Column(nullable = false, length = 10)
    private String number;

    /**
     * Кем выдан паспорт уполномоченного лица
     */
    @Column(nullable = false, length = 100)
    private String issuedBy;

    /**
     * Дата выдачи паспорта уполномоченного лица
     */
    @Column(nullable = false)
    private LocalDate issueDate;

    /**
     * Срок действия паспорта уполномоченного лица
     */
    @Column(nullable = false)
    private LocalDate validUntil;

    /**
     * День рождения уполномоченного лица
     */
    @Column(nullable = false)
    private LocalDate birthday;

    /**
     * Компания, с которой связано уполномоченное лицо
     */
    @ManyToOne
    @JoinColumn(name = "company_id", nullable = false)
    private Company company;
}
