package ru.astondevs.mycare.repository;

import jakarta.persistence.criteria.Predicate;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import ru.astondevs.mycare.model.entity.InsuranceClaim;
import ru.astondevs.mycare.model.enums.InsuranceStatus;

/**
 * Репозиторий для страховых требований
 *
 * @author Pavel Zhykhar
 */
public interface InsuranceClaimRepository extends JpaRepository<InsuranceClaim, UUID>,
    JpaSpecificationExecutor<InsuranceClaim> {

    @Query("""
        SELECT DISTINCT ic FROM InsuranceClaim ic 
                   JOIN ic.propertyAgreement pa 
                   JOIN pa.propertyInsuranceId pi 
                   LEFT JOIN pi.address 
                   WHERE pi.individualId = :individualId
        """)
    List<InsuranceClaim> findClaimsByIndividualId(UUID individualId);

    default Page<InsuranceClaim> findByFilters(InsuranceStatus status,
        LocalDate dateFrom, LocalDate dateTo, Pageable pageable) {

        if (pageable.getPageSize() > 100) {
            pageable = PageRequest.of(
                pageable.getPageNumber(),
                100, // максимальный лимит
                pageable.getSort()
            );
        }

        return findAll((root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            // Обязательный параметр status
            predicates.add(cb.equal(root.get("claimStatus"), status));

            // Фильтрация по дате dateFrom
            if (dateFrom != null) {
                predicates.add(cb.greaterThanOrEqualTo(root.get("dateOfClaim"), dateFrom));
            }

            // Фильтрация по дате dateTo
            if (dateTo != null) {
                predicates.add(cb.lessThanOrEqualTo(root.get("dateOfClaim"), dateTo));
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        }, pageable);
    }
}
