package ru.astondevs.mycare.service.chain.office.creation.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Service;
import ru.astondevs.mycare.mapper.CityMapper;
import ru.astondevs.mycare.repository.InfoCityRepository;
import ru.astondevs.mycare.service.chain.office.creation.OfficeCreationChainPart;
import ru.astondevs.mycare.service.chain.office.creation.dto.OfficeCreationProcessDto;
import ru.astondevs.mycare.model.entity.City;

/**
 * Первая часть цепочки процесса {@linkplain OfficeCreationChainPart}: поиск в БД города по
 * названию, и, если город не найден, создание нового
 *
 * @author Zolin Egor
 */
@Service
@Order(1)
@Slf4j
@RequiredArgsConstructor
public class GettingCityChainPart implements OfficeCreationChainPart {

    private final InfoCityRepository infoCityRepository;
    private final CityMapper cityMapper;

    /**
     * Метод для обработки данных {@link OfficeCreationProcessDto} и сохранения в него найденного в
     * БД или созданного {@linkplain City}
     *
     * @param processDto DTO для передачи данных по цепочке процессов
     * @return {@link OfficeCreationProcessDto} с обновленными данными офиса
     */
    @Override
    public OfficeCreationProcessDto process(OfficeCreationProcessDto processDto) {
        processDto.setCity(infoCityRepository.findByName(processDto.getRequestDto().cityName())
            .orElseGet(
                () -> infoCityRepository.save(cityMapper.mapToEntity(processDto.getRequestDto()))));

        return processDto;
    }
}
