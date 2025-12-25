package ru.astondevs.mycare.repository.news;

import java.util.UUID;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;
import ru.astondevs.mycare.model.entity.News;
import ru.astondevs.mycare.model.enums.NewsStatus;


public interface NewsRepository extends ReactiveCrudRepository<News, UUID>,NewsCustomRepository{

    Flux<News> findByStatus(NewsStatus status);

}
