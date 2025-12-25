package ru.astondevs.mycare.service.impl.chain.claims.impl

import org.springframework.core.annotation.Order
import org.springframework.stereotype.Component
import ru.astondevs.mycare.mapper.ClaimDocumentMapper
import ru.astondevs.mycare.mapper.InsuranceClaimMapper
import ru.astondevs.mycare.repository.ClaimDocumentRepository
import ru.astondevs.mycare.service.impl.chain.claims.InsuranceClaimCreateChainPart
import ru.astondevs.mycare.service.impl.dto.InsuranceClaimCreateProcessDto

/**
 * Вторая часть [InsuranceClaimCreateChainPart] процессов
 *
 * @author Pavel Zhykhar
 */
@Order(2)
@Component
class MapAndSaveClaimDocumentChainPart(
    private val claimDocumentRepository: ClaimDocumentRepository,
    private val claimDocumentMapper: ClaimDocumentMapper,
    private val insuranceClaimMapper: InsuranceClaimMapper
) : InsuranceClaimCreateChainPart {

    /**
     * Преобразует и сохраняет документ, используя предоставленные данные
     *
     * @param previousData Объект [InsuranceClaimCreateProcessDto], содержащий данные предыдущих этапов процесса
     * @return [InsuranceClaimCreateProcessDto] с теми же данными, что и `previousData`, после сохранения документа
     */
    override fun process(previousData: InsuranceClaimCreateProcessDto): InsuranceClaimCreateProcessDto {
        val claimDocument = claimDocumentMapper.mapToEntity(previousData.claimDocument!!)

        claimDocument.insuranceClaim =
            insuranceClaimMapper.mapToEntityWithDefaults(previousData.insuranceClaim!!)

        claimDocumentRepository.save(claimDocument)

        return previousData
    }
}
