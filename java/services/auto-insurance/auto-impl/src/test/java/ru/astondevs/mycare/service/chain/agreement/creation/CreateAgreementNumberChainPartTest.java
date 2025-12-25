package ru.astondevs.mycare.service.chain.agreement.creation;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.astondevs.mycare.model.entity.AutoAgreement;
import ru.astondevs.mycare.model.entity.AutoInsurance;
import ru.astondevs.mycare.model.enums.InsuranceType;
import ru.astondevs.mycare.repository.AutoAgreementRepository;
import ru.astondevs.mycare.service.chain.agreement.creation.dto.AutoAgreementCreatedProcessDto;
import ru.astondevs.mycare.service.chain.agreement.creation.impl.CreateAgreementNumberChainPart;
import ru.astondevs.mycare.util.ConstantUtil;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CreateAgreementNumberChainPartTest {

    @Mock
    private AutoAgreementRepository repository;

    @InjectMocks
    private CreateAgreementNumberChainPart chainPart;

    @Test
    @DisplayName("Присваивается сгенерированный номер договора и возвращается тот же DTO")
    void process_shouldSetAgreementNumber() {
        // Arrange
        AutoInsurance autoInsurance = new AutoInsurance();
        autoInsurance.setInsuranceType(InsuranceType.CASCO);

        AutoAgreement autoAgreement = new AutoAgreement();
        autoAgreement.setAutoInsurance(autoInsurance);

        AutoAgreementCreatedProcessDto dto = new AutoAgreementCreatedProcessDto();
        dto.setAutoAgreement(autoAgreement);

        when(repository.generateAgreementNumber(2)).thenReturn(ConstantUtil.GENERATED_AGREEMENT_NUMBER);

        // Act
        AutoAgreementCreatedProcessDto result = chainPart.process(dto);

        // Assert
        assertEquals(ConstantUtil.GENERATED_AGREEMENT_NUMBER, result.getAutoAgreement().getAgreementNumber());
        verify(repository).generateAgreementNumber(2);
    }
}
