package ru.astondevs.mycare.service.chain.claim.impl

import org.springframework.core.annotation.Order
import org.springframework.stereotype.Component
import org.springframework.stereotype.Service
import ru.astondevs.mycare.dto.insuranceclaim.InsuranceClaimCargoCreationRequest.ClaimDocumentRequest
import ru.astondevs.mycare.mapper.insuranceclaim.ClaimDocumentMapper
import ru.astondevs.mycare.model.entity.ClaimDocument
import ru.astondevs.mycare.repository.ClaimDocumentRepository
import ru.astondevs.mycare.service.chain.claim.RiskClaimCreationChainPart
import ru.astondevs.mycare.service.chain.claim.dto.RiskClaimCreationChainDto

/**
 * Третья часть цепочки процессов сохранение документов,
 * подтверждающих наступление страхового случая
 *
 * @author Artyom Karpuk
 */
@Component
@Order(3)
@Service
class RiskClaimDocumentChainPart(
    private var claimDocumentRepository: ClaimDocumentRepository,
    private var claimDocumentMapper: ClaimDocumentMapper
): RiskClaimCreationChainPart {

    /**
     * Обходит список документов, дополняя каждый из них ссылкой на заявление, и сохраняет его в БД
     *
     * @param processDto DTO для передачи данных по цепочке процессов
     * @return DTO с обновленными данными для следующего процесса
     */
    override fun process(processDto: RiskClaimCreationChainDto): RiskClaimCreationChainDto {
        val documentList = processDto.requestDto!!.documents!!
            .stream()
            .map { claimDocumentRequest: ClaimDocumentRequest -> claimDocumentMapper.toEntity(claimDocumentRequest) }
            .peek { claimDocument: ClaimDocument -> claimDocument.claim = processDto.claim!! }
            .toList()

        claimDocumentRepository.saveAll(documentList!!)
        processDto.claimDocuments = documentList
        return processDto
    }
}