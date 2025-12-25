package ru.astondevs.mycare.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.time.LocalDate;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Страхуемое воздушное судно
 *
 * @author Ruslan Radevich
 */
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Aircraft {

    /**
     * id самолета
     */
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID aircraftId;

    /**
     * ФИО пилота
     */
    @Column(nullable = false)
    private String operatorName;

    /**
     * Регистрационный номер самолета (бортовой номер)
     */
    @Column(nullable = false, length = 8)
    private String registrationNumber;

    /**
     * Номер сертификата летной годности самолета
     */
    @Column(nullable = false, length = 5)
    private String certificateNumber;

    /**
     * Дата окончания действия сертификата летной годности
     */
    @Column(nullable = false)
    private LocalDate certificateValidity;
}
