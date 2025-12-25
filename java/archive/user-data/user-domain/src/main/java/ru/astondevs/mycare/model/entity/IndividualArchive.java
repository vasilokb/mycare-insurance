package ru.astondevs.mycare.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

/**
 * Архив документов из профиля пользователя
 *
 * @author Filipp Stavcev
 */
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "individual_archive")
@Builder
@Accessors(chain = true)
public class IndividualArchive {

    /**
     * id архива документов
     */
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "individual_archive_id")
    private UUID id;

    /**
     * Физ.лицо, связанное с данным архивом
     */
    @ManyToOne
    @JoinColumn(name = "individual_id")
    private Individual individual;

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
    @Column(length = 40)
    private String middleName;

    /**
     * Серия паспорта физ.лица
     */
    @Column(nullable = false, length = 10)
    private String series;

    /**
     * Номер паспорта физ.лица
     */
    @Column(nullable = false, length = 10)
    private String number;

    /**
     * Кем выдан паспорт физ.лица
     */
    @Column(nullable = false, length = 100)
    private String issuedBy;

    /**
     * Дата выдачи паспорта физ.лица
     */
    @Column(nullable = false)
    private LocalDate issueDate;

    /**
     * Дата окончания срока действия документа
     */
    @Column(nullable = false)
    private Instant deactivationDate;
}
