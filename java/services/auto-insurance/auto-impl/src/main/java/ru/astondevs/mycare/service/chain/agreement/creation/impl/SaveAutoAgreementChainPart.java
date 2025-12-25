package ru.astondevs.mycare.service.chain.agreement.creation.impl;

import java.time.LocalDate;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import ru.astondevs.mycare.model.entity.AutoAgreement;
import ru.astondevs.mycare.model.enums.PaymentStatus;
import ru.astondevs.mycare.repository.AutoAgreementRepository;
import ru.astondevs.mycare.service.chain.agreement.creation.AgreementCreateChainPart;
import ru.astondevs.mycare.service.chain.agreement.creation.dto.AutoAgreementCreatedProcessDto;

/**
 * Третья часть {@linkplain AgreementCreateChainPart} цепочки процессов, сохранение договора
 * страхования
 *
 * @author Victor Vityushov
 */
@Component
@Slf4j
@Order(3)
@RequiredArgsConstructor
public class SaveAutoAgreementChainPart implements AgreementCreateChainPart {

    private final AutoAgreementRepository repository;

    /**
     * Метод для обработки данных {@link AutoAgreementCreatedProcessDto} и сохранения
     * договора
     *
     * @param previousData DTO, содержащий данные договора
     * @return {@link AutoAgreementCreatedProcessDto} с обновленными данными договора
     */
    @Override
    public AutoAgreementCreatedProcessDto process(AutoAgreementCreatedProcessDto previousData) {
        AutoAgreement autoAgreement = previousData.getAutoAgreement();
        autoAgreement.setIsActive(true);
        autoAgreement.setPaymentStatus(PaymentStatus.PAID);
        autoAgreement.setDate(LocalDate.now());

        repository.save(autoAgreement);
        return previousData;
    }
}
