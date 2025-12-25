package ru.astondevs.mycare.controller.impl;

import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RestController;
import ru.astondevs.mycare.controller.InfoCityController;
import ru.astondevs.mycare.dto.response.CityResponseDto;
import ru.astondevs.mycare.model.entity.City;
import ru.astondevs.mycare.service.InfoCityService;

/**
 * Контроллер для {@linkplain City}, управления информацией об городах
 *
 * @author Evgeniy Rusakov
 */
@RestController
@RequiredArgsConstructor
@Slf4j
public class InfoCityControllerImpl implements InfoCityController {

    private final InfoCityService infoCityService;

    @Override
    public List<CityResponseDto> getAllCities() {
        log.info("запрос для получения всех городов.");
        return infoCityService.getAllCities();
    }
}
