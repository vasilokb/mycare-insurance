package ru.astondevs.mycare.service.chain.insurance.creation.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import ru.astondevs.mycare.mapper.AutoProgramMapper;
import ru.astondevs.mycare.model.entity.AutoProgram;
import ru.astondevs.mycare.repository.AutoProgramRepository;
import ru.astondevs.mycare.service.chain.insurance.creation.dto.AutoInsuranceCreatedProcessDto;
import ru.astondevs.mycare.service.chain.insurance.creation.InsuranceCreateChainPart;

/**
 * Вторая часть {@linkplain InsuranceCreateChainPart цепочки} процессов
 *
 * @author Victor Vityushov
 */
@Component
@Slf4j
@Order(2)
@RequiredArgsConstructor
public class CreateAutoProgramChainPart implements InsuranceCreateChainPart {

    private final AutoProgramRepository repository;
    private final AutoProgramMapper mapper;

    /**
     * Метод для сохранения {@link AutoProgram} в базе данных
     *
     * @param previousData DTO, содержащий данные заявления на страхование
     * @return {@link AutoInsuranceCreatedProcessDto} с обновленными данными программы страхования
     * авто
     */
    @Override
    public AutoInsuranceCreatedProcessDto process(AutoInsuranceCreatedProcessDto previousData) {

        AutoProgram autoProgram = mapper.mapToEntity(
            previousData.getAutoInsuranceCreateRequest().getAutoProgram()
        );
        repository.save(autoProgram);

        previousData.setAutoProgram(autoProgram);
        return previousData;
    }
}
