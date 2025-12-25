package ru.astondevs.mycare.service.chain.agreement.create;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.time.LocalDate;
import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import ru.astondevs.mycare.model.entity.TravelAgreement;
import ru.astondevs.mycare.model.entity.TravelInsurance;
import ru.astondevs.mycare.model.enums.PaymentStatus;
import ru.astondevs.mycare.repository.TravelAgreementRepository;
import ru.astondevs.mycare.service.chain.agreement.impl.create.SaveAgreementChainPart;
import ru.astondevs.mycare.service.chain.dto.AgreementCreateProcessDto;

/**
 * Тесты для третьей части цепочки создания договора на страхование {@link SaveAgreementChainPart}.
 * <p>
 * Этот класс содержит тесты для проверки функциональности метода
 * {@link SaveAgreementChainPart#process(AgreementCreateProcessDto)}.
 * </p>
 */
public class SaveAgreementChainPartTest {

    @Mock
    private TravelAgreementRepository repository;

    @InjectMocks
    private SaveAgreementChainPart saveAgreementChainPart;

    private AgreementCreateProcessDto previousData;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        TravelAgreement travelAgreement = new TravelAgreement();
        travelAgreement.setTravelInsurance(mock(TravelInsurance.class));

        previousData = AgreementCreateProcessDto.builder()
            .travelAgreement(travelAgreement)
            .travelInsuranceId(UUID.randomUUID())
            .build();
    }

    /**
     * Тестирует метод {@link SaveAgreementChainPart#process(AgreementCreateProcessDto)}.
     * <p>
     * Проверяет, что договор сохраняется с корректными данными.
     * </p>
     */
    @Test
    void process_ShouldSaveAgreement_WhenDataIsValid() {
        when(repository.save(any(TravelAgreement.class))).thenAnswer(invocation -> {
            TravelAgreement savedAgreement = invocation.getArgument(0);
            savedAgreement.setTravelAgreementId(UUID.randomUUID());
            return savedAgreement;
        });

        AgreementCreateProcessDto result = saveAgreementChainPart.process(previousData);

        TravelAgreement savedAgreement = result.getTravelAgreement();
        assertEquals(LocalDate.now(), savedAgreement.getDate());
        assertEquals(true, savedAgreement.getIsActive());
        assertEquals(PaymentStatus.PAID, savedAgreement.getPaymentStatus());
        assertEquals(previousData.getTravelAgreement(), savedAgreement);
    }
}
