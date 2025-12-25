package ru.astondevs.mycare.service.impl.chain.claims.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import ru.astondevs.mycare.mapper.InsuranceClaimMapper;
import ru.astondevs.mycare.model.entity.InsuranceClaim;
import ru.astondevs.mycare.repository.InsuranceClaimRepository;
import ru.astondevs.mycare.service.impl.chain.claims.InsuranceClaimCreateChainPart;
import ru.astondevs.mycare.service.impl.dto.InsuranceClaimCreateProcessDto;

/**
 * Первая часть {@linkplain InsuranceClaimCreateChainPart цепочки} процессов
 *
 * @author Pavel Zhykhar
 */
@Order(1)
@Slf4j
@Component
@RequiredArgsConstructor
public class MapAndSaveInsuranceClaimChainPart implements InsuranceClaimCreateChainPart{

    private final InsuranceClaimRepository repository;

    private final InsuranceClaimMapper insuranceClaimMapper;

    /**
     * Преобразует и сохраняет страховое заявление, обновляет данные процесса
     *
     * @param previousData Объект {@link InsuranceClaimCreateProcessDto}, содержащий данные предыдущих этапов процесса
     * @return {@link InsuranceClaimCreateProcessDto} с обновленными данными о страховом заявлении после сохранения
     */
    @Override
    public InsuranceClaimCreateProcessDto process(InsuranceClaimCreateProcessDto previousData) {
        InsuranceClaim insuranceClaim = insuranceClaimMapper.mapToEntityWithDefaults(previousData.getInsuranceClaim());

        insuranceClaim = repository.save(insuranceClaim);

        previousData.setInsuranceClaim(insuranceClaimMapper.mapToDto(insuranceClaim));

        return previousData;
    }
}
