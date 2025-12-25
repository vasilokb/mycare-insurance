package ru.astondevs.mycare.service.chain.agreement.renewing.impl;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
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
import ru.astondevs.mycare.service.chain.agreement.renewing.dto.AgreementRenewingProcessDto;
import ru.astondevs.mycare.util.ConstantUtil;
import ru.astondevs.mycare.util.ExceptionMessage;
import ru.astondevs.mycare.util.dto.chain.AgreementRenewingProcessDtoUtil;
import ru.astondevs.mycare.util.model.AutoAgreementUtil;

@ExtendWith(MockitoExtension.class)
class GettingInsuranceChainPartTest {

    @Mock
    private AutoAgreementRepository agreementRepository;

    @InjectMocks
    private GettingInsuranceChainPart chainPart;

    private static UUID agreementId;
    private static AutoAgreement agreement;

    private AgreementRenewingProcessDto processDto;
    private AgreementRenewingProcessDto expectedDto;

    @BeforeAll
    static void init() {
        // Arrange
        agreementId = ConstantUtil.AGREEMENT_ID;
        agreement = AutoAgreementUtil.getAgreement();
    }

    @BeforeEach
    void setup() {
        // Arrange
        processDto = AgreementRenewingProcessDtoUtil.getInitialDto();
        expectedDto = AgreementRenewingProcessDtoUtil.getDtoAfterFirstStep();
    }

    @Test
    @DisplayName("Должен вернуть обновленный процесс DTO с найденной оригинальной страховкой")
    void processSuccessfully() {
        // Arrange
        when(agreementRepository.findById(agreementId)).thenReturn(Optional.of(agreement));

        // Act
        AgreementRenewingProcessDto resultDto = chainPart.process(processDto);

        // Assert
        verify(agreementRepository).findById(agreementId);
        assertThat(resultDto)
            .usingRecursiveComparison()
            .isEqualTo(expectedDto);
    }

    @Test
    @DisplayName("Должен выбросить AgreementNotFoundException, если страховка с указанным ID не существует")
    void processNotFoundException() {
        // Arrange
        when(agreementRepository.findById(agreementId)).thenReturn(Optional.empty());

        // Act & Assert
        assertThatThrownBy(() -> chainPart.process(processDto))
            .isInstanceOf(AgreementNotFoundException.class)
            .hasMessage(MessageFormat.format(ExceptionMessage.AGREEMENT_NOT_FOUND_BY_ID, agreementId));

        verify(agreementRepository).findById(agreementId);
    }
}
