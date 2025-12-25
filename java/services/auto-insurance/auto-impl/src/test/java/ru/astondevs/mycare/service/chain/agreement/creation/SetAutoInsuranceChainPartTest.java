package ru.astondevs.mycare.service.chain.agreement.creation;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.when;

import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.astondevs.mycare.exception.InsuranceNotFoundException;
import ru.astondevs.mycare.model.entity.AutoInsurance;
import ru.astondevs.mycare.repository.AutoInsuranceRepository;
import ru.astondevs.mycare.service.chain.agreement.creation.dto.AutoAgreementCreatedProcessDto;
import ru.astondevs.mycare.service.chain.agreement.creation.impl.SetAutoInsuranceChainPart;
import ru.astondevs.mycare.util.ConstantUtil;

@ExtendWith(MockitoExtension.class)
class SetAutoInsuranceChainPartTest {

    @Mock
    private AutoInsuranceRepository repository;

    @InjectMocks
    private SetAutoInsuranceChainPart chainPart;

    private AutoInsurance autoInsurance;
    private AutoAgreementCreatedProcessDto existingDto;
    private AutoAgreementCreatedProcessDto nonExistingDto;

    @BeforeEach
    void setUp() {
        autoInsurance = AutoInsurance.builder()
            .autoInsuranceId(ConstantUtil.EXISTING_INSURANCE_ID)
            .build();

        existingDto = AutoAgreementCreatedProcessDto.builder()
            .autoInsuranceId(ConstantUtil.EXISTING_INSURANCE_ID)
            .build();

        nonExistingDto = AutoAgreementCreatedProcessDto.builder()
            .autoInsuranceId(ConstantUtil.NON_EXISTING_INSURANCE_ID)
            .build();
    }

    @Test
    @DisplayName("Успешное присвоение AutoInsurance в AutoAgreement")
    void processWhenAutoInsuranceFoundSetsAutoAgreement() {
        // Arrange
        when(repository.findById(ConstantUtil.EXISTING_INSURANCE_ID))
            .thenReturn(Optional.of(autoInsurance));

        // Act
        AutoAgreementCreatedProcessDto result = chainPart.process(existingDto);

        // Assert
        assertAll("Проверка присвоения AutoInsurance",
            () -> assertNotNull(result, "DTO не должен быть null"),
            () -> assertNotNull(result.getAutoAgreement(), "AutoAgreement не должен быть null"),
            () -> assertEquals(autoInsurance, result.getAutoAgreement().getAutoInsurance(),
                "AutoInsurance должен совпадать")
        );
    }

    @Test
    @DisplayName("Если AutoInsurance не найден, выбрасывается NotFoundException")
    void processWhenAutoInsuranceNotFoundThrowsNotFoundException() {
        // Arrange
        when(repository.findById(ConstantUtil.NON_EXISTING_INSURANCE_ID))
            .thenReturn(Optional.empty());

        // Act & Assert
        InsuranceNotFoundException exception = assertThrows(InsuranceNotFoundException.class,
            () -> chainPart.process(nonExistingDto));

        assertTrue(exception.getMessage().contains(ConstantUtil.NON_EXISTING_INSURANCE_ID.toString()),
            "Сообщение должно содержать ID");
    }
}
