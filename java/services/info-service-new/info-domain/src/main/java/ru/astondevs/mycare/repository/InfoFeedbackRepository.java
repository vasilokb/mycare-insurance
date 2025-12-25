package ru.astondevs.mycare.repository;

import jakarta.persistence.criteria.Predicate;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import ru.astondevs.mycare.model.entity.Feedback;
import ru.astondevs.mycare.model.enums.FeedbackStatus;

/**
 * Репозиторий для взаимодействия с {@linkplain Feedback}
 */
public interface InfoFeedbackRepository extends JpaRepository<Feedback, Long>,
    JpaSpecificationExecutor<Feedback> {

    /**
     * Метод возвращающий страницу с {@linkplain Feedback}, отфильтрованный и отсортированный
     * согласно полученным параметрам
     *
     * @param status     - статус отзыва
     * @param hasResponse - имеет ли отзыв ответ
     * @param dateFrom   - отзыв оставлен после этой даты
     * @param dateTo     - отзыв обновлен до этой даты
     * @param pageable   - пагинация
     * @return - страница с {@linkplain Feedback}
     */
    default Page<Feedback> findByFilters(FeedbackStatus status, Boolean hasResponse,
        LocalDate dateFrom, LocalDate dateTo, Pageable pageable) {

        return findAll((root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            // Обязательный параметр status
            predicates.add(cb.equal(root.get("status"), status));

            // Обработка hasResponse
            if (hasResponse != null) {
                if (hasResponse) {
                    predicates.add(cb.isNotNull(root.get("insResponse")));
                } else {
                    predicates.add(cb.isNull(root.get("insResponse")));
                }
            }

            // Фильтрация по дате startDatetime
            if (dateFrom != null) {
                predicates.add(cb.greaterThanOrEqualTo(root.get("startDatetime"), dateFrom));
            }

            // Фильтрация по дате updateDatetime
            if (dateTo != null) {
                predicates.add(cb.lessThanOrEqualTo(root.get("updateDatetime"), dateTo));
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        }, pageable);
    }

    /**
     * Метод, возвращающий {@linkplain Feedback} по ID
     */
    Optional<Feedback> findByFeedbackId(UUID feedbackId);
}
