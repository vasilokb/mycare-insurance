package ru.astondevs.mycare.repository.feedback;

import java.util.UUID;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Mono;
import ru.astondevs.mycare.model.entity.Feedback;

public interface FeedbackRepository
    extends ReactiveCrudRepository<Feedback, UUID>, FeedbackCustomRepository {

  /** Метод, возвращающий {@linkplain Feedback} по ID */
  Mono<Feedback> findByFeedbackId(UUID feedbackId);
}
