package ru.astondevs.mycare.service.impl;

import static org.mockito.Mockito.*;

import java.util.UUID;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.r2dbc.core.R2dbcEntityTemplate;
import org.springframework.data.r2dbc.core.ReactiveInsertOperation;

import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;
import ru.astondevs.mycare.mapper.ModeratorMapper;
import ru.astondevs.mycare.model.dto.ModeratorDTO;
import ru.astondevs.mycare.model.entity.Moderator;
import ru.astondevs.mycare.repository.ModeratorRepository;

@ExtendWith(MockitoExtension.class)
class ModeratorServiceImplTest {

    @Mock
    private ModeratorRepository moderatorRepository;
    @Mock
    private ModeratorMapper moderatorMapper;
    @Mock
    private R2dbcEntityTemplate entityTemplate;

    @SuppressWarnings("unchecked")
    private ReactiveInsertOperation.ReactiveInsert<Moderator> insertSpec =
        mock(ReactiveInsertOperation.ReactiveInsert.class);

    @InjectMocks
    private ModeratorServiceImpl moderatorService;

    private UUID insuranceSpecialistId;
    private UUID userId;
    private ModeratorDTO dto;
    private Moderator entity;

    @BeforeEach
    void setUp() {
        insuranceSpecialistId = UUID.randomUUID();
        userId = UUID.randomUUID();
        dto = createDto(insuranceSpecialistId, userId);
        entity = createEntity(insuranceSpecialistId, userId);
    }

    @Test
    void updateModerator_shouldInsertAndReturnId() {
        when(moderatorMapper.map(dto)).thenReturn(entity);
        when(entityTemplate.insert(Moderator.class)).thenReturn(insertSpec);
        when(insertSpec.using(entity)).thenReturn(Mono.just(entity));

        StepVerifier.create(moderatorService.updateModerator(dto))
            .expectNext(insuranceSpecialistId)
            .verifyComplete();

        verify(moderatorMapper).map(dto);
        verify(entityTemplate).insert(Moderator.class);
        verify(insertSpec).using(entity);
    }

    @Test
    void updateModerator_shouldPropagateError() {
        when(moderatorMapper.map(dto)).thenReturn(entity);
        when(entityTemplate.insert(Moderator.class)).thenReturn(insertSpec);
        when(insertSpec.using(entity)).thenReturn(Mono.error(new RuntimeException("DB error")));

        StepVerifier.create(moderatorService.updateModerator(dto))
            .expectErrorMatches(ex -> ex instanceof RuntimeException && ex.getMessage().equals("DB error"))
            .verify();

        verify(moderatorMapper).map(dto);
        verify(entityTemplate).insert(Moderator.class);
        verify(insertSpec).using(entity);
    }

    @Test
    void getModeratorById_shouldReturnDto_whenFound() {
        when(moderatorRepository.findById(insuranceSpecialistId)).thenReturn(Mono.just(entity));
        when(moderatorMapper.map(entity)).thenReturn(dto);

        StepVerifier.create(moderatorService.getModeratorById(insuranceSpecialistId))
            .expectNext(dto)
            .verifyComplete();

        verify(moderatorRepository).findById(insuranceSpecialistId);
        verify(moderatorMapper).map(entity);
    }

    @Test
    void getModeratorById_shouldReturnEmpty_whenNotFound() {
        when(moderatorRepository.findById(insuranceSpecialistId)).thenReturn(Mono.empty());

        StepVerifier.create(moderatorService.getModeratorById(insuranceSpecialistId))
            .verifyComplete();

        verify(moderatorRepository).findById(insuranceSpecialistId);
        verifyNoInteractions(moderatorMapper);
    }

    @Test
    void getModeratorById_shouldPropagateError() {
        when(moderatorRepository.findById(insuranceSpecialistId))
            .thenReturn(Mono.error(new RuntimeException("Repo error")));

        StepVerifier.create(moderatorService.getModeratorById(insuranceSpecialistId))
            .expectErrorMatches(ex -> ex instanceof RuntimeException && ex.getMessage().equals("Repo error"))
            .verify();

        verify(moderatorRepository).findById(insuranceSpecialistId);
        verifyNoInteractions(moderatorMapper);
    }

    // ====== фабрики для тестовых данных ======
    private ModeratorDTO createDto(UUID insuranceSpecialistId, UUID userId) {
        ModeratorDTO dto = new ModeratorDTO();
        dto.setInsuranceSpecialistId(insuranceSpecialistId);
        dto.setUserId(userId);
        return dto;
    }

    private Moderator createEntity(UUID insuranceSpecialistId, UUID userId) {
        return new Moderator(insuranceSpecialistId, userId);
    }
}
