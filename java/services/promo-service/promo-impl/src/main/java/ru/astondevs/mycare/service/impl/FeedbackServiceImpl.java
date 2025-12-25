package ru.astondevs.mycare.service.impl;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.reactive.TransactionalOperator;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import ru.astondevs.mycare.dto.request.CreateFeedBackDtoRequest;
import ru.astondevs.mycare.dto.request.UpdateFeedbackRequestDto;
import ru.astondevs.mycare.dto.response.FeedbackDtoResponse;
import ru.astondevs.mycare.dto.response.FeedbackGetResponseDto;
import ru.astondevs.mycare.kafka.service.KafkaProducerService;
import ru.astondevs.mycare.mapper.FeedbackMapper;
import ru.astondevs.mycare.model.entity.Feedback;
import ru.astondevs.mycare.model.enums.FeedbackStatus;
import ru.astondevs.mycare.repository.ModeratorRepository;
import ru.astondevs.mycare.repository.feedback.FeedbackRepository;
import ru.astondevs.mycare.service.FeedbackService;
import ru.astondevs.mycare.starterexceptionhandler.exception.ApplicationException;
import ru.astondevs.mycare.starterexceptionhandler.exception.NotFoundException;
import ru.astondevs.mycare.util.TextConst;

@Slf4j
@Service
@RequiredArgsConstructor
public class FeedbackServiceImpl implements FeedbackService {

  private final FeedbackMapper feedbackMapper;
  private final ModeratorRepository moderatorRepository;
  private final FeedbackRepository feedbackRepository;
  private final KafkaProducerService kafkaProducerService;
  private final ObjectMapper objectMapper;
  private final TransactionalOperator transactionalOperator;

  /**
   * Отправляет отзыв, сохраняет его в БД и публикует в Kafka.
   *
   * @param dto ДТО с информацией об отзыве
   * @return ДТО с информацией об сохраненном отзыве
   * @throws ApplicationException если сериализация ДТО не удалось
   */
  @Override
  public Mono<FeedbackDtoResponse> sendFeedback(CreateFeedBackDtoRequest dto) {
    return moderatorRepository
        .findFirstByUserId(dto.userId())
        .switchIfEmpty(
            Mono.error(new NotFoundException(TextConst.MODERATOR_NOT_FOUND + dto.userId())))
        .map(
            moderator -> {
              Feedback feedback = feedbackMapper.toFeedback(dto);
              feedback.setModeratorId(moderator.getInsuranceSpecialistId());
              feedback.setStatus(FeedbackStatus.NEW);
              feedback.setStartDatetime(LocalDateTime.now());
              feedback.setUpdateDatetime(LocalDateTime.now());
              return feedback;
            })
        .flatMap(feedbackRepository::save)
        .flatMap(
            saved ->
                Mono.fromCallable(() -> serializeFeedbackForKafka(saved))
                    .flatMap(
                        message ->
                            kafkaProducerService
                                .sendMessage(
                                    TextConst.FEEDBACK_POSTED_TOPIC,
                                    saved.getFeedbackId().toString(),
                                    message)
                                .thenReturn(feedbackMapper.toFeedbackDtoResponse(saved))))
        .as(transactionalOperator::transactional);
  }

  private String serializeFeedbackForKafka(Feedback saved) {
    try {
      return objectMapper.writeValueAsString(feedbackMapper.toFeedbackKafkaDto(saved));
    } catch (JsonProcessingException e) {
      throw new ApplicationException(
          HttpStatus.INTERNAL_SERVER_ERROR, "Не удалось сериализовать DTO отзыва");
    }
  }

  /**
   * Получения отфильтрованного и отсортированного списка отзывов с пагинацией
   *
   * @return Список {@linkplain FeedbackGetResponseDto}
   */
  @Override
  public Flux<FeedbackGetResponseDto> getFeedback(
      FeedbackStatus status,
      Boolean hasResponse,
      LocalDate dateFrom,
      LocalDate dateTo,
      Pageable pageable) {

    return feedbackRepository
        .findByFilters(status, hasResponse, dateFrom, dateTo, pageable)
        .switchIfEmpty(Mono.error(new NotFoundException(TextConst.FEEDBACKS_NOT_FOUND)))
        .map(feedbackMapper::toFeedbackGetResponseDto);
  }

  /**
   * Создает новый отзыв и сохраняет его в БД
   *
   * @param dto ДТО с данными отзыва
   * @return UUID созданного отзыва
   * @throws NotFoundException если модератор не найден
   */
  @Override
  public Mono<UUID> createFeedback(CreateFeedBackDtoRequest dto) {
    return moderatorRepository
        .findFirstByUserId(dto.userId())
        .flatMap(
            moderator -> {
              log.info("Moderator найден: {}", moderator);
              return Mono.just(moderator);
            })
        .switchIfEmpty(
            Mono.defer(
                () -> {
                  log.warn("Moderator не найден для userId: {}", dto.userId());
                  return Mono.error(new NotFoundException(TextConst.MODERATOR_NOT_FOUND));
                }))
        .flatMap(
            moderator -> {
              Feedback feedback = new Feedback();
              feedback.setUserId(dto.userId());
              feedback.setShortName(dto.shortName());
              feedback.setIsIndividual(dto.isIndividual());
              feedback.setText(dto.text());
              feedback.setRating(dto.rating());
              feedback.setModeratorId(moderator.getInsuranceSpecialistId());
              feedback.setStatus(FeedbackStatus.NEW);
              feedback.setStartDatetime(LocalDateTime.now());
              feedback.setUpdateDatetime(LocalDateTime.now());
              return feedbackRepository.save(feedback).map(Feedback::getFeedbackId);
            });
  }

  /**
   * Обновление отзыва
   *
   * @param feedbackId - ID отзыва
   * @param requestDto - дто с новым статусом и ответом компании
   */
  @Transactional
  @Override
  public Mono<Void> updateFeedback(UUID feedbackId, UpdateFeedbackRequestDto requestDto) {
    return feedbackRepository
        .findByFeedbackId(feedbackId)
        .switchIfEmpty(Mono.error(new NotFoundException(TextConst.FEEDBACK_NOT_FOUND)))
        .flatMap(
            feedback -> {
              feedback.setStatus(requestDto.status());
              if (requestDto.insResponse() != null) {
                feedback.setInsResponse(requestDto.insResponse());
              }
              return feedbackRepository.save(feedback).then();
            })
        .as(transactionalOperator::transactional);
  }
}
