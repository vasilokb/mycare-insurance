package ru.astondevs.mycare.service.chain.agreement.renewing.impl;


import java.text.MessageFormat;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Service;
import ru.astondevs.mycare.exception.AgreementNotFoundException;
import ru.astondevs.mycare.model.entity.AutoInsurance;
import ru.astondevs.mycare.repository.AutoAgreementRepository;
import ru.astondevs.mycare.service.chain.agreement.renewing.AgreementRenewingChainPart;
import ru.astondevs.mycare.service.chain.agreement.renewing.dto.AgreementRenewingProcessDto;
import ru.astondevs.mycare.util.ExceptionMessage;

/**
 * Первая часть цепочки процесса {@linkplain AgreementRenewingChainPart}: получение из БД заявки на
 * создание договора автострахования, действие которого требуется продлить
 *
 * @author Mikhail Snikhovskii
 */
@Service
@Order(1)
@Slf4j
@RequiredArgsConstructor
public class GettingInsuranceChainPart implements AgreementRenewingChainPart {

    private final AutoAgreementRepository agreementRepository;

    /**
     * Обновляет <b>processDto</b>, добавляя в него найденную в БД по идентификатору зявку на
     * создание договора автострахования, действие которого требуется продлить
     *
     * @param processDto DTO для передачи данных по цепочке процессов
     * @return {@link AgreementRenewingProcessDto} DTO с обновленными данными для следующего
     * процесса цепочки
     */
    @Override
    public AgreementRenewingProcessDto process(AgreementRenewingProcessDto processDto) {
        UUID agreementId = processDto.getAgreementId();

        AutoInsurance originalInsurance = agreementRepository.findById(agreementId)
            .orElseThrow(() -> new AgreementNotFoundException(
                MessageFormat.format(ExceptionMessage.AGREEMENT_NOT_FOUND_BY_ID, agreementId)))
            .getAutoInsurance();

        processDto.setOriginalInsurance(originalInsurance);
        return processDto;
    }
}
