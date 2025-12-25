package ru.astondevs.mycare.service.impl;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.astondevs.mycare.dto.ClaimDocumentDto;
import ru.astondevs.mycare.dto.InsuranceClaimDto;
import ru.astondevs.mycare.dto.request.ConsiderationOfTheInsuranceEventRequestDto;
import ru.astondevs.mycare.dto.request.InsuranceClaimRequest;
import ru.astondevs.mycare.dto.request.InsuranceClaimReviewRequestDto;
import ru.astondevs.mycare.dto.response.ClaimDetailsResponseDTO;
import ru.astondevs.mycare.dto.response.ConsiderationOfTheInsuranceEventResponseDto;
import ru.astondevs.mycare.dto.response.InsuranceClaimResponse;
import ru.astondevs.mycare.dto.response.InsuranceClaimReviewResponseDto;
import ru.astondevs.mycare.exception.badrequest.UncorrectedInsuranceStatusException;
import ru.astondevs.mycare.exception.badrequest.UncorrectedReasonForRejectionException;
import ru.astondevs.mycare.exception.notfound.ClaimNotFoundException;
import ru.astondevs.mycare.exception.notfound.PropertyInsuranceNotFoundException;
import ru.astondevs.mycare.mapper.ClaimDocumentMapper;
import ru.astondevs.mycare.mapper.InsuranceClaimMapper;
import ru.astondevs.mycare.model.entity.ClaimDocument;
import ru.astondevs.mycare.model.entity.InsuranceClaim;
import ru.astondevs.mycare.model.enums.InsuranceStatus;
import ru.astondevs.mycare.repository.ClaimDocumentRepository;
import ru.astondevs.mycare.repository.InsuranceClaimRepository;
import ru.astondevs.mycare.service.InsuranceClaimService;
import ru.astondevs.mycare.service.impl.chain.claims.InsuranceClaimCreateChainPart;
import ru.astondevs.mycare.service.impl.dto.InsuranceClaimCreateProcessDto;
import ru.astondevs.mycare.util.ConstantsUtil;

/**
 * Реализация сервиса для работы с {@linkplain InsuranceClaim}
 *
 * @author Pavel Zhykhar
 */
@Service
@RequiredArgsConstructor
public class InsuranceClaimServiceImpl implements InsuranceClaimService {

    private final List<InsuranceClaimCreateChainPart> claimCreateChainParts;
    private final InsuranceClaimRepository claimsRepository;
    private final InsuranceClaimMapper insuranceClaimMapper;
    private final ClaimDocumentRepository documentRepository;
    private final ClaimDocumentMapper claimDocumentMapper;


    @Override
    public InsuranceClaimDto create(InsuranceClaimRequest request) {
        InsuranceClaimCreateProcessDto dtoForCreateProcess = InsuranceClaimCreateProcessDto
            .builder()
            .insuranceClaim(buildInsuranceClaimDto(request))
            .claimDocument(buildClaimDocumentDto(request))
            .build();

        for (var chainPart : claimCreateChainParts) {
            dtoForCreateProcess = chainPart.process(dtoForCreateProcess);
        }
        return dtoForCreateProcess.getInsuranceClaim();
    }


    @Override
    public List<InsuranceClaimResponse> getClaimsByIndividualId(UUID individualId) {
        return claimsRepository.findClaimsByIndividualId(individualId).stream()
            .map(insuranceClaimMapper::toResponse)
            .collect(Collectors.toList());
    }

    public List<InsuranceClaimResponse> findByFilters(InsuranceStatus status,
        LocalDate dateFrom, LocalDate dateTo, Pageable pageable) {
        Page<InsuranceClaim> insuranceClaimPage = claimsRepository.findByFilters(status,
            dateFrom, dateTo, pageable);
        if (insuranceClaimPage.isEmpty()) {
            throw new PropertyInsuranceNotFoundException(
                ConstantsUtil.PROPERTY_INSURANCE_NOT_FOUND);
        }
        return insuranceClaimPage.map(insuranceClaimMapper::toResponse).getContent();
    }


