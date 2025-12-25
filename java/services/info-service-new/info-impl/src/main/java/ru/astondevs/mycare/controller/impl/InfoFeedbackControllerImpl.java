package ru.astondevs.mycare.controller.impl;

import static net.logstash.logback.argument.StructuredArguments.keyValue;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.RestController;
import ru.astondevs.mycare.controller.InfoFeedbackController;
import ru.astondevs.mycare.dto.request.CreateFeedBackDtoRequest;
import ru.astondevs.mycare.dto.request.FeedbackDto;
import ru.astondevs.mycare.dto.request.UpdateFeedbackDto;
import ru.astondevs.mycare.dto.response.FeedbackDtoResponse;
import ru.astondevs.mycare.dto.response.FeedbackGetResponseDto;
import ru.astondevs.mycare.model.enums.FeedbackStatus;
import ru.astondevs.mycare.service.InfoFeedbackService;

/**
 * Контроллер для {@linkplain  ru.astondevs.mycare.model.entity.Feedback} управления информацией об
 * обратной связи
 */
@RestController
@RequiredArgsConstructor
@Slf4j
public class InfoFeedbackControllerImpl implements InfoFeedbackController {

    private final InfoFeedbackService infoFeedbackService;

    @Override
    public FeedbackDtoResponse sendFeedback(FeedbackDto feedbackDto) {
        log.info("запрос для немедленного запуска публикации Outbox-событий в Kafka.");
        return infoFeedbackService.sendFeedback(feedbackDto);
    }

    @Override
    public List<FeedbackGetResponseDto> getFeedback(FeedbackStatus status, Boolean hasResponse,
        LocalDate dateFrom, LocalDate dateTo, Pageable pageable) {
        log.info("запрос на получение всех блокировок с сортировкой и пагинацией",
            keyValue("status", status),
            keyValue("hasResponse", hasResponse),
            keyValue("dateFrom", dateFrom),
            keyValue("dateTo", dateTo),
            keyValue("pageable", pageable));
        return infoFeedbackService.getFeedback(status, hasResponse, dateFrom, dateTo, pageable);
    }

    @Override
    public UUID addFeedback(CreateFeedBackDtoRequest feedbackDto) {
        log.info("запрос для создания отзыва",
            keyValue("userId", feedbackDto.userId().toString()),
            keyValue("firstName", feedbackDto.firstName()),
            keyValue("lastName", feedbackDto.lastName()),
            keyValue("shortName", feedbackDto.shortName()),
            keyValue("isIndividual", feedbackDto.isIndividual()),
            keyValue("text", feedbackDto.text()),
            keyValue("rating", feedbackDto.rating()));
        return infoFeedbackService.createFeedback(feedbackDto);
    }

    @Override
    public void updateFeedback(UUID feedbackId, UpdateFeedbackDto dto) {
        log.info("запрос для обновления отзыва",
            keyValue("feedbackId", feedbackId.toString()),
            keyValue("status", dto.status()),
            keyValue("insResponse", dto.insResponse()));
        infoFeedbackService.updateFeedback(feedbackId, dto);
    }
}
