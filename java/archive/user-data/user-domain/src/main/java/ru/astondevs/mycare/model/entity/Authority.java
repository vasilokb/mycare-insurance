package ru.astondevs.mycare.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import ru.astondevs.mycare.enums.AuthorityDocumentType;
import java.time.LocalDate;
import java.util.UUID;

/**
 * Документ-основание (доверенность, устав)
 *
 * @author Filipp Stavcev
 */
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Authority {

    /**
     * id документа-основания
     */
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID authorityId;

    /**
     * Тип документа-основания (например, доверенность, устав)
     */
    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    @Column(nullable = false)
    private AuthorityDocumentType type;

    /**
     * Дата начала действия документа
     */
    @Column(nullable = false)
    private LocalDate startDate;

    /**
     * Дата окончания действия документа
     */
    @Column(nullable = false)
    private LocalDate expirationDate;

    /**
     * Номер документа-основания
     */
    @Column(length = 50, nullable = false)
    private String number;

    /**
     * Лицо для контакта, связанное с данным документом-основанием
     */
    @ManyToOne
    @JoinColumn(name = "person_for_contact_id")
    private PersonForContact personForContact;
}
