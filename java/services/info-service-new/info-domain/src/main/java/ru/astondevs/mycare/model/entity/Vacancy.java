package ru.astondevs.mycare.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.UpdateTimestamp;
import org.hibernate.type.SqlTypes;
import ru.astondevs.mycare.model.enums.EmploymentType;
import ru.astondevs.mycare.model.enums.ScheduleType;
import ru.astondevs.mycare.model.enums.VacancyStatus;


import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Вакансия
 *
 * @author Zolin Egor
 */
@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Vacancy {

    /**
     * Уникальный id вакансии
     */
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID vacancyId;

    /**
     * Название вакансии
     */
    @Column(nullable = false, length = 50)
    private String title;

    /**
     * Описание вакансии
     */
    @Column(name = "short_description", nullable = false, length = 200)
    private String descriptionShort;

    /**
     * Зарплата
     */
    @Column(nullable = false)
    private BigDecimal salary;

    /**
     * Задачи
     */
    @Column(nullable = false, length = 1000)
    private String tasks;

    /**
     * Условия
     */
    @Column(nullable = false, length = 1000)
    private String offers;

    /**
     * Требования
     */
    @Column(nullable = false, length = 1000)
    private String requirements;

    /**
     * ID контакта, ответственного за вакансию
     */
    @ManyToOne
    @JoinColumn(name = "contact_id")
    private Contact contact;

    /**
     * Дата публикации вакансии
     */
    @Column(nullable = false)
    private LocalDate publicationDate;

    /**
     * Статус вакансии
     */
    @JdbcTypeCode(SqlTypes.BOOLEAN)
    @Column(nullable = false)
    private Boolean isActive;

    /**
     * Статус вакансии ("Черновик", "Опубликована", "Закрыта")
     */
    @Column(nullable = false)
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    private VacancyStatus status;

    /**
     * Дата создания вакансии
     */
    @CreationTimestamp
    @Column(nullable = false)
    private LocalDateTime createdAt;

    /**
     * Дата обновления вакансии
     */
    @UpdateTimestamp
    @Column(nullable = false)
    private LocalDateTime updateAt;

    /**
     * Образование
     */
    @Column(nullable = false, length = 250)
    private String education;

    /**
     * Опыт работы
     */
    @Column(nullable = false, length = 250)
    private String experience;

    /**
     * Навыки
     */
    @Column(nullable = false, length = 250)
    private String skills;

    /**
     * Тип занятости ("Полная занятость", "Частичная занятость")
     */
    @Column(nullable = false)
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    private EmploymentType employmentType;

    /**
     * График работы ("Гибкий график", "Сменный график", "Стандартный график")
     */
    @Column(nullable = false)
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    private ScheduleType scheduleType;

    /**
     * Место работы (офис)
     */
    @ManyToOne
    @JoinColumn(name = "office_id")
    private Office office;

    /**
     * Изменена ли вакансия за текущие сутки
     */
    @JdbcTypeCode(SqlTypes.BOOLEAN)
    @Column(nullable = false)
    private Boolean isUpdated;
}
