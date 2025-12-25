package ru.astondevs.mycare.service.chain.agreement.creation.impl;

import java.text.MessageFormat;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import ru.astondevs.mycare.exception.InsuranceNotFoundException;
import ru.astondevs.mycare.model.entity.AutoAgreement;
import ru.astondevs.mycare.model.entity.AutoInsurance;
import ru.astondevs.mycare.repository.AutoInsuranceRepository;
import ru.astondevs.mycare.service.chain.agreement.creation.AgreementCreateChainPart;
import ru.astondevs.mycare.service.chain.agreement.creation.dto.AutoAgreementCreatedProcessDto;
import ru.astondevs.mycare.util.ExceptionMessage;

/**
 * Первая часть {@linkplain AgreementCreateChainPart} цепочки процессов, получение информации о
 * программе страхования и начало создания номера договора
 *
 * @author Victor Vityushov
 */
@Component
@Slf4j
@Order(1)
@RequiredArgsConstructor
public class SetAutoInsuranceChainPart implements AgreementCreateChainPart {

    private final AutoInsuranceRepository repository;

    /**
     * Метод для обработки данных {@link AutoInsurance} и получения InsuranceType
     *
     * @param previousData DTO, содержащий данные договора
     * @return {@link AutoAgreementCreatedProcessDto} с обновленными данными договора
     */
    @Override
    public AutoAgreementCreatedProcessDto process(AutoAgreementCreatedProcessDto previousData) {
        UUID autoInsuranceId = previousData.getAutoInsuranceId();
        AutoInsurance autoInsurance = repository
            .findById(autoInsuranceId)
            .orElseThrow(() -> new InsuranceNotFoundException(
                MessageFormat.format(ExceptionMessage.INSURANCE_NOT_FOUND_BY_ID, autoInsuranceId)
                )
            );

        AutoAgreement autoAgreement = new AutoAgreement();
        autoAgreement.setAutoInsurance(autoInsurance);
        previousData.setAutoAgreement(autoAgreement);
        return previousData;
    }
}
