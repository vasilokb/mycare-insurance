package ru.astondevs.mycare.service.impl;

// import static org.junit.jupiter.api.Assertions.assertEquals;
// import static org.junit.jupiter.api.Assertions.assertNotNull;
// import static org.junit.jupiter.api.Assertions.assertNull;
// import static org.junit.jupiter.api.Assertions.assertThrows;
// import static org.mockito.ArgumentMatchers.any;
// import static org.mockito.ArgumentMatchers.eq;
// import static org.mockito.Mockito.atLeastOnce;
// import static org.mockito.Mockito.mock;
// import static org.mockito.Mockito.never;
// import static org.mockito.Mockito.times;
// import static org.mockito.Mockito.verify;
// import static org.mockito.Mockito.when;
//
// import com.fasterxml.jackson.core.JsonProcessingException;
// import com.fasterxml.jackson.databind.ObjectMapper;
// import java.time.LocalDate;
// import java.util.Collections;
// import java.util.List;
// import java.util.Optional;
// import java.util.UUID;
// import org.junit.jupiter.api.Assertions;
// import org.junit.jupiter.api.DisplayName;
// import org.junit.jupiter.api.Test;
// import org.junit.jupiter.api.extension.ExtendWith;
// import org.mockito.InjectMocks;
// import org.mockito.Mock;
// import org.mockito.Mockito;
// import org.mockito.junit.jupiter.MockitoExtension;
// import org.springframework.data.domain.PageImpl;
// import org.springframework.data.domain.PageRequest;
// import org.springframework.data.domain.Pageable;
// import ru.astondevs.mycare.dto.request.CreateFeedBackDtoRequest;
// import ru.astondevs.mycare.dto.request.UpdateFeedbackRequestDto;
// import ru.astondevs.mycare.dto.response.FeedbackGetResponseDto;
// import ru.astondevs.mycare.kafka.service.KafkaProducerService;
// import ru.astondevs.mycare.mapper.FeedbackMapper;
// import ru.astondevs.mycare.model.entity.Feedback;
// import ru.astondevs.mycare.model.entity.Moderator;
// import ru.astondevs.mycare.model.enums.FeedbackStatus;
// import ru.astondevs.mycare.repository.feedback.FeedbackRepository;
// import ru.astondevs.mycare.repository.ModeratorRepository;
// import ru.astondevs.mycare.starterexceptionhandler.exception.NotFoundException;
// import ru.astondevs.mycare.util.TextConst;
// import ru.astondevs.mycare.util.dto.FeedbackDtoUtil;
// import ru.astondevs.mycare.util.model.FeedbackUtil;
// import ru.astondevs.mycare.util.model.ModeratorUtil;
//
// @ExtendWith(MockitoExtension.class)
// class FeedbackServiceImplTest {
//
//    private final String FEEDBACK_RESPONSE_TEST = "All ok";
//    private final Feedback feedback = FeedbackUtil.getFeedback();
//    private final FeedbackStatus feedbackStatus = FeedbackStatus.PUBLISHED;
//
//    private final CreateFeedBackDtoRequest requestFeedback = FeedbackDtoUtil.getFeedbackDto();
//    private final Moderator moderator = ModeratorUtil.getModerator();
//
//
//    @Mock
//    private FeedbackRepository feedbackRepository;
//
//    @Mock
//    private ModeratorRepository moderatorRepository;
//
//    @Mock
//    private FeedbackMapper feedbackMapper;
//
//    @Mock
//    private KafkaProducerService kafkaProducerService;
//
//    @InjectMocks
//    private FeedbackServiceImpl feedbackService;
//
//    @Mock
//    private ObjectMapper objectMapper;
//
//    @Test
//    @DisplayName("Тест отправки фидбека, при валидных данных возращает фидбек")
//    void sendFeedback_ShouldReturnFeedback() throws JsonProcessingException {
//        when(moderatorRepository.findByUserId(requestFeedback.userId()))
//            .thenReturn(Optional.of(moderator));
//        when(feedbackMapper.toFeedback(requestFeedback)).thenReturn(feedback);
//
//        when(objectMapper.writeValueAsString(any())).thenReturn("test_json");
//
//        feedbackService.sendFeedback(requestFeedback);
//
//        verify(moderatorRepository).findByUserId(requestFeedback.userId());
//        verify(feedbackMapper).toFeedback(requestFeedback);
//        verify(feedbackRepository).save(feedback);
//        verify(kafkaProducerService).sendMessage(
//            any(),
//            eq(feedback.getFeedbackId().toString()),
//            eq("test_json")
//        );
//
//    }
//
//    @Test
//    @DisplayName("Тест отправки фидбека, при валидных данных возращает фидбек")
//    void sendFeedback_ShouldReturnNotFoundException_whenUserNotFound() {
//        when(moderatorRepository.findByUserId(requestFeedback.userId())).thenReturn(
//            Optional.empty());
//
//        NotFoundException exception = assertThrows(NotFoundException.class,
//            () -> feedbackService.sendFeedback(requestFeedback));
//
//        assertEquals(TextConst.MODERATOR_NOT_FOUND, exception.getMessage());
//
//        verify(feedbackRepository, never()).save(feedback);
//        verify(kafkaProducerService, never()).sendMessage(any(),
//            eq(feedback.getFeedbackId().toString()), any());
//
//    }
//
//    /**
//     * Тестирует метод
//     * {@link FeedbackServiceImpl#getFeedback(FeedbackStatus, Boolean, LocalDate, LocalDate,
//     * Pageable)}. Этот тест проверяет, что метод корректно возвращает список отзывов, когда они
//     * найдены. Ожидается, что возвращаемый список содержит один отзыв.
//     */
//    @Test
//    void getFeedbacks_ShouldReturnList_WhenFeedbackFound() {
//        FeedbackGetResponseDto response = mock(FeedbackGetResponseDto.class);
//        when(
//            feedbackRepository.findByFilters(feedbackStatus, null, null,
//                null, PageRequest.of(0, 10)))
//            .thenReturn(new PageImpl<>(Collections.singletonList(feedback)));
//        when(feedbackMapper.toFeedbackGetResponseDto(feedback)).thenReturn(response);
//
//        List<FeedbackGetResponseDto> result = feedbackService
//            .getFeedback(feedbackStatus, null, null,
//                null, PageRequest.of(0, 10));
//
//        assertNotNull(result);
//        assertEquals(1, result.size());
//        assertEquals(response, result.get(0));
//        verify(feedbackRepository).findByFilters(feedbackStatus, null,
//            null,
//            null, PageRequest.of(0, 10));
//        verify(feedbackMapper).toFeedbackGetResponseDto(feedback);
//    }
//
//    /**
//     * Тестирует метод
//     * {@linkplain FeedbackServiceImpl#getFeedback(FeedbackStatus, Boolean, LocalDate, LocalDate,
//     * Pageable)}. Этот тест проверяет, что метод корректно выбрасывает исключение
//     * {@linkplain  NotFoundException}, если не найдены отзыва
//     */
//    @Test
//    void getFeedbacks_ShouldThrowNotFoundException_WhenFeedbackNotFound() {
//        when(
//            feedbackRepository.findByFilters(feedbackStatus, null, null,
//                null, PageRequest.of(0, 10)))
//            .thenReturn(new PageImpl<>(Collections.emptyList()));
//
//        NotFoundException exception = assertThrows(
//            NotFoundException.class,
//            () -> feedbackService.getFeedback(feedbackStatus, null,
//                null,
//                null, PageRequest.of(0, 10))
//        );
//
//        assertEquals(TextConst.FEEDBACKS_NOT_FOUND, exception.getMessage());
//        verify(feedbackRepository).findByFilters(feedbackStatus, null,
//            null,
//            null, PageRequest.of(0, 10));
//    }
//
//    /**
//     * Тест на метод {@linkplain FeedbackServiceImpl#createFeedback(CreateFeedBackDtoRequest)}
//     * Проверяет успешное выполнение метода createFeedback и корректное возвращение его UUID
//     */
//
//    @Test
//    @DisplayName("Tест проверяет успешное создание отзыва и корректное возвращение его UUID")
//    void createFeedback_shouldReturnUUID_whenFeedbackIsSaved() {
//        UUID expectedFeedbackId = UUID.randomUUID();
//        CreateFeedBackDtoRequest dto = new CreateFeedBackDtoRequest(UUID.randomUUID(),
//            "Пётр", "Петров", "", true, "good", "5");
//
//        Moderator moderator = new Moderator();
//        Feedback feedback = new Feedback();
//        feedback.setFeedbackId(expectedFeedbackId);
//        feedback.setModerator(moderator);
//
//        Mockito.when(moderatorRepository.findByUserId(dto.userId()))
//            .thenReturn(Optional.of(moderator));
//        Mockito.when(feedbackMapper.toCreateFeedback(dto)).thenReturn(feedback);
//        Mockito.when(feedbackRepository.save(feedback)).thenReturn(feedback);
//
//        UUID result = feedbackService.createFeedback(dto);
//
//        Assertions.assertEquals(expectedFeedbackId, result);
//        Mockito.verify(feedbackRepository, times(1)).save(feedback);
//    }
//
//    /**
//     * Тест на метод {@linkplain FeedbackServiceImpl#createFeedback(CreateFeedBackDtoRequest)}
//     * Проверяет обработку ситуации, когда модератор отсутствует
//     */
//    @Test
//    @DisplayName("Тест проверяет обработку ситуации, когда модератор отсутствует")
//    void createFeedback_shouldThrowException_whenModeratorNotFound() {
//        CreateFeedBackDtoRequest dto = new CreateFeedBackDtoRequest(UUID.randomUUID(),
//            "Пётр", "Петров", "", true, "good", "5");
//
//        Mockito.when(moderatorRepository.findByUserId(dto.userId()))
//            .thenReturn(Optional.empty());
//
//        Assertions.assertThrows(NotFoundException.class,
//            () -> feedbackService.createFeedback(dto));
//
//        Mockito.verify(feedbackRepository, Mockito.never()).save(any());
//    }
//
//    /**
//     * Проверяет, что при отсутствии отзыва для обновления выбрасывается {@link
// NotFoundException}.
//     */
//    @Test
//    void updateFeedback_returnsFeedbackNotFound() {
//        UUID feedbackId = UUID.randomUUID();
//        UpdateFeedbackRequestDto updateFeedbackRequestDto = new
// UpdateFeedbackRequestDto(FeedbackStatus.NEW,
//            FEEDBACK_RESPONSE_TEST);
//
//        Mockito.when(feedbackRepository.findByFeedbackId(feedbackId))
//            .thenThrow(new NotFoundException(TextConst.FEEDBACK_NOT_FOUND));
//
//        Assertions.assertThrows(NotFoundException.class, () -> feedbackService
//            .updateFeedback(feedbackId, updateFeedbackRequestDto));
//
//        Mockito.verify(feedbackRepository, atLeastOnce()).findByFeedbackId(feedbackId);
//    }
//
//    /**
//     * Проверяет успешное обновление отзыва, включая изменение статуса и текста ответа.
//     */
//    @Test
//    void updateFeedback_successful() {
//        UUID feedbackId = UUID.randomUUID();
//        UpdateFeedbackRequestDto updateFeedbackRequestDto = new
// UpdateFeedbackRequestDto(FeedbackStatus.PUBLISHED,
//            FEEDBACK_RESPONSE_TEST);
//        Feedback feedback = new Feedback();
//        feedback.setFeedbackId(feedbackId);
//        feedback.setStatus(FeedbackStatus.NEW);
//
//        Mockito.when(feedbackRepository.findByFeedbackId(feedbackId))
//            .thenReturn(Optional.of(feedback));
//
//        feedbackService.updateFeedback(feedbackId, updateFeedbackRequestDto);
//
//        assertEquals(updateFeedbackRequestDto.status(), feedback.getStatus());
//        assertEquals(updateFeedbackRequestDto.insResponse(), feedback.getInsResponse());
//
//        Mockito.verify(feedbackRepository, atLeastOnce()).findByFeedbackId(feedbackId);
//    }
//
//    /**
//     * Проверяет обновление отзыва, когда текст ответа равен null.
//     */
//    @Test
//    void updateFeedback_successfulInsResponseIsNull() {
//        UUID feedbackId = UUID.randomUUID();
//        UpdateFeedbackRequestDto updateFeedbackRequestDto = new
// UpdateFeedbackRequestDto(FeedbackStatus.PUBLISHED,
//            null);
//        Feedback feedback = new Feedback();
//        feedback.setFeedbackId(feedbackId);
//        feedback.setStatus(FeedbackStatus.NEW);
//
//        Mockito.when(feedbackRepository.findByFeedbackId(feedbackId))
//            .thenReturn(Optional.of(feedback));
//
//        feedbackService.updateFeedback(feedbackId, updateFeedbackRequestDto);
//
//        assertEquals(updateFeedbackRequestDto.status(), feedback.getStatus());
//        assertNull(feedback.getInsResponse());
//
//        Mockito.verify(feedbackRepository, atLeastOnce()).findByFeedbackId(feedbackId);
//    }
// }
