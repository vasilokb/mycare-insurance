package ru.astondevs.mycare.service.chain.insurance.creation.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import ru.astondevs.mycare.mapper.AutoMapper;
import ru.astondevs.mycare.model.entity.Auto;
import ru.astondevs.mycare.repository.AutoRepository;
import ru.astondevs.mycare.service.chain.insurance.creation.dto.AutoInsuranceCreatedProcessDto;
import ru.astondevs.mycare.service.chain.insurance.creation.InsuranceCreateChainPart;

/**
 * Первая часть {@linkplain InsuranceCreateChainPart цепочки} процессов
 *
 * @author Victor Vityushov
 */
@Component
@Slf4j
@Order(1)
@RequiredArgsConstructor
public class CreateAutoChainPart implements InsuranceCreateChainPart {

    private final AutoRepository repository;
    private final AutoMapper mapper;

    /**
     * Метод для сохранения {@link Auto} в базе данных
     *
     * @param previousData DTO, содержащий данные заявления на страхование
     * @return {@link AutoInsuranceCreatedProcessDto} с обновленными данными характеристик авто
     */
    @Override
    public AutoInsuranceCreatedProcessDto process(AutoInsuranceCreatedProcessDto previousData) {
        Auto auto = mapper.mapToEntity(previousData.getAutoInsuranceCreateRequest().getAuto());
        repository.save(auto);

        previousData.setAuto(auto);
        return previousData;
    }
}
