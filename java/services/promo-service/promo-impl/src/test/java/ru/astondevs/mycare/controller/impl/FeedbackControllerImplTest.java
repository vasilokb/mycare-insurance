package ru.astondevs.mycare.controller.impl;

import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;
import ru.astondevs.mycare.dto.request.CreateFeedBackDtoRequest;
import ru.astondevs.mycare.dto.request.UpdateFeedbackRequestDto;
import ru.astondevs.mycare.dto.response.FeedbackDtoResponse;
import ru.astondevs.mycare.dto.response.FeedbackGetResponseDto;
import ru.astondevs.mycare.model.enums.FeedbackStatus;
import ru.astondevs.mycare.service.FeedbackService;

@ExtendWith(MockitoExtension.class)
class FeedbackControllerImplTest {

    @Mock
    private FeedbackService feedbackService;

    @InjectMocks
    private FeedbackControllerImpl controller;

    private CreateFeedBackDtoRequest createRequest;
    private UpdateFeedbackRequestDto updateRequest;
    private FeedbackDtoResponse feedbackDtoResponse;
    private FeedbackGetResponseDto feedbackGetResponseDto;
    private UUID feedbackId;

    @BeforeEach
    void setUp() {
        feedbackId = UUID.randomUUID();

        createRequest = CreateFeedBackDtoRequest.builder()
            .userId(UUID.randomUUID())
            .text("Test feedback")
            .build();

        updateRequest = UpdateFeedbackRequestDto.builder()
            .status(FeedbackStatus.PUBLISHED)
            .insResponse("Спасибо за отзыв")
            .build();

        feedbackDtoResponse = FeedbackDtoResponse.builder()
            .title("created")
            .build();

        feedbackGetResponseDto = new FeedbackGetResponseDto(
            feedbackId,
            "ООО Ромашка",
            true,
            "Отличный сервис",
            "5",
            LocalDateTime.now().minusDays(1),
            LocalDateTime.now(),
            "Спасибо!"
        );
    }

    @Test
    void sendFeedback_shouldReturnResponse() {
        when(feedbackService.sendFeedback(eq(createRequest)))
            .thenReturn(Mono.just(feedbackDtoResponse));

        StepVerifier.create(controller.sendFeedback(createRequest))
            .expectNext(feedbackDtoResponse)
            .verifyComplete();

        verify(feedbackService).sendFeedback(eq(createRequest));
    }

    @Test
    void addFeedback_shouldReturnId() {
        when(feedbackService.createFeedback(eq(createRequest)))
            .thenReturn(Mono.just(feedbackId));

        StepVerifier.create(controller.addFeedback(createRequest))
            .expectNext(feedbackId)
            .verifyComplete();

        verify(feedbackService).createFeedback(eq(createRequest));
    }

    @Test
    void getFeedback_shouldReturnFlux() {
        Pageable pageable = PageRequest.of(0, 10);
        LocalDate from = LocalDate.of(2025, 1, 1);
        LocalDate to = LocalDate.of(2025, 12, 31);

        when(feedbackService.getFeedback(eq(FeedbackStatus.PUBLISHED), eq(true), eq(from), eq(to), eq(pageable)))
            .thenReturn(Flux.just(feedbackGetResponseDto));

        StepVerifier.create(controller.getFeedback(FeedbackStatus.PUBLISHED, true, from, to, pageable))
            .expectNext(feedbackGetResponseDto)
            .verifyComplete();

        verify(feedbackService).getFeedback(eq(FeedbackStatus.PUBLISHED), eq(true), eq(from), eq(to), eq(pageable));
    }

    @Test
    void updateFeedback_shouldComplete() {
        when(feedbackService.updateFeedback(eq(feedbackId), eq(updateRequest)))
            .thenReturn(Mono.empty());

        StepVerifier.create(controller.updateFeedback(feedbackId, updateRequest))
            .verifyComplete();

        verify(feedbackService).updateFeedback(eq(feedbackId), eq(updateRequest));
    }
}
