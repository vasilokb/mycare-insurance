package ru.astondevs.mycare.service.impl;

import static ru.astondevs.mycare.util.ExceptionMessage.EXCEPTION_MESSAGE_PATTERN;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.text.MessageFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.astondevs.mycare.dto.request.CreateFeedBackDtoRequest;
import ru.astondevs.mycare.dto.request.FeedbackDto;
import ru.astondevs.mycare.dto.request.UpdateFeedbackDto;
import ru.astondevs.mycare.dto.response.FeedbackDtoResponse;
import ru.astondevs.mycare.dto.response.FeedbackGetResponseDto;
import ru.astondevs.mycare.exception.FeedbackNotFoundException;
import ru.astondevs.mycare.exception.ModeratorNotFoundException;
import ru.astondevs.mycare.kafka.service.KafkaProducerService;
import ru.astondevs.mycare.mapper.FeedbackMapper;
import ru.astondevs.mycare.model.entity.Feedback;
import ru.astondevs.mycare.model.entity.Moderator;
import ru.astondevs.mycare.model.enums.FeedbackStatus;
import ru.astondevs.mycare.repository.InfoFeedbackRepository;
import ru.astondevs.mycare.repository.InfoModeratorRepository;
import ru.astondevs.mycare.service.InfoFeedbackService;
import ru.astondevs.mycare.util.ExceptionMessage;
import ru.astondevs.mycare.util.LocalDateTimeAdapter;
import ru.astondevs.mycare.util.TextConst;

@Service
@RequiredArgsConstructor
public class InfoFeedbackServiceImpl implements InfoFeedbackService {

    private final FeedbackMapper feedbackMapper;
    private final InfoModeratorRepository infoModeratorRepository;
    private final InfoFeedbackRepository infoFeedbackRepository;
    private final KafkaProducerService kafkaProducerService;

    @Transactional
    @Override
    public FeedbackDtoResponse sendFeedback(FeedbackDto dto) {
        Moderator moderator = infoModeratorRepository.findByUserId(dto.userId()).
            orElseThrow(() -> new ModeratorNotFoundException(
                MessageFormat.format(EXCEPTION_MESSAGE_PATTERN, ExceptionMessage.MODERATOR_NOT_FOUND,
                    dto.userId().toString())));

        Feedback feedback = feedbackMapper.toFeedback(dto);
        feedback.setModerator(moderator);
        feedback.setStatus(FeedbackStatus.NEW);

        infoFeedbackRepository.save(feedback);

        Gson gson = new GsonBuilder().registerTypeAdapter(LocalDateTime.class,
            new LocalDateTimeAdapter()).create();

        String message = gson.toJson(feedbackMapper.toFeedbackKafkaDto(feedback));
        kafkaProducerService.sendMessage(TextConst.FEEDBACK_POSTED_TOPIC,
            feedback.getFeedbackId().toString(),
            message);

        return feedbackMapper.toFeedbackDtoResponse(feedback);
    }

    /**
     * Получения отфильтрованного и отсортированного списка отзывов с пагинацией
     *
     * @return Список {@linkplain FeedbackGetResponseDto}
     */
    @Transactional(readOnly = true)
    @Override
    public List<FeedbackGetResponseDto> getFeedback(FeedbackStatus status, Boolean hasResponse,
        LocalDate dateFrom, LocalDate dateTo, Pageable pageable) {
        Page<Feedback> feedbackPage = infoFeedbackRepository.findByFilters(status, hasResponse,
            dateFrom, dateTo, pageable);
        if (feedbackPage.isEmpty()) {
            throw new FeedbackNotFoundException(
                MessageFormat.format(EXCEPTION_MESSAGE_PATTERN, ExceptionMessage.FEEDBACKS_NOT_FOUND,
                    status));
        }
        return feedbackPage.map(feedbackMapper::toFeedbackGetResponseDto).getContent();
    }

    @Transactional
    @Override
    public UUID createFeedback(CreateFeedBackDtoRequest dto) {
        Moderator moderator = infoModeratorRepository.findByUserId(dto.userId())
            .orElseThrow(() -> new ModeratorNotFoundException(
                MessageFormat.format(EXCEPTION_MESSAGE_PATTERN, ExceptionMessage.MODERATOR_NOT_FOUND,
                    dto.userId().toString())));

        Feedback feedback = feedbackMapper.toCreateFeedback(dto);
        feedback.setModerator(moderator);
        feedback.setStatus(FeedbackStatus.NEW);

        Feedback savedFeedback = infoFeedbackRepository.save(feedback);

        return savedFeedback.getFeedbackId();
    }

    /**
     * Обновление отзыва
     *
     * @param feedbackId - ID отзыва
     * @param dto - дто с новым статусом и ответом компании
     */
    @Transactional
    @Override
    public void updateFeedback(UUID feedbackId, UpdateFeedbackDto dto){
        Feedback feedback = infoFeedbackRepository.findByFeedbackId(feedbackId)
            .orElseThrow(() -> new FeedbackNotFoundException(
                MessageFormat.format(EXCEPTION_MESSAGE_PATTERN, ExceptionMessage.FEEDBACKS_NOT_FOUND,
                    feedbackId.toString())));

        feedback.setStatus(dto.status());
        if (dto.insResponse() != null) {
            feedback.setInsResponse(dto.insResponse());
        }

        infoFeedbackRepository.save(feedback);
    }
}

