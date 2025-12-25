package ru.astondevs.mycare.service.impl;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.time.LocalDateTime;
import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.transaction.reactive.TransactionalOperator;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;
import ru.astondevs.mycare.dto.kafka.FeedbackKafkaDto;
import ru.astondevs.mycare.dto.request.CreateFeedBackDtoRequest;
import ru.astondevs.mycare.dto.request.UpdateFeedbackRequestDto;
import ru.astondevs.mycare.dto.response.FeedbackDtoResponse;
import ru.astondevs.mycare.dto.response.FeedbackGetResponseDto;
import ru.astondevs.mycare.kafka.service.KafkaProducerService;
import ru.astondevs.mycare.mapper.FeedbackMapper;
import ru.astondevs.mycare.model.entity.Feedback;
import ru.astondevs.mycare.model.entity.Moderator;
import ru.astondevs.mycare.model.enums.FeedbackStatus;
import ru.astondevs.mycare.repository.ModeratorRepository;
import ru.astondevs.mycare.repository.feedback.FeedbackRepository;
import ru.astondevs.mycare.starterexceptionhandler.exception.ApplicationException;
import ru.astondevs.mycare.starterexceptionhandler.exception.NotFoundException;
import ru.astondevs.mycare.util.TextConst;

@ExtendWith(MockitoExtension.class)
class FeedbackServiceImplTest{

  @Mock private FeedbackRepository feedbackRepository;

  @Mock private ModeratorRepository moderatorRepository;

  @Mock private FeedbackMapper feedbackMapper;

  @Mock private TransactionalOperator transactionalOperator;

  @InjectMocks private FeedbackServiceImpl feedbackService;

  @Mock private KafkaProducerService kafkaProducerService;

  @Mock private ObjectMapper objectMapper;

  @BeforeEach
  void setUp() {
    // Чтобы transactionalOperator просто пропускал Publisher
    lenient()
        .when(transactionalOperator.transactional(any(Mono.class)))
        .thenAnswer(invocation -> invocation.getArgument(0));
  }

  // ---------- getFeedback ----------
  @Test
  void getFeedback_shouldReturnMappedDtos() {
    // given
    UUID feedbackId = UUID.randomUUID();
    Feedback feedback = new Feedback();
    feedback.setFeedbackId(feedbackId);
    feedback.setUserId(UUID.randomUUID());
    feedback.setShortName("ОАО \"Rostic's\"");
    feedback.setIsIndividual(true);
    feedback.setText("Круто");
    feedback.setRating("5");
    feedback.setStatus(FeedbackStatus.NEW);
    feedback.setStartDatetime(LocalDateTime.of(2025, 8, 20, 10, 0));
    feedback.setUpdateDatetime(LocalDateTime.of(2025, 8, 21, 12, 30));
    feedback.setInsResponse("Спасибо за отзыв");

    FeedbackGetResponseDto dto =
        new FeedbackGetResponseDto(
            feedbackId,
            feedback.getShortName(),
            feedback.getIsIndividual(),
            feedback.getText(),
            feedback.getRating(),
            feedback.getStartDatetime(),
            feedback.getUpdateDatetime(),
            feedback.getInsResponse());

    when(feedbackRepository.findByFilters(any(), any(), any(), any(), any()))
        .thenReturn(Flux.just(feedback));

    when(feedbackMapper.toFeedbackGetResponseDto(feedback)).thenReturn(dto);

    // when / then
    StepVerifier.create(feedbackService.getFeedback(null, null, null, null, Pageable.unpaged()))
        .expectNext(dto)
        .verifyComplete();

    verify(feedbackRepository).findByFilters(null, null, null, null, Pageable.unpaged());
    verify(feedbackMapper).toFeedbackGetResponseDto(feedback);
  }

  @Test
  void getFeedback_shouldThrowNotFound_whenEmpty() {
    when(feedbackRepository.findByFilters(any(), any(), any(), any(), any()))
        .thenReturn(Flux.empty());

    StepVerifier.create(feedbackService.getFeedback(null, null, null, null, Pageable.unpaged()))
        .expectErrorSatisfies(
            ex ->
                assertThat(ex)
                    .isInstanceOf(NotFoundException.class)
                    .hasMessage(TextConst.FEEDBACKS_NOT_FOUND))
        .verify();
  }

