package ru.astondevs.mycare.repository;


import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import ru.astondevs.mycare.model.entity.Document;
import ru.astondevs.mycare.model.projection.DocumentProjection;
import ru.astondevs.mycare.util.queries.CustomQueries;

/**
 * Репозиторий для получения данных из таблицы Documents
 *
 * @author Ivan Sakharov
 * @since 10/21/2025
 */

public interface DocumentsRepository extends JpaRepository<Document, UUID> {
	
	/**
	 * Метод для получения всех документов компании через представителя компании
	 *
	 * @param companyId уникальный идентификатор компании
	 * @return список проекций документов
	 */
	@Query(CustomQueries.GET_ALL_DOCUMENTS_BY_COMPANY_ID)
	List<DocumentProjection> getDocumentsByCompanyId(
		UUID companyId);
}