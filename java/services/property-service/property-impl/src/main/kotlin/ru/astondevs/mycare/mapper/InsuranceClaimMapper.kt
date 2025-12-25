package ru.astondevs.mycare.mapper

import org.mapstruct.Mapper
import org.mapstruct.Mapping
import ru.astondevs.mycare.dto.AddressDto
import ru.astondevs.mycare.dto.InsuranceClaimDto
import ru.astondevs.mycare.dto.request.InsuranceClaimReviewRequestDto
import ru.astondevs.mycare.dto.response.ClaimDetailsResponseDTO
import ru.astondevs.mycare.dto.response.DocumentResponse
import ru.astondevs.mycare.dto.response.InsuranceClaimResponse
import ru.astondevs.mycare.dto.response.InsuranceClaimReviewResponseDto
import ru.astondevs.mycare.model.entity.Address
import ru.astondevs.mycare.model.entity.Agreement
import ru.astondevs.mycare.model.entity.ClaimDocument
import ru.astondevs.mycare.model.entity.InsuranceClaim
import ru.astondevs.mycare.util.DateUtils
import java.time.LocalDate
import java.time.LocalDateTime
import java.util.*

/**
 * Маппер для преобразования [InsuranceClaim] и [InsuranceClaimDto]
 *
 * @author Pavel Zhykhar
 */
@Mapper(componentModel = "spring", imports = [DateUtils::class, LocalDate::class, LocalDateTime::class])
abstract class InsuranceClaimMapper {
    @Mapping(target = "claimStatus", constant = "PENDING")
    @Mapping(target = "dateOfClaim", ignore = true)
    @Mapping(target = "propertyAgreement", source = "propertyAgreementId")
    abstract fun mapToEntity(insuranceClaimDto: InsuranceClaimDto): InsuranceClaim

    @Mapping(target = "propertyAgreementId", source = "propertyAgreement.propertyAgreementId")
    abstract fun mapToDto(insuranceClaims: InsuranceClaim): InsuranceClaimDto

    /**
     * Преобразует InsuranceClaim и связанный с заявлением Address в InsuranceClaimResponse
     *
     * @param claim заявление на страховую выплату
     * @return ответ для getClaimsByIndividualId - PrSr 5
     */
    @Mapping(target = "propertyAgreementId", source = "propertyAgreement.propertyAgreementId")
    @Mapping(source = "propertyAgreement.propertyInsuranceId.address", target = "address")
    abstract fun toResponse(claim: InsuranceClaim): InsuranceClaimResponse

    @Mapping(target = "propertyAgreementId", source = "claim.propertyAgreement.propertyAgreementId")
    abstract fun toDetailsResponse(
        claim: InsuranceClaim,
        documents: List<ClaimDocument>
    ): ClaimDetailsResponseDTO

    abstract fun toAddressDTO(address: Address): AddressDto

    abstract fun toDocumentResponse(document: ClaimDocument): DocumentResponse

    fun mapToEntityWithDefaults(dto: InsuranceClaimDto): InsuranceClaim {
        val claim = mapToEntity(dto)
        claim.dateOfClaim = LocalDateTime.now()
        return claim
    }

    /**
     * Метод для преобразования UUID в Agreement
     */
    fun mapAgreementFromId(propertyAgreementId: UUID?): Agreement? {
        if (propertyAgreementId == null) {
            return null
        }
        val agreement = Agreement()
        agreement.propertyAgreementId = propertyAgreementId
        return agreement
    }

    @Mapping(
        target = "dateOfIncident",
        expression = "java(DateUtils.INSTANCE.parseDate(insuranceClaimReviewRequestDto.getDateOfIncident()))"
    )
    @Mapping(
        target = "dateOfClaim",
        expression = "java(DateUtils.INSTANCE.parseDateTime(insuranceClaimReviewRequestDto.getDateOfClaim()))"
    )
    @Mapping(source = "propertyAgreementId", target = "propertyAgreement.propertyAgreementId")
    abstract fun mapToEntity(
        propertyAgreementId: UUID,
        claimId: UUID,
        insuranceClaimReviewRequestDto: InsuranceClaimReviewRequestDto
    ): InsuranceClaim

    @Mapping(expression = "java(LocalDate.now())", target = "reviewDate")
    abstract fun mapToClaimReviewDto(insuranceClaim: InsuranceClaim): InsuranceClaimReviewResponseDto
}