  // ---------- createFeedback ----------

  @Test
  void createFeedback_shouldSaveAndReturnId() {
    UUID userId = UUID.randomUUID();
    UUID specialistId = UUID.randomUUID();
    UUID feedbackId = UUID.randomUUID();

    CreateFeedBackDtoRequest dto =
        new CreateFeedBackDtoRequest(
            userId, "Вася", "Бочаров", "ОАО \"Rostic's\"", true, "Круто", "5");

    Moderator moderator = new Moderator();
    moderator.setUserId(userId);
    moderator.setInsuranceSpecialistId(specialistId);

    Feedback saved = new Feedback();
    saved.setFeedbackId(feedbackId);

    when(moderatorRepository.findFirstByUserId(userId)).thenReturn(Mono.just(moderator));
    when(feedbackRepository.save(any())).thenReturn(Mono.just(saved));

    StepVerifier.create(feedbackService.createFeedback(dto))
        .expectNext(feedbackId)
        .verifyComplete();

    ArgumentCaptor<Feedback> captor = ArgumentCaptor.forClass(Feedback.class);
    verify(feedbackRepository).save(captor.capture());
    Feedback actual = captor.getValue();

    assertThat(actual.getUserId()).isEqualTo(userId);
    assertThat(actual.getModeratorId()).isEqualTo(specialistId);
    assertThat(actual.getShortName()).isEqualTo("ОАО \"Rostic's\"");
    assertThat(actual.getText()).isEqualTo("Круто");
    assertThat(actual.getRating()).isEqualTo("5");
    assertThat(actual.getIsIndividual()).isTrue();
    assertThat(actual.getStatus()).isEqualTo(FeedbackStatus.NEW);
    assertThat(actual.getStartDatetime()).isNotNull();
    assertThat(actual.getUpdateDatetime()).isNotNull();
  }

  @Test
  void createFeedback_shouldThrowNotFound_whenModeratorMissing() {
    UUID userId = UUID.randomUUID();
    CreateFeedBackDtoRequest dto =
        new CreateFeedBackDtoRequest(
            userId, "Вася", "Бочаров", "ОАО \"Rostic's\"", true, "Круто", "5");

    when(moderatorRepository.findFirstByUserId(userId)).thenReturn(Mono.empty());

    StepVerifier.create(feedbackService.createFeedback(dto))
        .expectErrorSatisfies(
            ex ->
                assertThat(ex)
                    .isInstanceOf(NotFoundException.class)
                    .hasMessage(TextConst.MODERATOR_NOT_FOUND))
        .verify();
  }

  // ---------- updateFeedback ----------

  @Test
  void updateFeedback_shouldUpdateStatusAndResponse() {
    UUID feedbackId = UUID.randomUUID();
    Feedback existing = new Feedback();
    existing.setFeedbackId(feedbackId);

    UpdateFeedbackRequestDto request =
        new UpdateFeedbackRequestDto(FeedbackStatus.PUBLISHED, "Ответ");

    when(feedbackRepository.findByFeedbackId(feedbackId)).thenReturn(Mono.just(existing));
    when(feedbackRepository.save(any())).thenReturn(Mono.just(existing));

    StepVerifier.create(feedbackService.updateFeedback(feedbackId, request)).verifyComplete();

    ArgumentCaptor<Feedback> captor = ArgumentCaptor.forClass(Feedback.class);
    verify(feedbackRepository).save(captor.capture());
    Feedback updated = captor.getValue();

    assertThat(updated.getStatus()).isEqualTo(FeedbackStatus.PUBLISHED);
    assertThat(updated.getInsResponse()).isEqualTo("Ответ");
  }

