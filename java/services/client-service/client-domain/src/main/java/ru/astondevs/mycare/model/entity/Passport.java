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
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Сущность для представления паспорта клиента.
 * <p>
 * Хранит данные паспорта физического лица, включая серию, номер, код подразделения и дату выдачи.
 *
 * @author Александр Зуев
 * @since 1.0
 */
@Entity
@Table(name = "clients_passports", schema = "client_service")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Passport {

    /**
     * Уникальный идентификатор паспорта.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id")
    private UUID id;

    /**
     * Серия паспорта.
     */
    @Column(name = "series", length = 4, nullable = false)
    private String series;

    /**
     * Номер паспорта.
     */
    @Column(name = "number", length = 8, nullable = false)
    private String number;

    /**
     * Код подразделения, выдавшего паспорт.
     */
    @Column(name = "department_code", length = 7, nullable = false)
    private String departmentCode;

    /**
     * Название подразделения, выдавшего паспорт.
     */
    @Column(name = "department", nullable = false)
    private String department;

    /**
     * Дата выдачи паспорта.
     */
    @Column(name = "issue_date", nullable = false)
    private LocalDate issueDate;

    /**
     * Связанный клиент.
     */
    @ManyToOne
    @JoinColumn(name = "client_id", nullable = false, unique = true)
    private Client client;
}