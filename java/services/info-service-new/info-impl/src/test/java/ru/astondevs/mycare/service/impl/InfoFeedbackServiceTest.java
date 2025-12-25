package ru.astondevs.mycare.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import ru.astondevs.mycare.dto.request.CreateFeedBackDtoRequest;
import ru.astondevs.mycare.dto.request.FeedbackDto;
import ru.astondevs.mycare.dto.request.UpdateFeedbackDto;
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
import ru.astondevs.mycare.util.ExceptionMessage;
import ru.astondevs.mycare.util.dto.request.FeedbackDtoUtil;
import ru.astondevs.mycare.util.model.FeedbackUtil;
import ru.astondevs.mycare.util.model.ModeratorUtil;

@ExtendWith(MockitoExtension.class)
class InfoFeedbackServiceTest {

    private final Feedback feedback = FeedbackUtil.getFeedback();
    private final FeedbackStatus feedbackStatus = FeedbackStatus.PUBLISHED;
    private final FeedbackDto requestFeedback = FeedbackDtoUtil.getFeedbackDto();
    private final Moderator moderator = ModeratorUtil.getModerator();

    @Mock
    private InfoFeedbackRepository infoFeedbackRepository;
    @Mock
    private InfoModeratorRepository moderatorRepository;
    @Mock
    private FeedbackMapper feedbackMapper;
    @Mock
    private KafkaProducerService kafkaProducerService;

    @InjectMocks
    private InfoFeedbackServiceImpl infoFeedbackService;

    @Test
    @DisplayName("Отправка фидбека: при валидных данных возвращается фидбек и отправляется сообщение в Kafka")
    void sendFeedback_ShouldReturnFeedback() {
        when(moderatorRepository.findByUserId(requestFeedback.userId())).thenReturn(
            Optional.of(moderator));
        when(feedbackMapper.toFeedback(requestFeedback)).thenReturn(feedback);

        infoFeedbackService.sendFeedback(requestFeedback);

        verify(moderatorRepository).findByUserId(requestFeedback.userId());
        verify(feedbackMapper).toFeedback(requestFeedback);
        verify(infoFeedbackRepository).save(feedback);
        verify(kafkaProducerService).sendMessage(any(), eq(feedback.getFeedbackId().toString()),
            any());
    }

    @Test
    @DisplayName("Отправка фидбека: выбрасывается ModeratorNotFoundException, если модератор не найден")
    void sendFeedback_ShouldThrowNotFoundException_WhenUserNotFound() {
        when(moderatorRepository.findByUserId(requestFeedback.userId())).thenReturn(
            Optional.empty());

        ModeratorNotFoundException exception = assertThrows(ModeratorNotFoundException.class,
            () -> infoFeedbackService.sendFeedback(requestFeedback));

        assertEquals(ExceptionMessage.MODERATOR_NOT_FOUND + ": " + requestFeedback.userId(),
            exception.getMessage());
        verify(infoFeedbackRepository, never()).save(any());
        verify(kafkaProducerService, never()).sendMessage(any(), any(), any());
    }

    @Test
    @DisplayName("Получение отзывов: возвращается список, если отзывы найдены")
    void getFeedbacks_ShouldReturnList_WhenFeedbackFound() {
        FeedbackGetResponseDto response = mock(FeedbackGetResponseDto.class);
        Pageable pageable = PageRequest.of(0, 10);

        when(infoFeedbackRepository.findByFilters(feedbackStatus, null, null, null, pageable))
            .thenReturn(new PageImpl<>(Collections.singletonList(feedback)));
        when(feedbackMapper.toFeedbackGetResponseDto(feedback)).thenReturn(response);

        List<FeedbackGetResponseDto> result = infoFeedbackService.getFeedback(feedbackStatus, null,
            null, null, pageable);

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(response, result.get(0));
        verify(infoFeedbackRepository).findByFilters(feedbackStatus, null, null, null, pageable);
        verify(feedbackMapper).toFeedbackGetResponseDto(feedback);
    }

