package ru.astondevs.mycare.model.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import ru.astondevs.mycare.enums.GenderType;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Профиль пользователя (физ.лицо)
 *
 * @author Filipp Stavcev
 */
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Individual {

    /**
     * id физ.лица
     */
    @Id
    private UUID individualId;

    /**
     * Электронная почта физ.лица
     */
    @Column(nullable = false, length = 130)
    private String email;

    /**
     * Имя физ.лица
     */
    @Column(nullable = false, length = 40)
    private String firstName;

    /**
     * Фамилия физ.лица
     */
    @Column(nullable = false, length = 40)
    private String lastName;

    /**
     * Отчество физ.лица
     */
    @Column(nullable = false, length = 40)
    private String middleName;

    /**
     * Пол физ.лица
     */
    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    @Column(name = "gender",nullable = false)
    private GenderType gender;

    /**
     * Дата рождения физ.лица
     */
    @Column(nullable = false)
    private LocalDate birthday;

    /**
     * Дата регистрации физ.лица
     */
    @Column(nullable = false)
    private LocalDateTime registrationDate;

    /**
     * Разрешение на обратную связь для физ.лица
     */
    @Column(nullable = false)
    private boolean isFeedbackAllowed;

    /**
     * Серия паспорта физ.лица
     */
    @Column(length = 10)
    private String series;

    /**
     * Номер паспорта физ.лица
     */
    @Column(length = 10)
    private String number;

    /**
     * Кем выдан паспорт физ.лица
     */
    @Column(length = 100)
    private String issuedBy;

    /**
     * Дата выдачи паспорта физ.лица
     */
    private LocalDate issueDate;

    /**
     * Срок действия паспорта физ.лица
     */
    private LocalDate validUntil;

    /**
     * Архив документов физ.лица
     */
    @OneToMany(mappedBy = "individual", cascade = CascadeType.PERSIST)
    private List<IndividualArchive> individualArchives;
}
