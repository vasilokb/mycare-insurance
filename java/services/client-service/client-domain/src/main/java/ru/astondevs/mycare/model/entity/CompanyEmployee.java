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
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Сущность для связи компании с сотрудниками страховой компании.
 * <p>
 * Хранит связи между компаниями и специалистами (CC-специалистами), управляющими компаниями.
 *
 * @author Александр Зуев
 * @since 1.0
 */
@Entity
@Table(name = "companies_employees", schema = "client_service")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(of = "id")
@Builder
@NamedQueries({
    @NamedQuery(
        name = "CompanyEmployee.searchCompanyByEmployeeIdAndCompanyId",
        query = """
              SELECT COUNT(ce)
              FROM CompanyEmployee ce
              WHERE ce.insuranceSpecialistCc = :employeeId
                        AND ce.company.id IN :companyIds
            """
    ),
    @NamedQuery(
        name = "CompanyEmployee.findAllByInsuranceSpecialistEmployeeId",
        query = """
            SELECT r
            FROM CompanyEmployee r
            JOIN FETCH r.company company
            WHERE r.insuranceSpecialistCc = :employeeId
            """
    ),
    @NamedQuery(
        name = "CompanyEmployee.detachCompanyByInsuranceSpecialist",
        query = """
            UPDATE CompanyEmployee r
            SET r.insuranceSpecialistCc = null
            WHERE r.insuranceSpecialistCc = :employeeId
                    AND r.company.id = :companyId
            """),
    @NamedQuery(
        name = "CompanyEmployee.attachCompaniesToSpecialist",
        query = """
            UPDATE CompanyEmployee r
            SET r.insuranceSpecialistCc = :specialistId
            WHERE r.company.id IN :companyIds
            """)
})
public class CompanyEmployee {

    /**
     * Уникальный идентификатор связи.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id")
    private UUID id;

    /**
     * Связанная компания.
     */
    @ManyToOne
    @JoinColumn(name = "company_id", nullable = false)
    private Company company;

    /**
     * Идентификатор страхового специалиста CC.
     */
    @Column(name = "insurance_specialist_cc")
    private UUID insuranceSpecialistCc;

    /**
     * Идентификатор специалиста по претензиям CC.
     */
    @Column(name = "claim_specialist_cc")
    private UUID claimSpecialistIc;

    /**
     * Идентификатор менеджера VIP-клиентов CC.
     */
    @Column(name = "vip_client_manager_cc")
    private UUID vipClientManagerIc;
}