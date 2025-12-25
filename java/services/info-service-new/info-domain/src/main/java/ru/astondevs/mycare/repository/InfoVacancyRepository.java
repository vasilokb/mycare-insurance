package ru.astondevs.mycare.repository;

import jakarta.persistence.criteria.Predicate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import ru.astondevs.mycare.model.entity.Vacancy;
import ru.astondevs.mycare.model.enums.VacancyStatus;

public interface InfoVacancyRepository extends JpaRepository<Vacancy, UUID>,
    JpaSpecificationExecutor<Vacancy> {

    List<Vacancy> findByIsActiveTrue();

    /**
     * Метод возвращающий страницу с {@linkplain Vacancy}, отфильтрованную и отсортированную
     * согласно полученным параметрам
     *
     * @param status    - статус вакансии
     * @param isUpdated - изменена ли вакансия за текущие сутки
     * @param pageable  - пагинация
     * @return - страница с {@linkplain Vacancy}
     */
    default Page<Vacancy> findByFilters(
        VacancyStatus status,
        Boolean isUpdated,
        Pageable pageable) {

        return findAll((root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (status != null) {
                predicates.add(cb.equal(root.get("status"), status));
            }

            if (isUpdated != null) {
                if (isUpdated) {
                    predicates.add(
                        cb.greaterThan(root.get("updateAt"), LocalDateTime.now().minusDays(1)));
                } else {
                    predicates.add(
                        cb.lessThan(root.get("updateAt"), LocalDateTime.now().minusDays(1)));
                }
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        }, pageable);
    }
}
