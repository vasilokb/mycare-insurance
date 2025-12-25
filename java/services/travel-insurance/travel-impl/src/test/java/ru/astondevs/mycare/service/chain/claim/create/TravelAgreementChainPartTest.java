package ru.astondevs.mycare.service.chain.claim.create;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;
import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import ru.astondevs.mycare.dto.request.TravelClaimRequest;
import ru.astondevs.mycare.model.entity.TravelAgreement;
import ru.astondevs.mycare.repository.TravelAgreementRepository;
import ru.astondevs.mycare.service.chain.claim.impl.create.TravelAgreementChainPart;
import ru.astondevs.mycare.service.chain.dto.ClaimCreateProcessDto;
import ru.astondevs.mycare.starterexceptionhandler.exception.NotFoundException;

/**
 * Тесты для первой части цепочки создания заявления на страховую выплату
 * {@link TravelAgreementChainPart}.
 * <p>
 * Этот класс содержит юнит-тесты для метода обработки данных, который получает договор страхования
 * по идентификатору и обновляет DTO заявления.
 * </p>
 */
public class TravelAgreementChainPartTest {

    @Mock
    private TravelAgreementRepository agreementRepository;

    @Mock
    private TravelClaimRequest travelClaimRequest;

    @Mock
    private TravelAgreement travelAgreement;

    @InjectMocks
    private TravelAgreementChainPart travelAgreementChainPart;

    private ClaimCreateProcessDto claimCreateProcessDto;

    private UUID agreementId;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        claimCreateProcessDto = new ClaimCreateProcessDto();
        claimCreateProcessDto.setTravelClaimRequest(travelClaimRequest);
        agreementId = UUID.randomUUID();
    }

    /**
     * Тестирует метод {@link TravelAgreementChainPart#process(ClaimCreateProcessDto)}.
     * <p>
     * Этот тест проверяет, что метод корректно обновляет DTO с данными договора, когда договор с
     * заданным идентификатором найден в репозитории.
     * </p>
     */
    @Test
    void process_ShouldUpdateDto_WhenAgreementFound() {

        when(travelClaimRequest.travelAgreementId()).thenReturn(agreementId);
        when(agreementRepository.findById(agreementId)).thenReturn(Optional.of(travelAgreement));

        ClaimCreateProcessDto result = travelAgreementChainPart.process(claimCreateProcessDto);

        assertNotNull(result);
        assertEquals(travelAgreement, result.getAgreement());
        verify(agreementRepository, times(1)).findById(agreementId);
    }

    /**
     * Тестирует метод {@link TravelAgreementChainPart#process(ClaimCreateProcessDto)}.
     * <p>
     * Этот тест проверяет, что метод выбрасывает исключение {@link NotFoundException}, если договор
     * с заданным идентификатором не найден в репозитории.
     * </p>
     */
    @Test
    void process_ShouldThrowNotFoundException_WhenAgreementNotFound() {

        when(travelClaimRequest.travelAgreementId()).thenReturn(agreementId);
        when(agreementRepository.findById(agreementId)).thenReturn(Optional.empty());

        NotFoundException exception = assertThrows(
            NotFoundException.class, () -> travelAgreementChainPart.process(claimCreateProcessDto)
        );

        assertEquals("Договор с id " + agreementId + "не найден", exception.getMessage());
        verify(agreementRepository, times(1)).findById(agreementId);
    }
}
