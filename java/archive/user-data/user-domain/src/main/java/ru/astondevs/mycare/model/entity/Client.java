package ru.astondevs.mycare.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import ru.astondevs.mycare.enums.GenderType;

/**
 * Страхуемые лица
 *
 * @author Filipp Stavcev
 */
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Client {

    /**
     * id клиента
     */
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID clientId;

    /**
     * Имя клиента
     */
    @Column(length = 40, nullable = false)
    private String firstName;

    /**
     * Фамилия клиента
     */
    @Column(length = 40, nullable = false)
    private String lastName;

    /**
     * Отчество клиента
     */
    @Column(length = 40)
    private String middleName;

    /**
     * Серия пасспорта
     */
    @Column(length = 4, nullable = false)
    private String series;

    /**
     * Номер пасспорта
     */
    @Column(length = 6, nullable = false)
    private String number;

    /**
     * Кем выдан пасспорт
     */
    @Column(length = 100, nullable = false)
    private String issuedBy;

    /**
     * Дата выдачи пасспорта
     */
    @Column(nullable = false)
    private LocalDate issueDate;

    /**
     * Пол клиента
     */
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private GenderType gender;

    /**
     * Дата рождения клиента
     */
    @Column(nullable = false)
    private LocalDate birthday;

    /**
     * Адрес электронной почты
     */
    @Column(length = 130, nullable = false)
    private String email;

    /**
     * Дата регистрации клиента
     */
    @Column(nullable = false)
    private LocalDateTime registrationDate;
}
