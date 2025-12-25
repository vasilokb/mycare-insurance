package ru.astondevs.mycare.service.impl;

import jakarta.transaction.Transactional;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.astondevs.mycare.dto.response.CityResponseDto;
import ru.astondevs.mycare.mapper.CityMapper;
import ru.astondevs.mycare.model.entity.City;
import ru.astondevs.mycare.repository.InfoCityRepository;
import ru.astondevs.mycare.service.InfoCityService;

/**
 * Реализация интерфейса {@linkplain InfoCityService}. Предоставляет методы для работы с городами
 *
 * @author Evgeniy Rusakov
 */
@Service
@RequiredArgsConstructor
public class InfoCityServiceImpl implements InfoCityService {

    private final InfoCityRepository infoCityRepository;
    private final CityMapper cityMapper;

    /**
     * Получает список всех городов и преобразует их в стандартный DTO формат ответа.
     *
     * @return DTO ответа с информацией о городах
     */
    @Transactional
    public List<CityResponseDto> getAllCities() {
        List<City> cities = infoCityRepository.findAll();
        return cityMapper.toUniqueDtoList(cities);
    }
}
