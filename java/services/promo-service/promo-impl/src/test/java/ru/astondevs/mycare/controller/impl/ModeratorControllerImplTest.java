package ru.astondevs.mycare.controller.impl;

import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

import java.util.UUID;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;

import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;
import ru.astondevs.mycare.model.dto.ModeratorDTO;
import ru.astondevs.mycare.service.ModeratorService;

@ExtendWith(MockitoExtension.class)
class ModeratorControllerImplTest {

    @Mock
    private ModeratorService moderatorService;

    @InjectMocks
    private ModeratorControllerImpl controller;

    private ModeratorDTO moderatorDTO;
    private UUID moderatorId;

    @BeforeEach
    void setUp() {
        moderatorId = UUID.randomUUID();
        moderatorDTO = new ModeratorDTO();
        moderatorDTO.setInsuranceSpecialistId(UUID.randomUUID());
        moderatorDTO.setUserId(UUID.randomUUID());
    }

    @Test
    void updateModerator_shouldReturnResponseEntityWithId() {
        when(moderatorService.updateModerator(eq(moderatorDTO)))
            .thenReturn(Mono.just(moderatorId));

        StepVerifier.create(controller.updateModerator(moderatorDTO))
            .expectNext(ResponseEntity.ok(moderatorId))
            .verifyComplete();

        verify(moderatorService).updateModerator(eq(moderatorDTO));
    }

    @Test
    void getModeratorById_shouldReturnModeratorDTO() {
        when(moderatorService.getModeratorById(eq(moderatorId)))
            .thenReturn(Mono.just(moderatorDTO));

        StepVerifier.create(controller.getModeratorById(moderatorId))
            .expectNext(moderatorDTO)
            .verifyComplete();

        verify(moderatorService).getModeratorById(eq(moderatorId));
    }
}
