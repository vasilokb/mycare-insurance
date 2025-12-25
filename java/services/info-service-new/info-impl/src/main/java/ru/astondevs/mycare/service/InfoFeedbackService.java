package ru.astondevs.mycare.service;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import org.springframework.data.domain.Pageable;
import ru.astondevs.mycare.dto.request.CreateFeedBackDtoRequest;
import ru.astondevs.mycare.dto.request.FeedbackDto;
import ru.astondevs.mycare.dto.request.UpdateFeedbackDto;
import ru.astondevs.mycare.dto.response.FeedbackDtoResponse;
import ru.astondevs.mycare.dto.response.FeedbackGetResponseDto;
import ru.astondevs.mycare.model.entity.Feedback;
import ru.astondevs.mycare.model.enums.FeedbackStatus;

/**
 * Сервис для работы с {@linkplain Feedback}
 */
public interface InfoFeedbackService {

    FeedbackDtoResponse sendFeedback(FeedbackDto dto);

    /**
     * Получения отфильтрованного и отсортированного списка отзывов с пагинацией
     *
     * @return Список {@linkplain FeedbackGetResponseDto}
     */
    List<FeedbackGetResponseDto> getFeedback(FeedbackStatus status, Boolean hasResponse,
                                             LocalDate dateFrom, LocalDate dateTo, Pageable pageable);

    /**
     * Создание отзыва
     *
     * @return {@linkplain CreateFeedBackDtoRequest}
     */
    UUID createFeedback(CreateFeedBackDtoRequest dto);

    /**
     * Обновление отзыва
     *
     * @param feedbackId - ID отзыва
     * @param dto - дто с новым статусом и ответом компании
     */
    void updateFeedback(UUID feedbackId, UpdateFeedbackDto dto);
}
