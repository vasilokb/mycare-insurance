package ru.astondevs.mycare.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import java.time.LocalDate;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import ru.astondevs.mycare.model.enums.Country;
import ru.astondevs.mycare.model.enums.InsuranceType;
import ru.astondevs.mycare.model.enums.Sport;

/**
 * Программы страхования в путешествиях
 *
 * @author Nazar Darvesh
 */
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TravelProgram {

    /**
     * id программы страхования
     */
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID travelProgramId;

    /**
     * Дата рождения страхуемой персоны
     */
    @Column(nullable = false)
    private LocalDate birthdate;

    /**
     * Страна посещения
     */
    @Column(nullable = false)
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    private Country country;

    /**
     * Виды спорта в путешествии
     */
    @Column(nullable = false)
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    private Sport sport;

    /**
     * Тип программы страхования
     */
    @Column(nullable = false)
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    private InsuranceType travelProgramType;

    /**
     * Медицинские расходы
     */
    @Column(nullable = false)
    private Boolean medicalCost;

    /**
     * Медицинская транспортировка
     */
    @Column(nullable = false)
    private Boolean medicalTransportation;

    /**
     * Репатриация в случае смерти
     */
    @Column(nullable = false)
    private Boolean deathRepatriation;

    /**
     * Экстренная стоматология
     */
    @Column(nullable = false)
    private Boolean emergStomatology;

    /**
     * Транспортные расходы
     */
    @Column(nullable = false)
    private Boolean transportCost;

    /**
     * Оплата срочных сообщений
     */
    @Column(nullable = false)
    private Boolean urgentMessages;

    /**
     * Потеря и похищение документов
     */
    @Column(nullable = false)
    private Boolean lostDocuments;

    /**
     * Юридическая помощь
     */
    @Column(nullable = false)
    private Boolean legalSupport;

    /**
     * Страхование багажа
     */
    @Column(nullable = false)
    private Boolean baggage;

    /**
     * Ответственность перед третьими лицами
     */
    @Column(nullable = false)
    private Boolean thirdLiability;

    /**
     * Обсервация
     */
    @Column(nullable = false)
    private Boolean observation;

    /**
     * id дополнительного пакета опций
     */
    @OneToOne
    @JoinColumn(name = "options_pack_id")
    private Options optionsPack;
}
