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
import ru.astondevs.mycare.dto.OptionsDto;
import ru.astondevs.mycare.dto.request.TravelInsuranceRequest;
import ru.astondevs.mycare.mapper.OptionsMapper;
import ru.astondevs.mycare.model.entity.Options;
import ru.astondevs.mycare.repository.OptionsRepository;
import ru.astondevs.mycare.service.chain.dto.InsuranceCreateProcessDto;
import ru.astondevs.mycare.service.chain.insurance.impl.create.CreateOptionsChainPart;

/**
 * Тестовый класс для {@link CreateOptionsChainPart}.
 * <p>
 * Этот класс содержит тесты, проверяющие функциональность метода
 * {@link CreateOptionsChainPart#process(InsuranceCreateProcessDto)}.
 * Он проверяет, что метод корректно обрабатывает входные данные,
 * взаимодействует с мапперами и репозиториями, и возвращает ожидаемый объект {@link OptionsDto}.
 * </p>
 *@author Nazar Darveh
 */
public class CreateOptionsChainPartTest {

    @Mock
    private OptionsRepository optionsRepository;

    @Mock
    private OptionsMapper optionsMapper;

    @Mock
    private TravelInsuranceRequest travelInsuranceRequest;

    @InjectMocks
    private CreateOptionsChainPart createOptionsChainPart;

    private InsuranceCreateProcessDto previousData;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        previousData = new InsuranceCreateProcessDto();
        previousData.setTravelInsuranceRequest(travelInsuranceRequest);
    }

    /**
     * Тестирует метод {@link CreateOptionsChainPart#process(InsuranceCreateProcessDto)}.
     * <p>
     * Проверяет, что метод возвращает корректный объект {@link OptionsDto},
     * а также что мапперы и репозитории вызываются с правильными параметрами.
     * </p>
     */
    @Test
    void process_ShouldReturnOptionsDto_WhenInputIsValid() {
        Options options = new Options();
        OptionsDto optionsDto = new OptionsDto();

        when(optionsMapper.toOptions(any(TravelInsuranceRequest.class))).thenReturn(options);
        when(optionsRepository.save(options)).thenReturn(options);
        when(optionsMapper.toOptionsDto(options)).thenReturn(optionsDto);

        InsuranceCreateProcessDto result = createOptionsChainPart.process(previousData);

        assertNotNull(result);
        assertEquals(optionsDto, result.getOptionsDto());
        verify(optionsMapper, times(1)).toOptions(previousData.getTravelInsuranceRequest());
        verify(optionsRepository, times(1)).save(options);
        verify(optionsMapper, times(1)).toOptionsDto(options);
    }
}
