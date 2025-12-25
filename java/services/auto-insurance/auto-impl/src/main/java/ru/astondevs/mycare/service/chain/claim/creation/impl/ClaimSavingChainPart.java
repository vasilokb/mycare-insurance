package ru.astondevs.mycare.service.chain.claim.creation.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Service;
import ru.astondevs.mycare.mapper.AutoInsuranceClaimMapper;
import ru.astondevs.mycare.model.entity.AutoInsuranceClaim;
import ru.astondevs.mycare.repository.AutoInsuranceClaimRepository;
import ru.astondevs.mycare.service.chain.claim.creation.ClaimCreationChainPart;
import ru.astondevs.mycare.service.chain.claim.creation.dto.AutoClaimCreationChainDto;

/**
 * Вторая часть цепочки процессов {@linkplain ClaimCreationChainPart}: сохранение заявления на
 * получение страховой выплаты в БД
 *
 * @author Mikhail Snikhovskii
 */
@Service
@Order(2)
@Slf4j
@RequiredArgsConstructor
public class ClaimSavingChainPart implements ClaimCreationChainPart {

    private final AutoInsuranceClaimRepository repository;
    private final AutoInsuranceClaimMapper mapper;

    /**
     * Обновляет <b>processDto</b>, добавляя в него сохраненное в БД заявление на получение
     * страховой выплаты
     *
     * @param processDto DTO для передачи данных по цепочке процессов
     * @return {@link AutoClaimCreationChainDto} DTO с обновленными данными для следующего процесса
     */
    @Override
    public AutoClaimCreationChainDto process(AutoClaimCreationChainDto processDto) {
        AutoInsuranceClaim claimToSave = mapper.toEntity(processDto.getRequestDto());
        claimToSave.setAutoAgreement(processDto.getAgreement());

        AutoInsuranceClaim savedClaim = repository.save(claimToSave);
        processDto.setClaim(savedClaim);

        return processDto;
    }
}
