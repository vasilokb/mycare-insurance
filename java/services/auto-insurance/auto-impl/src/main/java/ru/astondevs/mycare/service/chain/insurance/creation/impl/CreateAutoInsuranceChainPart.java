package ru.astondevs.mycare.service.chain.insurance.creation.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import ru.astondevs.mycare.mapper.AutoInsuranceMapper;
import ru.astondevs.mycare.model.entity.AutoInsurance;
import ru.astondevs.mycare.repository.AutoInsuranceRepository;
import ru.astondevs.mycare.service.chain.insurance.creation.dto.AutoInsuranceCreatedProcessDto;
import ru.astondevs.mycare.service.chain.insurance.creation.InsuranceCreateChainPart;

/**
 * Третья часть {@linkplain InsuranceCreateChainPart цепочки} процессов
 *
 * @author Victor Vityushov
 */
@Component
@Slf4j
@Order(3)
@RequiredArgsConstructor
public class CreateAutoInsuranceChainPart implements InsuranceCreateChainPart {

    private final AutoInsuranceRepository repository;
    private final AutoInsuranceMapper mapper;

    /**
     * Метод для сохранения {@link AutoInsurance} в базе данных
     *
     * @param previousData DTO, содержащий данные заявления на страхование
     * @return {@link AutoInsuranceCreatedProcessDto} с обновленными данными программы страхования
     * авто
     */
    @Override
    public AutoInsuranceCreatedProcessDto process(AutoInsuranceCreatedProcessDto previousData) {
        AutoInsurance autoInsurance = mapper.mapToEntity(
            previousData.getAuto(),
            previousData.getAutoProgram(),
            previousData.getAutoInsuranceCreateRequest().getAutoInsurance()
        );
        previousData.setAutoInsurance(repository.save(autoInsurance));
        return previousData;
    }
}
