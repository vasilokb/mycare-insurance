package ru.astondevs.mycare.service.chain.insurance.create;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import ru.astondevs.mycare.dto.TravelInsuranceDto;
import ru.astondevs.mycare.dto.request.TravelInsuranceRequest;
import ru.astondevs.mycare.mapper.TravelInsuranceMapper;
import ru.astondevs.mycare.model.entity.TravelInsurance;
import ru.astondevs.mycare.repository.TravelInsuranceRepository;
import ru.astondevs.mycare.service.chain.dto.InsuranceCreateProcessDto;
import ru.astondevs.mycare.service.chain.insurance.impl.create.CreateTravelInsuranceChainPart;

/**
 * Тестовый класс для {@link CreateTravelInsuranceChainPart}.
 * <p>
 * Этот класс содержит тесты, проверяющие функциональность метода
 * {@link CreateTravelInsuranceChainPart#process(InsuranceCreateProcessDto)}.
 * Он проверяет, что метод корректно обрабатывает входные данные,
 * взаимодействует с мапперами и репозиториями, и возвращает ожидаемый объект {@link TravelInsuranceDto}.
 * </p>
 */
public class CreateTravelInsuranceChainPartTest {

    @Mock
    private TravelInsuranceRepository travelInsuranceRepository;

    @Mock
    private TravelInsuranceMapper travelInsuranceMapper;

    @Mock
    private TravelInsuranceRequest travelInsuranceRequest;

    @InjectMocks
    private CreateTravelInsuranceChainPart createTravelInsuranceChainPart;

    private InsuranceCreateProcessDto previousData;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        previousData = new InsuranceCreateProcessDto();
        previousData.setTravelInsuranceRequest(travelInsuranceRequest);
    }

    /**
     * Тестирует метод {@link CreateTravelInsuranceChainPart#process(InsuranceCreateProcessDto)}.
     * <p>
     * Проверяет, что метод возвращает корректный объект {@link TravelInsuranceDto},
     * а также что мапперы и репозитории вызываются с правильными параметрами.
     * </p>
     */
    @Test
    void process_ShouldReturnTravelInsuranceDto_WhenInputIsValid() {
        TravelInsuranceDto travelInsuranceDto = new TravelInsuranceDto();
        TravelInsurance travelInsurance = new TravelInsurance();

        when(travelInsuranceMapper.toTravelInsuranceDto(any(TravelInsuranceRequest.class)))
            .thenReturn(travelInsuranceDto);
        when(travelInsuranceMapper.toTravelInsurance(travelInsuranceDto)).thenReturn(travelInsurance);
        when(travelInsuranceRepository.save(travelInsurance)).thenReturn(travelInsurance);
        when(travelInsuranceMapper.toTravelInsuranceDto(travelInsurance)).thenReturn(travelInsuranceDto);

        InsuranceCreateProcessDto result = createTravelInsuranceChainPart.process(previousData);

        assertNotNull(result);
        assertEquals(travelInsuranceDto, result.getTravelInsuranceDto());
        verify(travelInsuranceMapper, times(1))
            .toTravelInsuranceDto(previousData.getTravelInsuranceRequest());
        verify(travelInsuranceRepository, times(1)).save(travelInsurance);
        verify(travelInsuranceMapper, times(1)).toTravelInsurance(travelInsuranceDto);
    }
}
