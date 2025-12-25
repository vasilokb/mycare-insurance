package ru.astondevs.mycare.service.chain.claim.create;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import ru.astondevs.mycare.dto.request.TravelClaimRequest;
import ru.astondevs.mycare.mapper.TravelClaimMapper;
import ru.astondevs.mycare.model.entity.TravelAgreement;
import ru.astondevs.mycare.model.entity.TravelClaim;
import ru.astondevs.mycare.repository.TravelClaimRepository;
import ru.astondevs.mycare.service.chain.claim.impl.create.TravelClaimChainPart;
import ru.astondevs.mycare.service.chain.dto.ClaimCreateProcessDto;

/**
 * Тесты для второй части цепочки создания заявления на страховую выплату
 * {@link TravelClaimChainPart}.
 * <p>
 * Этот класс содержит юнит-тесты для метода обработки данных, который сохраняет заявление на
 * страховую выплату в репозитории.
 * </p>
 */
public class TravelClaimChainPartTest {

    @Mock
    private TravelClaimRepository claimRepository;

    @Mock
    private TravelClaimMapper claimMapper;

    @InjectMocks
    private TravelClaimChainPart travelClaimChainPart;

    private ClaimCreateProcessDto claimCreateProcessDto;

    @Mock
    private TravelClaimRequest travelClaimRequest;

    @Mock
    private TravelClaim travelClaim;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        claimCreateProcessDto = new ClaimCreateProcessDto();
        claimCreateProcessDto.setTravelClaimRequest(travelClaimRequest);
    }

    /**
     * Тестирует метод {@link TravelClaimChainPart#process(ClaimCreateProcessDto)}.
     * <p>
     * Этот тест проверяет, что метод корректно сохраняет заявление на страховую выплату и обновляет
     * DTO с данными о заявлении.
     * </p>
     */
    @Test
    void process_ShouldSaveClaimAndUpdateDto() {
        claimCreateProcessDto.setAgreement(new TravelAgreement());

        when(claimMapper.requestToClaim(travelClaimRequest)).thenReturn(travelClaim);
        when(claimRepository.save(travelClaim)).thenReturn(travelClaim);

        ClaimCreateProcessDto result = travelClaimChainPart.process(claimCreateProcessDto);

        assertNotNull(result);
        assertEquals(travelClaim, result.getTravelClaim());
        verify(claimMapper, times(1)).requestToClaim(travelClaimRequest);
        verify(claimRepository, times(1)).save(travelClaim);
    }
}