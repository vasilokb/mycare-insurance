package ru.astondevs.mycare.service.chain.agreement.renewing.impl;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.astondevs.mycare.model.entity.AutoInsurance;
import ru.astondevs.mycare.repository.AutoInsuranceRepository;
import ru.astondevs.mycare.service.chain.agreement.renewing.dto.AgreementRenewingProcessDto;
import ru.astondevs.mycare.util.dto.chain.AgreementRenewingProcessDtoUtil;
import ru.astondevs.mycare.util.model.AutoInsuranceUtil;

@ExtendWith(MockitoExtension.class)
class SavingRenewalInsuranceChainPartTest {

    @Mock
    private AutoInsuranceRepository insuranceRepository;

    @InjectMocks
    private SavingRenewalInsuranceChainPart chainPart;

    private AgreementRenewingProcessDto processDto;
    private AgreementRenewingProcessDto expectedDto;

    @BeforeEach
    void setup() {
        // Arrange
        processDto = AgreementRenewingProcessDtoUtil.getDtoAfterSecondStep();
        expectedDto = AgreementRenewingProcessDtoUtil.getCompletedDto();
    }

    @Test
    @DisplayName("Должен сохранить продление страховки и вернуть обновленный процесс DTO")
    void process_shouldSaveRenewalInsuranceAndReturnUpdatedDto() {
        // Arrange
        AutoInsurance renewalBeforeSaving = AutoInsuranceUtil.getRenewalBeforeSaving();
        AutoInsurance renewalAfterSaving = AutoInsuranceUtil.getRenewalAfterSaving();
        when(insuranceRepository.save(renewalBeforeSaving)).thenReturn(renewalAfterSaving);

        // Act
        AgreementRenewingProcessDto resultDto = chainPart.process(processDto);

        // Assert
        assertThat(resultDto).isEqualTo(expectedDto);
        verify(insuranceRepository).save(renewalBeforeSaving);
    }
}
