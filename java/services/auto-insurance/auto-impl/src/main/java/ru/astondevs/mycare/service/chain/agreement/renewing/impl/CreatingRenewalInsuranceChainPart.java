package ru.astondevs.mycare.service.chain.agreement.renewing.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Service;
import ru.astondevs.mycare.dto.request.AgreementRenewingRequestDto;
import ru.astondevs.mycare.model.entity.AutoInsurance;
import ru.astondevs.mycare.model.enums.InsuranceStatus;
import ru.astondevs.mycare.service.chain.agreement.renewing.AgreementRenewingChainPart;
import ru.astondevs.mycare.service.chain.agreement.renewing.dto.AgreementRenewingProcessDto;

/**
 * Вторая часть цепочки процесса {@linkplain AgreementRenewingChainPart}: создание заявки на
 * продление договора автострахования для последующего сохранения в БД
 *
 * @author Mikhail Snikhovskii
 */
@Service
@Order(2)
@Slf4j
@RequiredArgsConstructor
public class CreatingRenewalInsuranceChainPart implements AgreementRenewingChainPart {

    /**
     * Создает заявку на продление договора автострахования из композиции данных оригинальной заявки
     * и данных запроса, добавляя ее в <b>processDto</b>
     *
     * @param processDto DTO для передачи данных по цепочке процессов
     * @return {@link AgreementRenewingProcessDto} DTO с обновленными данными для следующего
     * процесса цепочки
     */
    @Override
    public AgreementRenewingProcessDto process(AgreementRenewingProcessDto processDto) {

        AutoInsurance original = processDto.getOriginalInsurance();
        AgreementRenewingRequestDto requested = processDto.getRequestDto();

        AutoInsurance renewal = AutoInsurance.builder()
            .individualId(original.getIndividualId())
            .autoProgram(original.getAutoProgram())
            .insuranceStatus(InsuranceStatus.PENDING)
            .sumInsured(original.getSumInsured())
            .cost(requested.cost())
            .insuranceType(original.getInsuranceType())
            .auto(original.getAuto())
            .startDate(requested.startDate())
            .endDate(requested.endDate())
            .paymentFrequency(requested.paymentFrequency())
            .paymentSum(requested.paymentSum())
            .isDeleted(false)
            .build();

        processDto.setRenewalInsurance(renewal);
        return processDto;
    }
}
