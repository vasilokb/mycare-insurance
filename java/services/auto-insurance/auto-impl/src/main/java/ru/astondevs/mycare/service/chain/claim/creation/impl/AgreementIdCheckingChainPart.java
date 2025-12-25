package ru.astondevs.mycare.service.chain.claim.creation.impl;


import java.text.MessageFormat;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Service;
import ru.astondevs.mycare.exception.AgreementNotFoundException;
import ru.astondevs.mycare.model.entity.AutoAgreement;
import ru.astondevs.mycare.repository.AutoAgreementRepository;
import ru.astondevs.mycare.service.chain.claim.creation.ClaimCreationChainPart;
import ru.astondevs.mycare.service.chain.claim.creation.dto.AutoClaimCreationChainDto;
import ru.astondevs.mycare.util.ExceptionMessage;

/**
 * Первая часть цепочки процесса {@linkplain ClaimCreationChainPart}: проверка существования в БД
 * договора с запрашиваемым идентификатором
 *
 * @author Mikhail Snikhovskii
 */
@Service
@Order(1)
@Slf4j
@RequiredArgsConstructor
public class AgreementIdCheckingChainPart implements ClaimCreationChainPart {

    private final AutoAgreementRepository repository;

    /**
     * Обновляет <b>processDto</b>, добавляя в него найденный в БД по идентификатору страховой
     * договор
     *
     * @param processDto DTO для передачи данных по цепочке процессов
     * @return {@link AutoClaimCreationChainDto} DTO с обновленными данными для следующего процесса
     */
    @Override
    public AutoClaimCreationChainDto process(AutoClaimCreationChainDto processDto) {
        UUID agreementId = processDto.getRequestDto().autoAgreementId();

        AutoAgreement agreement = repository.findById(agreementId)
            .orElseThrow(() -> new AgreementNotFoundException(
                    MessageFormat.format(ExceptionMessage.AGREEMENT_NOT_FOUND_BY_ID, agreementId)
                )
            );

        processDto.setAgreement(agreement);

        return processDto;
    }
}