    @Test
    @DisplayName("Получение отзывов: выбрасывается FeedbackNotFoundException, если отзывы не найдены")
    void getFeedbacks_ShouldThrowNotFoundException_WhenFeedbackNotFound() {
        Pageable pageable = PageRequest.of(0, 10);
        when(infoFeedbackRepository.findByFilters(feedbackStatus, null, null, null, pageable))
            .thenReturn(new PageImpl<>(Collections.emptyList()));

        FeedbackNotFoundException exception = assertThrows(FeedbackNotFoundException.class,
            () -> infoFeedbackService.getFeedback(feedbackStatus, null, null, null, pageable));

        assertEquals(ExceptionMessage.FEEDBACKS_NOT_FOUND + ": PUBLISHED", exception.getMessage());
        verify(infoFeedbackRepository).findByFilters(feedbackStatus, null, null, null, pageable);
    }

    @Test
    @DisplayName("Создание фидбека: возвращается UUID сохранённого отзыва")
    void createFeedback_ShouldReturnUUID_WhenFeedbackIsSaved() {
        UUID expectedFeedbackId = UUID.randomUUID();
        CreateFeedBackDtoRequest dto = new CreateFeedBackDtoRequest(UUID.randomUUID(),
            "Пётр", "Петров", "", true, "good", "5");

        Moderator moderator = new Moderator();
        Feedback feedback = new Feedback();
        feedback.setFeedbackId(expectedFeedbackId);
        feedback.setModerator(moderator);

        when(moderatorRepository.findByUserId(dto.userId())).thenReturn(Optional.of(moderator));
        when(feedbackMapper.toCreateFeedback(dto)).thenReturn(feedback);
        when(infoFeedbackRepository.save(feedback)).thenReturn(feedback);

        UUID result = infoFeedbackService.createFeedback(dto);

        assertEquals(expectedFeedbackId, result);
        verify(infoFeedbackRepository).save(feedback);
    }

    @Test
    @DisplayName("Создание фидбека: выбрасывается ModeratorNotFoundException, если модератор не найден")
    void createFeedback_ShouldThrowException_WhenModeratorNotFound() {
        CreateFeedBackDtoRequest dto = new CreateFeedBackDtoRequest(UUID.randomUUID(),
            "Пётр", "Петров", "", true, "good", "5");

        when(moderatorRepository.findByUserId(dto.userId())).thenReturn(Optional.empty());

        assertThrows(ModeratorNotFoundException.class,
            () -> infoFeedbackService.createFeedback(dto));
        verify(infoFeedbackRepository, never()).save(any());
    }

    @Test
    @DisplayName("Обновление фидбека: успешно изменяет статус и сохраняет отзыв")
    void updateFeedback_ShouldUpdateFeedback_WhenExists() {
        UUID feedbackId = UUID.randomUUID();
        UpdateFeedbackDto dto = new UpdateFeedbackDto(FeedbackStatus.NEW, "Ответ");

        Feedback feedback = new Feedback();
        feedback.setFeedbackId(feedbackId);

        when(infoFeedbackRepository.findByFeedbackId(feedbackId)).thenReturn(Optional.of(feedback));
        when(infoFeedbackRepository.save(feedback)).thenReturn(feedback);

        infoFeedbackService.updateFeedback(feedbackId, dto);

        assertEquals(dto.status(), feedback.getStatus());
        verify(infoFeedbackRepository).findByFeedbackId(feedbackId);
        verify(infoFeedbackRepository).save(feedback);
    }

    @Test
    @DisplayName("Обновление фидбека: выбрасывается FeedbackNotFoundException, если отзыв не найден")
    void updateFeedback_ShouldThrowException_WhenFeedbackNotFound() {
        UUID feedbackId = UUID.randomUUID();
        UpdateFeedbackDto dto = new UpdateFeedbackDto(FeedbackStatus.NEW, "Ответ");

        when(infoFeedbackRepository.findByFeedbackId(feedbackId)).thenReturn(Optional.empty());

        assertThrows(FeedbackNotFoundException.class,
            () -> infoFeedbackService.updateFeedback(feedbackId, dto));
        verify(infoFeedbackRepository, never()).save(any());
    }
}