  @Test
  void updateFeedback_shouldUpdateStatusOnly_whenNoResponse() {
    UUID feedbackId = UUID.randomUUID();
    Feedback existing = new Feedback();
    existing.setFeedbackId(feedbackId);

    UpdateFeedbackRequestDto request = new UpdateFeedbackRequestDto(FeedbackStatus.BLOCK, null);

    when(feedbackRepository.findByFeedbackId(feedbackId)).thenReturn(Mono.just(existing));
    when(feedbackRepository.save(any())).thenReturn(Mono.just(existing));

    StepVerifier.create(feedbackService.updateFeedback(feedbackId, request)).verifyComplete();

    ArgumentCaptor<Feedback> captor = ArgumentCaptor.forClass(Feedback.class);
    verify(feedbackRepository).save(captor.capture());
    Feedback updated = captor.getValue();

    assertThat(updated.getStatus()).isEqualTo(FeedbackStatus.BLOCK);
    assertThat(updated.getInsResponse()).isNull();
  }

  @Test
  void updateFeedback_shouldThrowNotFound_whenMissing() {
    UUID feedbackId = UUID.randomUUID();
    UpdateFeedbackRequestDto request =
        new UpdateFeedbackRequestDto(FeedbackStatus.PUBLISHED, "Ответ");

    when(feedbackRepository.findByFeedbackId(feedbackId)).thenReturn(Mono.empty());

    StepVerifier.create(feedbackService.updateFeedback(feedbackId, request))
        .expectErrorSatisfies(
            ex ->
                assertThat(ex)
                    .isInstanceOf(NotFoundException.class)
                    .hasMessage(TextConst.FEEDBACK_NOT_FOUND))
        .verify();
  }

  // ---------- sendFeedback ----------

  @Test
  void sendFeedback_shouldReturnResponse_whenAllOk() throws Exception {
    UUID userId = UUID.randomUUID();
    UUID specialistId = UUID.randomUUID();
    UUID feedbackId = UUID.randomUUID();

    CreateFeedBackDtoRequest dto =
        new CreateFeedBackDtoRequest(
            userId, "Вася", "Бочаров", "ОАО \"Rostic's\"", true, "Круто", "5");

    Moderator moderator = new Moderator();
    moderator.setUserId(userId);
    moderator.setInsuranceSpecialistId(specialistId);

    Feedback feedback = new Feedback();
    feedback.setUserId(userId);

    Feedback saved = new Feedback();
    saved.setFeedbackId(feedbackId);

    FeedbackKafkaDto kafkaDto =
        FeedbackKafkaDto.builder()
            .feedbackId(feedbackId)
            .userId(userId)
            .shortName("ОАО \"Rostic's\"")
            .text("Круто")
            .startDatetime(LocalDateTime.now())
            .build();

    FeedbackDtoResponse responseDto =
        FeedbackDtoResponse.builder().title("Отзыв успешно отправлен").build();

    when(moderatorRepository.findFirstByUserId(userId)).thenReturn(Mono.just(moderator));
    when(feedbackMapper.toFeedback(dto)).thenReturn(feedback);
    when(feedbackRepository.save(feedback)).thenReturn(Mono.just(saved));
    when(feedbackMapper.toFeedbackKafkaDto(saved)).thenReturn(kafkaDto);
    when(objectMapper.writeValueAsString(kafkaDto)).thenReturn("{json}");
    when(kafkaProducerService.sendMessage(any(), any(), any())).thenReturn(Mono.empty());
    when(feedbackMapper.toFeedbackDtoResponse(saved)).thenReturn(responseDto);

    StepVerifier.create(feedbackService.sendFeedback(dto)).expectNext(responseDto).verifyComplete();

    verify(kafkaProducerService)
        .sendMessage(TextConst.FEEDBACK_POSTED_TOPIC, feedbackId.toString(), "{json}");
  }

  @Test
  void sendFeedback_shouldThrowNotFound_whenModeratorMissing() {
    UUID userId = UUID.randomUUID();
    CreateFeedBackDtoRequest dto =
        new CreateFeedBackDtoRequest(
            userId, "Вася", "Бочаров", "ОАО \"Rostic's\"", true, "Круто", "5");

    when(moderatorRepository.findFirstByUserId(userId)).thenReturn(Mono.empty());

    StepVerifier.create(feedbackService.sendFeedback(dto))
        .expectErrorSatisfies(
            ex -> {
              assertThat(ex).isInstanceOf(NotFoundException.class);
              assertThat(ex.getMessage()).contains(TextConst.MODERATOR_NOT_FOUND);
            })
        .verify();
  }

