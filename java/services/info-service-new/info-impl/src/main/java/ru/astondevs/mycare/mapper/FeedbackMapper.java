package ru.astondevs.mycare.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import ru.astondevs.mycare.dto.kafka.FeedbackKafkaDto;
import ru.astondevs.mycare.dto.request.CreateFeedBackDtoRequest;
import ru.astondevs.mycare.dto.request.FeedbackDto;
import ru.astondevs.mycare.dto.response.FeedbackDtoResponse;
import ru.astondevs.mycare.dto.response.FeedbackGetResponseDto;
import ru.astondevs.mycare.model.entity.Feedback;
import ru.astondevs.mycare.util.TextConst;

/**
 * Маппер для сущности {@linkplain Feedback}
 */
@Mapper(componentModel = "spring")
public interface FeedbackMapper {

  @Mapping(target = "updateDatetime", ignore = true)
  @Mapping(target = "status", ignore = true)
  @Mapping(target = "startDatetime", ignore = true)
  @Mapping(target = "moderator", ignore = true)
  @Mapping(target = "insResponse", ignore = true)
  @Mapping(target = "feedbackId", ignore = true)
  Feedback toFeedback(FeedbackDto dto);

  @Mapping(expression = "java(getFeedbackIsOnModerationMessage())", target = "title")
  FeedbackDtoResponse toFeedbackDtoResponse(Feedback feedback);

  FeedbackKafkaDto toFeedbackKafkaDto(Feedback feedback);

  default String getFeedbackIsOnModerationMessage() {
    return TextConst.FEEDBACK_IS_ON_MODERATION;
  }

  /**
   * Преобразует сущность {@link Feedback} в объект {@link FeedbackGetResponseDto}.
   *
   * @param feedback сущность отзыва, полученная из БД
   * @return {@link FeedbackGetResponseDto}, DTO созданный на основе сущность
   */
  FeedbackGetResponseDto toFeedbackGetResponseDto(Feedback feedback);

  /**
   * Преобразует сущность {@link Feedback} в объект {@link CreateFeedBackDtoRequest}.
   */
  @Mapping(target = "updateDatetime", ignore = true)
  @Mapping(target = "status", ignore = true)
  @Mapping(target = "startDatetime", ignore = true)
  @Mapping(target = "moderator", ignore = true)
  @Mapping(target = "insResponse", ignore = true)
  @Mapping(target = "feedbackId", ignore = true)
  Feedback toCreateFeedback(CreateFeedBackDtoRequest feedback);
}
