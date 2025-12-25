package ru.astondevs.mycare.service.impl.chain.claims.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import ru.astondevs.mycare.mapper.ClaimDocumentMapper;
import ru.astondevs.mycare.mapper.InsuranceClaimMapper;
import ru.astondevs.mycare.model.entity.ClaimDocument;
import ru.astondevs.mycare.repository.ClaimDocumentRepository;
import ru.astondevs.mycare.service.impl.chain.claims.InsuranceClaimCreateChainPart;
import ru.astondevs.mycare.service.impl.dto.InsuranceClaimCreateProcessDto;

/**
 * Вторая часть {@linkplain InsuranceClaimCreateChainPart} процессов
 *
 * @author Pavel Zhykhar
 */
@Order(2)
@Slf4j
@Component
@RequiredArgsConstructor
public class MapAndSaveClaimDocumentChainPart implements InsuranceClaimCreateChainPart {

    private final ClaimDocumentRepository claimDocumentRepository;

    private final ClaimDocumentMapper claimDocumentMapper;

    private final InsuranceClaimMapper insuranceClaimMapper;

    /**
     * Преобразует и сохраняет документ, используя предоставленные данные
     *
     * @param previousData Объект {@link InsuranceClaimCreateProcessDto}, содержащий данные предыдущих этапов процесса
     * @return {@link InsuranceClaimCreateProcessDto} с теми же данными, что и {@code previousData}, после сохранения документа
     */
    @Override
    public InsuranceClaimCreateProcessDto process(InsuranceClaimCreateProcessDto previousData) {
        ClaimDocument claimDocument = claimDocumentMapper.mapToEntity(previousData.getClaimDocument());

        claimDocument.setInsuranceClaim(insuranceClaimMapper.mapToEntityWithDefaults(previousData.getInsuranceClaim()));

        claimDocumentRepository.save(claimDocument);

        return previousData;
    }
}
