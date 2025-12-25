package ru.astondevs.mycare.service;

import java.util.List;
import ru.astondevs.mycare.dto.response.CityResponseDto;

/**
 * Сервис для работы с данными городов. Предоставляет методы для работы с городами
 *
 * @author Evgeniy Rusakov
 */
public interface InfoCityService {

    /**
     * Получает список всех городов и преобразует их в стандартный DTO формат ответа.
     *
     * @return DTO ответа с информацией о городах
     */
    List<CityResponseDto> getAllCities();
}
