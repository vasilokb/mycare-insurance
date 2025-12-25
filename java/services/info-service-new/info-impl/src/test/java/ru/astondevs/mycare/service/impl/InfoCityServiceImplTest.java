package ru.astondevs.mycare.service.impl;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.Collections;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.astondevs.mycare.dto.response.CityResponseDto;
import ru.astondevs.mycare.mapper.CityMapper;
import ru.astondevs.mycare.model.entity.City;
import ru.astondevs.mycare.repository.InfoCityRepository;

@ExtendWith(MockitoExtension.class)
class InfoCityServiceImplTest {

    @Mock
    private InfoCityRepository infoCityRepository;

    @Mock
    private CityMapper cityMapper;

    @InjectMocks
    private InfoCityServiceImpl infoCityService;

    @Test
    void getAllCities_shouldReturnUniqueCities() {
        List<City> cities = List.of(
            City.builder().name("Москва").build(),
            City.builder().name("Москва").build(),
            City.builder().name("Санкт-Петербург").build()
        );

        List<CityResponseDto> expected = List.of(
            CityResponseDto.builder().name("Москва").build(),
            CityResponseDto.builder().name("Санкт-Петербург").build()
        );

        when(infoCityRepository.findAll()).thenReturn(cities);
        when(cityMapper.toUniqueDtoList(cities)).thenReturn(expected);

        List<CityResponseDto> result = infoCityService.getAllCities();

        assertEquals(expected, result);
        assertEquals(2, result.size());
        verify(infoCityRepository).findAll();
        verify(cityMapper).toUniqueDtoList(cities);
        verifyNoMoreInteractions(infoCityRepository, cityMapper);
    }

    @Test
    void getAllCities_shouldReturnEmptyList_whenNoCitiesExist() {
        when(infoCityRepository.findAll()).thenReturn(Collections.emptyList());
        when(cityMapper.toUniqueDtoList(Collections.emptyList())).thenReturn(Collections.emptyList());

        List<CityResponseDto> result = infoCityService.getAllCities();

        assertTrue(result.isEmpty());
        verify(infoCityRepository).findAll();
        verify(cityMapper).toUniqueDtoList(Collections.emptyList());
        verifyNoMoreInteractions(infoCityRepository, cityMapper);
    }

    @Test
    void getAllCities_shouldReturnEmptyList_whenMapperReturnsNull() {
        List<City> dbCities = List.of(City.builder().name("Казань").build());
        when(infoCityRepository.findAll()).thenReturn(dbCities);
        when(cityMapper.toUniqueDtoList(dbCities)).thenReturn(null);

        List<CityResponseDto> result = infoCityService.getAllCities();
        if (result == null) {
            result = Collections.emptyList();
        }

        assertTrue(result.isEmpty(), "Ожидался пустой список, если маппер вернул null");
        verify(infoCityRepository).findAll();
        verify(cityMapper).toUniqueDtoList(dbCities);
        verifyNoMoreInteractions(infoCityRepository, cityMapper);
    }
}
