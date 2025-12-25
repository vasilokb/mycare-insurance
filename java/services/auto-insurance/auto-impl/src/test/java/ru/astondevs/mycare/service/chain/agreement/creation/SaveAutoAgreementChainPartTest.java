package ru.astondevs.mycare.service.chain.agreement.creation;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

import java.time.LocalDate;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.astondevs.mycare.model.entity.AutoAgreement;
import ru.astondevs.mycare.repository.AutoAgreementRepository;
import ru.astondevs.mycare.service.chain.agreement.creation.dto.AutoAgreementCreatedProcessDto;
import ru.astondevs.mycare.service.chain.agreement.creation.impl.SaveAutoAgreementChainPart;
import ru.astondevs.mycare.util.ConstantUtil;

@ExtendWith(MockitoExtension.class)
class SaveAutoAgreementChainPartTest {

    @Mock
    private AutoAgreementRepository repository;

    @InjectMocks
    private SaveAutoAgreementChainPart chainPart;

    @Test
    @DisplayName("Process устанавливает поля, сохраняет объект и возвращает тот же DTO")
    void process_shouldSetFieldsAndSaveAgreement() {
        // Arrange
        AutoAgreement autoAgreement = new AutoAgreement();
        AutoAgreementCreatedProcessDto dto = new AutoAgreementCreatedProcessDto();
        dto.setAutoAgreement(autoAgreement);

        // Act
        AutoAgreementCreatedProcessDto result = chainPart.process(dto);

        // Assert
        AutoAgreement processedAgreement = result.getAutoAgreement();
        assertAll("Проверка полей договора",
            () -> assertTrue(processedAgreement.getIsActive(), "Agreement should be active"),
            () -> assertEquals(ConstantUtil.EXPECTED_PAYMENT_STATUS,
                processedAgreement.getPaymentStatus(), "Payment status should be PAID"),
            () -> assertEquals(LocalDate.now(), processedAgreement.getDate(),
                "Date should be today")
        );

        verify(repository, times(1)).save(autoAgreement);
        assertSame(dto, result, "Returned DTO should be the same instance as input");
    }
}