  @Test
  void sendFeedback_shouldThrowApplicationException_whenSerializationFails() throws Exception {
    UUID userId = UUID.randomUUID();
    UUID specialistId = UUID.randomUUID();
    UUID feedbackId = UUID.randomUUID();

    CreateFeedBackDtoRequest dto =
        new CreateFeedBackDtoRequest(
            userId, "Вася", "Бочаров", "ОАО \"Rostic's\"", true, "Круто", "5");

    Moderator moderator = new Moderator();
    moderator.setUserId(userId);
    moderator.setInsuranceSpecialistId(specialistId);

    Feedback feedback = new Feedback();
    feedback.setUserId(userId);

    Feedback saved = new Feedback();
    saved.setFeedbackId(feedbackId);

    FeedbackKafkaDto kafkaDto =
        FeedbackKafkaDto.builder()
            .feedbackId(feedbackId)
            .userId(userId)
            .shortName("ОАО \"Rostic's\"")
            .text("Круто")
            .startDatetime(LocalDateTime.now())
            .build();

    when(moderatorRepository.findFirstByUserId(userId)).thenReturn(Mono.just(moderator));
    when(feedbackMapper.toFeedback(dto)).thenReturn(feedback);
    when(feedbackRepository.save(feedback)).thenReturn(Mono.just(saved));
    when(feedbackMapper.toFeedbackKafkaDto(saved)).thenReturn(kafkaDto);
    when(objectMapper.writeValueAsString(kafkaDto))
        .thenThrow(new JsonProcessingException("fail") {});

    StepVerifier.create(feedbackService.sendFeedback(dto))
        .expectErrorSatisfies(
            ex -> {
              assertThat(ex).isInstanceOf(ApplicationException.class);
              assertThat(((ApplicationException) ex).getHttpStatus())
                  .isEqualTo(HttpStatus.INTERNAL_SERVER_ERROR);
            })
        .verify();
  }

  @Test
  void sendFeedback_shouldPropagateError_whenKafkaFails() throws Exception {
    UUID userId = UUID.randomUUID();
    UUID specialistId = UUID.randomUUID();
    UUID feedbackId = UUID.randomUUID();

    CreateFeedBackDtoRequest dto =
        new CreateFeedBackDtoRequest(
            userId, "Вася", "Бочаров", "ОАО \"Rostic's\"", true, "Круто", "5");

    Moderator moderator = new Moderator();
    moderator.setUserId(userId);
    moderator.setInsuranceSpecialistId(specialistId);

    Feedback feedback = new Feedback();
    feedback.setUserId(userId);

    Feedback saved = new Feedback();
    saved.setFeedbackId(feedbackId);

    FeedbackKafkaDto kafkaDto =
        FeedbackKafkaDto.builder()
            .feedbackId(feedbackId)
            .userId(userId)
            .shortName("ОАО \"Rostic's\"")
            .text("Круто")
            .startDatetime(LocalDateTime.now())
            .build();

    when(moderatorRepository.findFirstByUserId(userId)).thenReturn(Mono.just(moderator));
    when(feedbackMapper.toFeedback(dto)).thenReturn(feedback);
    when(feedbackRepository.save(feedback)).thenReturn(Mono.just(saved));
    when(feedbackMapper.toFeedbackKafkaDto(saved)).thenReturn(kafkaDto);
    when(objectMapper.writeValueAsString(kafkaDto)).thenReturn("{json}");

    when(feedbackMapper.toFeedbackDtoResponse(saved))
        .thenReturn(FeedbackDtoResponse.builder().title("ignored").build());

    when(kafkaProducerService.sendMessage(any(), any(), any()))
        .thenReturn(Mono.error(new RuntimeException("Kafka down")));

    StepVerifier.create(feedbackService.sendFeedback(dto))
        .expectErrorMatches(
            ex -> ex instanceof RuntimeException && ex.getMessage().equals("Kafka down"))
        .verify();
  }
}
