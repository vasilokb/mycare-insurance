package ru.astondevs.mycare.repository.news;

import java.time.LocalDateTime;
import org.springframework.data.domain.Pageable;
import reactor.core.publisher.Flux;
import ru.astondevs.mycare.model.entity.News;

public interface NewsCustomRepository {
    Flux<News> findByFilters(String titlePart,String textPart, LocalDateTime publicationDateTime,
        Pageable pageable);
}
