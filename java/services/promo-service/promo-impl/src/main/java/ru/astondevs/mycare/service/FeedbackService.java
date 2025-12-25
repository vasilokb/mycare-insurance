package ru.astondevs.mycare.service;

import java.time.LocalDate;
import java.util.UUID;
import org.springframework.data.domain.Pageable;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import ru.astondevs.mycare.dto.request.CreateFeedBackDtoRequest;
import ru.astondevs.mycare.dto.request.UpdateFeedbackRequestDto;
import ru.astondevs.mycare.dto.response.FeedbackDtoResponse;
import ru.astondevs.mycare.dto.response.FeedbackGetResponseDto;
import ru.astondevs.mycare.model.entity.Feedback;
import ru.astondevs.mycare.model.enums.FeedbackStatus;

/**
 * Сервис для работы с {@linkplain Feedback}
 */
public interface FeedbackService {

    Mono<FeedbackDtoResponse> sendFeedback(CreateFeedBackDtoRequest dto);

    /**
     * Получения отфильтрованного и отсортированного списка отзывов с пагинацией
     *
     * @return Список {@linkplain FeedbackGetResponseDto}
     */
    Flux<FeedbackGetResponseDto> getFeedback(FeedbackStatus status, Boolean hasResponse,
                                             LocalDate dateFrom, LocalDate dateTo, Pageable pageable);

    /**
     * Создание отзыва
     *
     * @return {@linkplain CreateFeedBackDtoRequest}
     */
    Mono<UUID> createFeedback(CreateFeedBackDtoRequest dto);

    /**
     * Обновление отзыва
     *
     * @param feedbackId - ID отзыва
     * @param requestDto - дто с новым статусом и ответом компании
     */
    Mono<Void> updateFeedback(UUID feedbackId, UpdateFeedbackRequestDto requestDto);

}