    @Override
    public ClaimDetailsResponseDTO getClaimDetails(UUID claimId) {
        InsuranceClaim claim = claimsRepository.findById(claimId)
            .orElseThrow(() -> new ClaimNotFoundException(ConstantsUtil.CLAIM_NOT_FOUND));
        List<ClaimDocument> documents = documentRepository.findByInsuranceClaim(claim);
        return insuranceClaimMapper.toDetailsResponse(claim, documents);
    }

    @Override
    @Transactional
    public ConsiderationOfTheInsuranceEventResponseDto reviewClaim(UUID propertyAgreementId,
        UUID claimId, ConsiderationOfTheInsuranceEventRequestDto requestDto) {

        Optional<InsuranceClaim> existingClaim = claimsRepository.findById(claimId);

        if (existingClaim.isEmpty() || !existingClaim.get().getPropertyAgreement()
            .getPropertyAgreementId().equals(propertyAgreementId)) {
            throw new ClaimNotFoundException(ConstantsUtil.CLAIM_NOT_FOUND_FOR_AGREEMENT);
        }

        InsuranceClaim claim = existingClaim.get();

        InsuranceStatus insuranceStatus = getInsuranceStatus(requestDto);
        claim.setClaimStatus(insuranceStatus);
        updateClaimStatus(requestDto, insuranceStatus, claim);
        claimsRepository.save(claim);

        String reviewDate = LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME);

        return new ConsiderationOfTheInsuranceEventResponseDto(
            claim.getClaimStatus(),
            reviewDate,
            claim.getClaimId()
        );
    }

    private static InsuranceStatus getInsuranceStatus(
        ConsiderationOfTheInsuranceEventRequestDto requestDto) {
        InsuranceStatus insuranceStatus = InsuranceStatus.valueOf(
            String.valueOf(requestDto.claimStatus()));

        if (insuranceStatus != InsuranceStatus.REJECTED
            && insuranceStatus != InsuranceStatus.APPROVED) {
            throw new UncorrectedInsuranceStatusException(
                ConstantsUtil.UNCORRECTED_INSURANCE_STATUS);
        }
        return insuranceStatus;
    }

    private static void updateClaimStatus(ConsiderationOfTheInsuranceEventRequestDto requestDto,
        InsuranceStatus insuranceStatus, InsuranceClaim claim) {
        if (insuranceStatus == InsuranceStatus.REJECTED) {
            if (requestDto.reasonForRejection() == null || requestDto.reasonForRejection()
                .isBlank()) {
                throw new UncorrectedReasonForRejectionException(ConstantsUtil.UNCORRECTED_REASON);
            }
            claim.setReasonForRejection(requestDto.reasonForRejection());
        } else {
            claim.setReasonForRejection(null);
        }
    }

    private InsuranceClaimDto buildInsuranceClaimDto(InsuranceClaimRequest request) {
        return InsuranceClaimDto.builder()
            .propertyAgreementId(request.getPropertyAgreementId())
            .claimAmount(request.getClaimAmount())
            .descriptionOfDamage(request.getDescriptionOfDamage())
            .dateOfIncident(request.getDateOfIncident())
            .build();
    }

    private ClaimDocumentDto buildClaimDocumentDto(InsuranceClaimRequest request) {
        return ClaimDocumentDto.builder()
            .documentType(request.getDocuments().getDocumentType())
            .documentName(request.getDocuments().getDocumentName())
            .documentUrl(request.getDocuments().getDocumentUrl())
            .build();
    }

    @Transactional
    public InsuranceClaimReviewResponseDto reviewInsuranceClaim(UUID propertyAgreementId,
        UUID claimId, InsuranceClaimReviewRequestDto insuranceClaimReviewRequestDto) {
        claimsRepository.findById(claimId).orElseThrow(()
            -> new ClaimNotFoundException(ConstantsUtil.CLAIM_NOT_FOUND));

        InsuranceClaim claim = claimsRepository.save(
            insuranceClaimMapper.mapToEntity(
                propertyAgreementId, claimId, insuranceClaimReviewRequestDto));

        documentRepository.saveAll(claimDocumentMapper.toEntity(
            insuranceClaimReviewRequestDto.getDocuments(), claimId));

        return insuranceClaimMapper.mapToClaimReviewDto(claim);
    }
}
