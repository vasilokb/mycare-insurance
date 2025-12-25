package ru.astondevs.mycare.repository.feedback;

import java.time.LocalDate;
import org.springframework.data.domain.Pageable;
import reactor.core.publisher.Flux;
import ru.astondevs.mycare.model.entity.Feedback;
import ru.astondevs.mycare.model.enums.FeedbackStatus;

public interface FeedbackCustomRepository {
    /**
     // * Метод возвращающий страницу с {@linkplain Feedback}, отфильтрованный и отсортированный
     // * согласно полученным параметрам
     // *
     // * @param status - статус отзыва
     // * @param hasResponse - имеет ли отзыв ответ
     // * @param dateFrom - отзыв оставлен после этой даты
     // * @param dateTo - отзыв обновлен до этой даты
     // * @param pageable - пагинация
     // * @return - страница с {@linkplain Feedback}
     //     */
    Flux<Feedback> findByFilters(FeedbackStatus status,
                                Boolean hasResponse,
                                LocalDate dateFrom,
                                LocalDate dateTo,
                                Pageable pageable);

}
