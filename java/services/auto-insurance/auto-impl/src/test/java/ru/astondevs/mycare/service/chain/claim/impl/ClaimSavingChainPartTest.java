package ru.astondevs.mycare.service.chain.claim.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.astondevs.mycare.mapper.AutoInsuranceClaimMapper;
import ru.astondevs.mycare.model.entity.AutoInsuranceClaim;
import ru.astondevs.mycare.repository.AutoInsuranceClaimRepository;
import ru.astondevs.mycare.service.chain.claim.creation.dto.AutoClaimCreationChainDto;
import ru.astondevs.mycare.service.chain.claim.creation.impl.ClaimSavingChainPart;
import ru.astondevs.mycare.util.dto.chain.AutoClaimCreationProcessDtoUtil;
import ru.astondevs.mycare.util.model.AutoInsuranceClaimUtil;

@ExtendWith(MockitoExtension.class)
class ClaimSavingChainPartTest {

    @Mock
    private AutoInsuranceClaimMapper mapper;

    @Mock
    private AutoInsuranceClaimRepository repository;

    @InjectMocks
    private ClaimSavingChainPart chainPart;

    private AutoClaimCreationChainDto processDto;
    private static AutoInsuranceClaim savedClaim;

    @BeforeAll
    static void init() {
        savedClaim = AutoInsuranceClaimUtil.getFullValid();
    }

    @BeforeEach
    void setUp() {
        // Arrange: подготовка DTO перед каждым тестом
        processDto = AutoClaimCreationProcessDtoUtil.getWithRequestAndAgreement();
    }

    @Test
    @DisplayName("Сохраняет заявление и возвращает обновлённый DTO")
    void process_savesClaimAndReturnsUpdatedDto() {
        // Arrange
        AutoInsuranceClaim claimToSave = AutoInsuranceClaimUtil.getWithoutId();
        when(mapper.toEntity(processDto.getRequestDto())).thenReturn(claimToSave);
        when(repository.save(claimToSave)).thenReturn(savedClaim);

        // Act
        AutoClaimCreationChainDto updatedDto = chainPart.process(processDto);

        // Assert
        assertEquals(savedClaim, updatedDto.getClaim(),
            "Сохранённое заявление должно совпадать с результатом в DTO");
        verify(repository).save(claimToSave);
    }
}
