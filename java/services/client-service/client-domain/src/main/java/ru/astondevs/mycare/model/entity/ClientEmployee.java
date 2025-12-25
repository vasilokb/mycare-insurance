package ru.astondevs.mycare.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Сущность для связи клиента с сотрудниками страховой компании.
 * <p>
 * Хранит связи между клиентами и специалистами (IC-специалистами), управляющими клиентами.
 *
 * @author Александр Зуев
 * @since 1.0
 */
@Entity
@Table(name = "clients_employees", schema = "client_service")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@NamedQueries({
    @NamedQuery(
        name = "ClientEmployee.findAllByEmployeeId",
        query = """
            SELECT c
            FROM ClientEmployee c
            JOIN FETCH c.client cl
            WHERE c.insuranceSpecialistIc = :employeeId
            """),
    @NamedQuery(
        name = "ClientEmployee.detachIndividualsByInsuranceSpecialistIc",
        query = """
            UPDATE ClientEmployee c
            SET c.insuranceSpecialistIc = null
            WHERE c.insuranceSpecialistIc = :employeeId
                    AND c.client.id = :clientId
            """)
})
public class ClientEmployee {

    /**
     * Уникальный идентификатор связи.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id")
    private UUID id;

    /**
     * Связанный клиент.
     */
    @ManyToOne
    @JoinColumn(name = "client_id", nullable = false)
    private Client client;

    /**
     * Идентификатор страхового специалиста IC.
     */
    @Column(name = "insurance_speсialist_ic")
    private UUID insuranceSpecialistIc;

    /**
     * Идентификатор специалиста по претензиям IC.
     */
    @Column(name = "claim_specialist_ic")
    private UUID claimSpecialistIc;

    /**
     * Идентификатор менеджера VIP-клиентов IC.
     */
    @Column(name = "vip_client_manager_ic")
    private UUID vipClientManagerIc;
}