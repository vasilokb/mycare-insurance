package ru.astondevs.mycare.model.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import java.math.BigDecimal;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import ru.astondevs.mycare.model.enums.AircraftType;
import ru.astondevs.mycare.model.enums.FlightPurpose;

/**
 * Программа страхования воздушного судна
 *
 * @author Ruslan Radevich
 */
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AviationProgram {

    /**
     * Уникальный идентификатор полета
     */
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID aviationProgramId;

    /**
     *  Тип самолета
     */
    @Column(nullable = false)
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    private AircraftType aircraftType;

    /**
     * Цель полета
     */
    @Column(nullable = false)
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    private FlightPurpose flightPurpose;

    /**
     * Сумма гражданской ответственности
     */
    @Column(nullable = false)
    private BigDecimal amountCivilLiability;

    /**
     * Соответствие квалификации пилота требованиям
     */
    @Column(nullable = false)
    private Boolean pilotQualification;

    /**
     * id самолета
     */
    @OneToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(name = "aircraft_id")
    private Aircraft aircraft;

    /**
     * id людей на борту
     */
    @OneToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(name = "people_on_board_id")
    private PeopleOnBoard peopleOnBoard;
}
