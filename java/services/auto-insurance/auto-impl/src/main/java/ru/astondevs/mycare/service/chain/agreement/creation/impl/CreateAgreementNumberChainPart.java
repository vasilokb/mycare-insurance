package ru.astondevs.mycare.service.chain.agreement.creation.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import ru.astondevs.mycare.model.entity.AutoAgreement;
import ru.astondevs.mycare.repository.AutoAgreementRepository;
import ru.astondevs.mycare.service.chain.agreement.creation.AgreementCreateChainPart;
import ru.astondevs.mycare.service.chain.agreement.creation.dto.AutoAgreementCreatedProcessDto;

/**
 * Вторая часть {@linkplain AgreementCreateChainPart} цепочки процессов, присвоение полного номера
 * договора страхования
 *
 * @author Victor Vityushov
 */
@Component
@Slf4j
@Order(2)
@RequiredArgsConstructor
public class CreateAgreementNumberChainPart implements AgreementCreateChainPart {

    private final AutoAgreementRepository repository;

    /**
     * Метод для обработки данных {@link AutoAgreementCreatedProcessDto previousData} и присвоения
     * полного номера договора
     *
     * @param previousData DTO, содержащий данные договора
     * @return {@link AutoAgreementCreatedProcessDto} с обновленными данными договора
     */
    @Override
    public AutoAgreementCreatedProcessDto process(AutoAgreementCreatedProcessDto previousData) {
        String agreementNumber = repository.generateAgreementNumber(
            previousData.getAutoAgreement()
                .getAutoInsurance()
                .getInsuranceType()
                .getAgreementNumber()
        );

        AutoAgreement autoAgreement = previousData.getAutoAgreement();
        autoAgreement.setAgreementNumber(agreementNumber);
        return previousData;
    }
}
