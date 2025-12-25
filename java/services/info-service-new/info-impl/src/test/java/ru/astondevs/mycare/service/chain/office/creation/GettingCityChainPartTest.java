package ru.astondevs.mycare.service.chain.office.creation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.astondevs.mycare.mapper.CityMapper;
import ru.astondevs.mycare.model.entity.City;
import ru.astondevs.mycare.repository.InfoCityRepository;
import ru.astondevs.mycare.service.chain.office.creation.dto.OfficeCreationProcessDto;
import ru.astondevs.mycare.service.chain.office.creation.impl.GettingCityChainPart;
import ru.astondevs.mycare.util.ConstUtil;
import ru.astondevs.mycare.util.dto.chain.OfficeCreationProcessDtoUtil;
import ru.astondevs.mycare.util.model.CityUtil;

/**
 * Юнит-тесты для {@link GettingCityChainPart}.
 *
 */
@ExtendWith(MockitoExtension.class)
class GettingCityChainPartTest {

    @Mock
    private InfoCityRepository infoCityRepository;

    @Mock
    private CityMapper cityMapper;

    @InjectMocks
    private GettingCityChainPart gettingCityChainPart;

    private OfficeCreationProcessDto processDto;
    private OfficeCreationProcessDto expectedDto;
    private City city;

    @BeforeEach
    void setUp() {
        processDto = OfficeCreationProcessDtoUtil.getInitialDto();
        expectedDto = OfficeCreationProcessDtoUtil.getDtoAfterFirstStep();
        city = CityUtil.getCity();
    }

    @Test
    void process_WhenCityNotExists_ShouldSaveAndReturnUpdatedDto() {
        when(infoCityRepository.findByName(ConstUtil.CITY_NAME))
            .thenReturn(Optional.empty());
        when(cityMapper.mapToEntity(processDto.getRequestDto()))
            .thenReturn(city);
        when(infoCityRepository.save(city))
            .thenReturn(city);

        OfficeCreationProcessDto resultDto = gettingCityChainPart.process(processDto);

        assertEquals(expectedDto.getCity(), resultDto.getCity());
        verify(infoCityRepository, times(1)).findByName(ConstUtil.CITY_NAME);
        verify(infoCityRepository, times(1)).save(city);
    }

    @Test
    void process_WhenSaveFails_ShouldThrowException() {
        when(infoCityRepository.findByName(ConstUtil.CITY_NAME))
            .thenReturn(Optional.empty());
        when(cityMapper.mapToEntity(processDto.getRequestDto()))
            .thenReturn(city);
        when(infoCityRepository.save(city))
            .thenThrow(new RuntimeException("DB error"));

        assertThrows(RuntimeException.class,
            () -> gettingCityChainPart.process(processDto));

        verify(infoCityRepository, times(1)).save(city);
    }
}
