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
import ru.astondevs.mycare.enums.PhoneType;
import java.util.UUID;

/**
 * Модель телефонных номеров с различными типами владельцев и контактных лиц.
 *
 * @author Filipp Stavcev
 */
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Phone {

    /**
     * id телефонного номера
     */
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID phoneId;

    /**
     * Клиент, связанный с телефонным номером
     */
    @ManyToOne
    @JoinColumn(name = "client_id")
    private Client client;

    /**
     * Физ.лицо, связанное с телефонным номером
     */
    @ManyToOne
    @JoinColumn(name = "individual_id")
    private Individual individual;

    /**
     * Компания, связанная с телефонным номером
     */
    @ManyToOne
    @JoinColumn(name = "company_id")
    private Company company;

    /**
     * Страховой специалист, связанный с телефонным номером
     */
    @ManyToOne
    @JoinColumn(name = "insurance_specialist_id")
    private InsuranceSpecialist insuranceSpecialist;

    /**
     * Уполномоченное лицо компании, связанное с телефонным номером
     */
    @ManyToOne
    @JoinColumn(name = "person_for_contact_id")
    private PersonForContact personForContact;

    /**
     * Тип телефонного номера
     */
    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    @Column(nullable = false)
    private PhoneType type;

    /**
     * Номер телефона
     */
    @Column(nullable = false, length = 15)
    private String phone;
}
