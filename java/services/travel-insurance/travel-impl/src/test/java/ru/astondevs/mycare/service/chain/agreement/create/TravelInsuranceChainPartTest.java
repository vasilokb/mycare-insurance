package ru.astondevs.mycare.service.chain.agreement.create;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.util.Optional;
import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import ru.astondevs.mycare.model.entity.TravelAgreement;
import ru.astondevs.mycare.model.entity.TravelInsurance;
import ru.astondevs.mycare.repository.TravelInsuranceRepository;
import ru.astondevs.mycare.service.chain.agreement.AgreementCreateChainPart;
import ru.astondevs.mycare.service.chain.agreement.impl.create.TravelInsuranceChainPart;
import ru.astondevs.mycare.service.chain.dto.AgreementCreateProcessDto;

/**
 * Тесты для цепочки создания договора на страхование {@link AgreementCreateChainPart}.
 * <p>
 * Этот класс содержит тесты для проверки функциональности каждого шага
 * в цепочке создания договора.
 * </p>
 *
 * @author Nazar Darvesh
 */
public class TravelInsuranceChainPartTest {

    @Mock
    private TravelInsuranceRepository repository;

    @InjectMocks
    private TravelInsuranceChainPart travelInsuranceChainPart;

    private AgreementCreateProcessDto previousData;
    private UUID travelInsuranceId;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        travelInsuranceId = UUID.randomUUID();
        previousData = AgreementCreateProcessDto.builder()
            .travelInsuranceId(travelInsuranceId)
            .build();
    }

    /**
     * Тестирует метод {@link TravelInsuranceChainPart#process(AgreementCreateProcessDto)}.
     * <p>
     * Этот тест проверяет, что метод корректно обрабатывает входной объект
     * {@link AgreementCreateProcessDto}, получает соответствующее заявление на страхование по id
     * и создает новый объект {@link TravelAgreement}, устанавливая в него полученное заявление.
     * </p>
     */
    @Test
    void TravelInsuranceChainPartTest_WhenInsuranceFound() {
        TravelInsurance travelInsurance = mock(TravelInsurance.class);

        when(repository.findByIdWithoutFetchingRelations(previousData.getTravelInsuranceId()))
            .thenReturn(Optional.of(travelInsurance));

        AgreementCreateProcessDto result = travelInsuranceChainPart.process(previousData);

        assertEquals(travelInsurance, result.getTravelAgreement().getTravelInsurance());
    }

    /**
     * Тестирует метод {@link TravelInsuranceChainPart#process(AgreementCreateProcessDto)}.
     * <p>
     * Этот тест проверяет, что метод выбрасывает исключение IllegalArgumentException,
     * если страховка не найдена по заданному идентификатору.
     * </p>
     */
    @Test
    void TravelInsuranceChainPart_ShouldThrowException_WhenTravelInsuranceNotFound() {
        when(repository.findByIdWithoutFetchingRelations(travelInsuranceId))
            .thenReturn(Optional.empty());

        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class, () -> travelInsuranceChainPart.process(previousData)
        );

        assertEquals("Travel insurance not found", exception.getMessage());
    }
}
