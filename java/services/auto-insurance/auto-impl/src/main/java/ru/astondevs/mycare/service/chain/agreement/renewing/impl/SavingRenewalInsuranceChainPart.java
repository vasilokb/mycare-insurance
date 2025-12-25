package ru.astondevs.mycare.service.chain.agreement.renewing.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Service;
import ru.astondevs.mycare.model.entity.AutoInsurance;
import ru.astondevs.mycare.repository.AutoInsuranceRepository;
import ru.astondevs.mycare.service.chain.agreement.renewing.AgreementRenewingChainPart;
import ru.astondevs.mycare.service.chain.agreement.renewing.dto.AgreementRenewingProcessDto;

/**
 * Третья часть цепочки процесса {@linkplain AgreementRenewingChainPart}: сохранение в БД заявки на
 * продление договора автострахования
 *
 * @author Mikhail Snikhovskii
 */
@Service
@Order(3)
@Slf4j
@RequiredArgsConstructor
public class SavingRenewalInsuranceChainPart implements AgreementRenewingChainPart {

    private final AutoInsuranceRepository insuranceRepository;

    /**
     * Сохраняет в БД заявку на продление договора автострахования и обновляет <b>processDto</b>
     * возвращенной при сохранении заявкой
     *
     * @param processDto DTO для передачи данных по цепочке процессов
     * @return {@link AgreementRenewingProcessDto} DTO с обновленными данными для следующего
     * процесса цепочки
     */
    @Override
    public AgreementRenewingProcessDto process(AgreementRenewingProcessDto processDto) {
        AutoInsurance saved = insuranceRepository.save(processDto.getRenewalInsurance());
        processDto.setRenewalInsurance(saved);
        return processDto;
    }
}
