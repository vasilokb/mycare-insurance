package ru.astondevs.mycare.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import ru.astondevs.mycare.model.entity.Company;
import ru.astondevs.mycare.model.projection.DetailedCompanyInformationProjection;
import ru.astondevs.mycare.util.queries.CustomQueries;

public interface CompanyRepository extends JpaRepository<Company, UUID> {
	
	long countByIdIn(List<UUID> ids);
	
	/**
	 * Метод получения детальной информации по компании
	 *
	 * @param companyId уникальный идентификатор компании
	 * @return проекцию детальной информации по компании
	 */
	@Query(CustomQueries.GET_DETAILED_COMPANY_INFO_BY_COMPANY_ID)
	Optional<DetailedCompanyInformationProjection> findDetailedCompanyInformationById(
		UUID companyId);
}
