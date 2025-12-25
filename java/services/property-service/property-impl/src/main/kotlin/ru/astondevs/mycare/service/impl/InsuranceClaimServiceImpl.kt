package ru.astondevs.mycare.service.impl

import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import ru.astondevs.mycare.dto.ClaimDocumentDto
import ru.astondevs.mycare.dto.InsuranceClaimDto
import ru.astondevs.mycare.dto.request.ConsiderationOfTheInsuranceEventRequestDto
import ru.astondevs.mycare.dto.request.InsuranceClaimRequest
import ru.astondevs.mycare.dto.request.InsuranceClaimReviewRequestDto
import ru.astondevs.mycare.dto.response.ClaimDetailsResponseDTO
import ru.astondevs.mycare.dto.response.ConsiderationOfTheInsuranceEventResponseDto
import ru.astondevs.mycare.dto.response.InsuranceClaimResponse
import ru.astondevs.mycare.dto.response.InsuranceClaimReviewResponseDto
import ru.astondevs.mycare.mapper.ClaimDocumentMapper
import ru.astondevs.mycare.mapper.InsuranceClaimMapper
import ru.astondevs.mycare.model.entity.InsuranceClaim
import ru.astondevs.mycare.model.enums.InsuranceStatus
import ru.astondevs.mycare.repository.ClaimDocumentRepository
import ru.astondevs.mycare.repository.InsuranceClaimRepository
import ru.astondevs.mycare.service.InsuranceClaimService
import ru.astondevs.mycare.service.impl.chain.claims.InsuranceClaimCreateChainPart
import ru.astondevs.mycare.service.impl.dto.InsuranceClaimCreateProcessDto
import ru.astondevs.mycare.starterexceptionhandler.exception.NotFoundException
import ru.astondevs.mycare.util.constants.TextConstants
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.util.*
import java.util.stream.Collectors

/**
 * Реализация сервиса для работы с [InsuranceClaim]
 *
 * @author Pavel Zhykhar
 */
@Service
class InsuranceClaimServiceImpl(
    private val claimsRepository: InsuranceClaimRepository,
    private val insuranceClaimMapper: InsuranceClaimMapper,
    private val documentRepository: ClaimDocumentRepository,
    private val claimDocumentMapper: ClaimDocumentMapper,
    private var claimCreateChainParts: List<InsuranceClaimCreateChainPart>
) : InsuranceClaimService {

    override fun create(request: InsuranceClaimRequest): InsuranceClaimDto {
        var dtoForCreateProcess = InsuranceClaimCreateProcessDto(
            insuranceClaim = buildInsuranceClaimDto(request),
            claimDocument = buildClaimDocumentDto(request),
        )

        for (chainPart in claimCreateChainParts) {
            dtoForCreateProcess = chainPart.process(dtoForCreateProcess)
        }
        return dtoForCreateProcess.insuranceClaim!!
    }


    override fun getClaimsByIndividualId(individualId: UUID): List<InsuranceClaimResponse> {
        return claimsRepository.findClaimsByIndividualId(individualId).stream()
            .map<InsuranceClaimResponse> { claim: InsuranceClaim ->
                insuranceClaimMapper.toResponse(
                    claim
                )
            }
            .collect(Collectors.toList())
    }


    override fun getClaimDetails(claimId: UUID): ClaimDetailsResponseDTO {
        val claim: InsuranceClaim = claimsRepository.findById(claimId)
            .orElseThrow { NotFoundException("Claim not found") }
        val documents = documentRepository.findByInsuranceClaim(claim)
        return insuranceClaimMapper.toDetailsResponse(claim, documents)
    }

    @Transactional
    override fun reviewClaim(
        propertyAgreementId: UUID,
        claimId: UUID, requestDto: ConsiderationOfTheInsuranceEventRequestDto
    ): ConsiderationOfTheInsuranceEventResponseDto {
        val existingClaim: Optional<InsuranceClaim> = claimsRepository.findById(claimId)

        if (existingClaim.isEmpty || existingClaim.get().propertyAgreement!!
                .propertyAgreementId != propertyAgreementId
        ) {
            throw NotFoundException(
                TextConstants.THE_APPLICATION_WAS_NOT_FOUND_OR_DOES_NOT_BELONG_TO_THIS_AGREEMENT.description
            )
        }

        val claim: InsuranceClaim = existingClaim.get()

        val insuranceStatus: InsuranceStatus = getInsuranceStatus(requestDto)
        claim.claimStatus = insuranceStatus
        updateClaimStatus(requestDto, insuranceStatus, claim)
        claimsRepository.save<InsuranceClaim>(claim)

        val reviewDate = LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME)

        return ConsiderationOfTheInsuranceEventResponseDto(
            claim.claimStatus,
            reviewDate,
            claim.claimId
        )
    }

    private fun buildInsuranceClaimDto(request: InsuranceClaimRequest): InsuranceClaimDto {
        return InsuranceClaimDto().apply {
            propertyAgreementId = request.propertyAgreementId
            claimAmount = request.claimAmount
            descriptionOfDamage = request.descriptionOfDamage
            dateOfIncident = request.dateOfIncident
        }
    }

    private fun buildClaimDocumentDto(request: InsuranceClaimRequest): ClaimDocumentDto {
        return ClaimDocumentDto().apply {
            documentType = request.documents!!.documentType
            documentName = request.documents!!.documentName
            documentUrl = request.documents!!.documentUrl
        }
    }

    @Transactional
    override fun reviewInsuranceClaim(
        propertyAgreementId: UUID,
        claimId: UUID, insuranceClaimReviewRequestDto: InsuranceClaimReviewRequestDto
    ): InsuranceClaimReviewResponseDto {
        claimsRepository.findById(claimId).orElseThrow {
            NotFoundException(
                TextConstants.CLAIM_NOT_FOUND.description
            )
        }

        val claim: InsuranceClaim = claimsRepository.save(
            insuranceClaimMapper.mapToEntity(
                propertyAgreementId, claimId, insuranceClaimReviewRequestDto
            )
        )

        documentRepository.saveAll(
            claimDocumentMapper.toEntity(
                insuranceClaimReviewRequestDto.documents, claimId
            )
        )

        return insuranceClaimMapper.mapToClaimReviewDto(claim)
    }

    companion object {
        private fun getInsuranceStatus(
            requestDto: ConsiderationOfTheInsuranceEventRequestDto
        ): InsuranceStatus {
            val insuranceStatus = InsuranceStatus.valueOf(
                requestDto.claimStatus.toString()
            )

            require(
                !(insuranceStatus != InsuranceStatus.REJECTED
                        && insuranceStatus != InsuranceStatus.APPROVED)
            ) { "Допустимые статусы: REJECTED или APPROVED." }
            return insuranceStatus
        }

        private fun updateClaimStatus(
            requestDto: ConsiderationOfTheInsuranceEventRequestDto,
            insuranceStatus: InsuranceStatus, claim: InsuranceClaim
        ) {
            if (insuranceStatus == InsuranceStatus.REJECTED) {
                require(
                    !(requestDto.reasonForRejection == null || requestDto.reasonForRejection
                        .isBlank())
                ) { "Необходимо указать причину отказа." }
                claim.reasonForRejection = requestDto.reasonForRejection
            } else {
                claim.reasonForRejection = null
            }
        }
    }
}
