package ru.astondevs.mycare.service.chain.agreement.renewing.impl;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.astondevs.mycare.service.chain.agreement.renewing.dto.AgreementRenewingProcessDto;
import ru.astondevs.mycare.util.dto.chain.AgreementRenewingProcessDtoUtil;

@ExtendWith(MockitoExtension.class)
class CreatingRenewalInsuranceChainPartTest {

    @InjectMocks
    private CreatingRenewalInsuranceChainPart chainPart;

    private AgreementRenewingProcessDto inputDto;

    @BeforeEach
    void setup() {
        // Arrange
        inputDto = AgreementRenewingProcessDtoUtil.getDtoAfterFirstStep();
    }

    @Test
    @DisplayName("Создаётся renewal insurance и добавляется в процесс DTO")
    void process_shouldAddRenewalInsuranceToDto() {
        // Act
        AgreementRenewingProcessDto resultDto = chainPart.process(inputDto);

        // Assert
        assertAll("Проверка обновлённого DTO",
            () -> assertNotNull(resultDto, "DTO не должен быть null"),
            () -> assertNotNull(resultDto.getRenewalInsurance(),
                "Renewal Insurance должен быть создан")
        );
    }
}
