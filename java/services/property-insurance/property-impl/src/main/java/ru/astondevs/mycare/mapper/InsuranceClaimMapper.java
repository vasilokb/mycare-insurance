package ru.astondevs.mycare.mapper;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import ru.astondevs.mycare.dto.AddressDto;
import ru.astondevs.mycare.dto.InsuranceClaimDto;
import ru.astondevs.mycare.dto.request.InsuranceClaimReviewRequestDto;
import ru.astondevs.mycare.dto.response.ClaimDetailsResponseDTO;
import ru.astondevs.mycare.dto.response.DocumentResponse;
import ru.astondevs.mycare.dto.response.InsuranceClaimResponse;
import ru.astondevs.mycare.dto.response.InsuranceClaimReviewResponseDto;
import ru.astondevs.mycare.model.entity.Address;
import ru.astondevs.mycare.model.entity.Agreement;
import ru.astondevs.mycare.model.entity.ClaimDocument;
import ru.astondevs.mycare.model.entity.InsuranceClaim;
import ru.astondevs.mycare.util.DateUtils;

/**
 * Маппер для преобразования {@linkplain InsuranceClaim} и {@linkplain InsuranceClaimDto}
 *
 * @author Pavel Zhykhar
 */
@Mapper(componentModel = "spring", imports = {LocalDate.class, DateUtils.class})
public interface InsuranceClaimMapper {

    @Mapping(target = "claimStatus", constant = "PENDING")
    @Mapping(target = "dateOfClaim", ignore = true)
    @Mapping(target = "propertyAgreement", source = "propertyAgreementId")
    InsuranceClaim mapToEntity(InsuranceClaimDto insuranceClaimDto);

    @Mapping(target = "propertyAgreementId", source = "propertyAgreement.propertyAgreementId")
    InsuranceClaimDto mapToDto(InsuranceClaim insuranceClaims);

    /**
     * Преобразует InsuranceClaim и связанный с заявлением Address в InsuranceClaimResponse
     *
     * @param claim заявление на страховую выплату
     * @return ответ для getClaimsByIndividualId - PrSr 5
     */
    @Mapping(target = "propertyAgreementId", source = "propertyAgreement.propertyAgreementId")
    @Mapping(source = "propertyAgreement.propertyInsuranceId.address", target = "address")
    InsuranceClaimResponse toResponse(InsuranceClaim claim);

    @Mapping(target = "propertyAgreementId", source = "claim.propertyAgreement.propertyAgreementId")
    ClaimDetailsResponseDTO toDetailsResponse(InsuranceClaim claim, List<ClaimDocument> documents);

    AddressDto toAddressDTO(Address address);

    DocumentResponse toDocumentResponse(ClaimDocument document);

    default InsuranceClaim mapToEntityWithDefaults(InsuranceClaimDto dto) {
        InsuranceClaim claim = mapToEntity(dto);
        claim.setDateOfClaim(LocalDateTime.now());
        return claim;
    }

    /**
     * Метод для преобразования UUID в Agreement
     */
    default Agreement mapAgreementFromId(UUID propertyAgreementId) {
        if (propertyAgreementId == null) {
            return null;
        }
        Agreement agreement = new Agreement();
        agreement.setPropertyAgreementId(propertyAgreementId);
        return agreement;
    }

    @Mapping(
        expression = "java(DateUtils.parseDate(insuranceClaimReviewRequestDto.getDateOfIncident()))",
        target = "dateOfIncident")
    @Mapping(
        expression = "java(DateUtils.parseDateTime(insuranceClaimReviewRequestDto.getDateOfClaim()))",
        target = "dateOfClaim")
    @Mapping(source = "propertyAgreementId", target = "propertyAgreement.propertyAgreementId")
    InsuranceClaim mapToEntity(
        UUID propertyAgreementId,
        UUID claimId,
        InsuranceClaimReviewRequestDto insuranceClaimReviewRequestDto);

    @Mapping(expression = "java(LocalDate.now())", target = "reviewDate")
    InsuranceClaimReviewResponseDto mapToClaimReviewDto(InsuranceClaim insuranceClaim);
}

