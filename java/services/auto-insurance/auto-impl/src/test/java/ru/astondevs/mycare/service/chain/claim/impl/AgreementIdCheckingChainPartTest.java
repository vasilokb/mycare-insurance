package ru.astondevs.mycare.service.chain.claim.impl;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.text.MessageFormat;
import java.util.Optional;
import java.util.UUID;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.astondevs.mycare.exception.AgreementNotFoundException;
import ru.astondevs.mycare.model.entity.AutoAgreement;
import ru.astondevs.mycare.repository.AutoAgreementRepository;
import ru.astondevs.mycare.service.chain.claim.creation.dto.AutoClaimCreationChainDto;
import ru.astondevs.mycare.service.chain.claim.creation.impl.AgreementIdCheckingChainPart;
import ru.astondevs.mycare.util.ExceptionMessage;
import ru.astondevs.mycare.util.dto.chain.AutoClaimCreationProcessDtoUtil;
import ru.astondevs.mycare.util.model.AutoAgreementUtil;

@ExtendWith(MockitoExtension.class)
class AgreementIdCheckingChainPartTest {

    @Mock
    private AutoAgreementRepository agreementRepository;

    @InjectMocks
    private AgreementIdCheckingChainPart chainPart;

    private AutoClaimCreationChainDto processDto;
    private static AutoAgreement agreement;

    @BeforeAll
    static void init() {
        agreement = AutoAgreementUtil.getAgreement();
    }

    @BeforeEach
    void setUp() {
        // Arrange
        processDto = AutoClaimCreationProcessDtoUtil.getWithRequestDto();
    }

    @Test
    @DisplayName("Возвращает обновлённый DTO, если договор существует")
    void process_returnsUpdatedDto_whenAgreementExists() {
        // Arrange
        UUID agreementId = processDto.getRequestDto().autoAgreementId();
        when(agreementRepository.findById(agreementId)).thenReturn(Optional.of(agreement));

        // Act
        AutoClaimCreationChainDto updatedDto = chainPart.process(processDto);

        // Assert
        assertEquals(agreement, updatedDto.getAgreement(), "Договор должен совпадать с найденным");
        verify(agreementRepository).findById(agreementId);
    }

    @Test
    @DisplayName("Выбрасывает AgreementNotFoundException, если договор не найден")
    void process_throwsNotFoundException_whenAgreementDoesNotExist() {
        // Arrange
        when(agreementRepository.findById(any())).thenReturn(Optional.empty());
        UUID agreementId = processDto.getRequestDto().autoAgreementId();

        // Act & Assert
        assertThatThrownBy(() -> chainPart.process(processDto))
            .isInstanceOf(AgreementNotFoundException.class)
            .hasMessage(MessageFormat.format(ExceptionMessage.AGREEMENT_NOT_FOUND_BY_ID, agreementId));

        verify(agreementRepository).findById(agreementId);
    }
}
