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
import ru.astondevs.mycare.dto.TravelProgramDto;
import ru.astondevs.mycare.dto.request.TravelInsuranceRequest;
import ru.astondevs.mycare.mapper.TravelProgramMapper;
import ru.astondevs.mycare.model.entity.TravelProgram;
import ru.astondevs.mycare.repository.TravelProgramRepository;
import ru.astondevs.mycare.service.chain.dto.InsuranceCreateProcessDto;
import ru.astondevs.mycare.service.chain.insurance.impl.create.CreateTravelProgramChainPart;

/**
 * Тестовый класс для {@link CreateTravelProgramChainPart}.
 * <p>
 * Этот класс содержит тесты, проверяющие функциональность метода
 * {@link CreateTravelProgramChainPart#process(InsuranceCreateProcessDto)}.
 * Он проверяет, что метод корректно обрабатывает входные данные,
 * взаимодействует с мапперами и репозиториями, и возвращает ожидаемый объект {@link TravelProgramDto}.
 * </p>
 */
public class CreateTravelProgramChainPartTest {

    @Mock
    private TravelProgramRepository travelProgramRepository;

    @Mock
    private TravelProgramMapper travelProgramMapper;

    @Mock
    private TravelInsuranceRequest travelInsuranceRequest;

    @InjectMocks
    private CreateTravelProgramChainPart createTravelProgramChainPart;

    private InsuranceCreateProcessDto previousData;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        previousData = new InsuranceCreateProcessDto();
        previousData.setTravelInsuranceRequest(travelInsuranceRequest);
    }

    /**
     * Тестирует метод {@link CreateTravelProgramChainPart#process(InsuranceCreateProcessDto)}.
     * <p>
     * Проверяет, что метод возвращает корректный объект {@link TravelProgramDto},
     * а также что мапперы и репозитории вызываются с правильными параметрами.
     * </p>
     */
    @Test
    void process_ShouldReturnTravelProgramDto_WhenInputIsValid() {
        TravelProgramDto travelProgramDto = new TravelProgramDto();
        TravelProgram travelProgram = new TravelProgram();

        when(travelProgramMapper.toTravelProgramDto(any(TravelInsuranceRequest.class)))
            .thenReturn(travelProgramDto);
        when(travelProgramMapper.toTravelProgram(travelProgramDto)).thenReturn(travelProgram);
        when(travelProgramRepository.save(travelProgram)).thenReturn(travelProgram);
        when(travelProgramMapper.toTravelProgramDto(travelProgram)).thenReturn(travelProgramDto);

        InsuranceCreateProcessDto result = createTravelProgramChainPart.process(previousData);

        assertNotNull(result);
        assertEquals(travelProgramDto, result.getTravelProgramDto());
        verify(travelProgramMapper, times(1)).toTravelProgramDto(
            previousData.getTravelInsuranceRequest());
        verify(travelProgramRepository, times(1)).save(travelProgram);
        verify(travelProgramMapper, times(1)).toTravelProgram(travelProgramDto);
    }
}
