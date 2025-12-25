package ru.astondevs.mycare.service.chain.office.creation.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Service;
import ru.astondevs.mycare.mapper.OfficeMapper;
import ru.astondevs.mycare.model.entity.Office;
import ru.astondevs.mycare.repository.InfoOfficeRepository;
import ru.astondevs.mycare.service.chain.office.creation.OfficeCreationChainPart;
import ru.astondevs.mycare.service.chain.office.creation.dto.OfficeCreationProcessDto;

/**
 * Вторая часть цепочки процесса {@linkplain OfficeCreationChainPart}: создание объекта
 * {@linkplain Office} и сохранение его в БД
 *
 * @author Zolin Egor
 */
@Service
@Order(2)
@Slf4j
@RequiredArgsConstructor
public class CreatingOfficeChainPart implements OfficeCreationChainPart {

    private final InfoOfficeRepository infoOfficeRepository;

    private final OfficeMapper officeMapper;

    /**
     * Метод для обработки данных {@link OfficeCreationProcessDto} и сохранения в БД объекта
     * {@link Office}
     *
     * @param processDto Данные, полученные на предыдущем шаге цепочки
     * @return {@link OfficeCreationProcessDto} с обновленными данными офиса
     */
    @Override
    public OfficeCreationProcessDto process(OfficeCreationProcessDto processDto) {
        Office office = officeMapper.mapToEntity(processDto.getRequestDto());
        office.setCity(processDto.getCity());
        processDto.setOffice(infoOfficeRepository.save(office));

        return processDto;
    }
}
