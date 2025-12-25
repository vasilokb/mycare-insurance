package ru.astondevs.mycare.util;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.function.BiFunction;
import ru.astondevs.mycare.dto.request.ClaimDocumentRequest;
import ru.astondevs.mycare.dto.request.ConsiderationOfTheInsuranceEventRequestDto;
import ru.astondevs.mycare.dto.request.InsuranceClaimReviewRequestDto;
import ru.astondevs.mycare.dto.response.InsuranceClaimReviewResponseDto;
import ru.astondevs.mycare.model.entity.Agreement;
import ru.astondevs.mycare.model.entity.ClaimDocument;
import ru.astondevs.mycare.model.entity.InsuranceClaim;
import ru.astondevs.mycare.model.enums.ClaimStatus;
import ru.astondevs.mycare.model.enums.DocumentType;
import ru.astondevs.mycare.model.enums.InsuranceStatus;

public class InsuranceClaimUtil {

    public static final UUID DEFAULT_CLAIM_ID = UUID.randomUUID();
    public static final UUID DEFAULT_PROPERTY_AGREEMENT_ID = UUID.randomUUID();
    public static final LocalDate NOW = LocalDate.now();

    public static InsuranceClaimReviewRequestDto getInsuranceClaimReviewRequestDto() {
        return new InsuranceClaimReviewRequestDto(
            new BigDecimal("42"),
            "nasty things happened",
            "01-01-2001",
            "01-01-2001T00:00:00.000",
            ClaimStatus.APPROVED,
            getDocumentRequestList()
        );
    }

    public static InsuranceClaimReviewResponseDto getInsuranceClaimReviewResponseDto() {
        return new InsuranceClaimReviewResponseDto(DEFAULT_CLAIM_ID, NOW);
    }

    public static InsuranceClaim getInsuranceClaim() {
        Agreement agreement = new Agreement();

        return new InsuranceClaim(
            DEFAULT_CLAIM_ID,
            agreement,
            new BigDecimal("42"),
            "nasty, nasty things",
            LocalDate.now(),
            LocalDateTime.now(),
            InsuranceStatus.APPROVED,
            "none"
        );
    }

    public static ClaimDocument createClaimDocument() {
        InsuranceClaim insuranceClaim = new InsuranceClaim();
        insuranceClaim.setClaimId(DEFAULT_CLAIM_ID);

        return new ClaimDocument(UUID.randomUUID(), insuranceClaim, DocumentType.PHOTOGRAPH,
            "gg", "https://gg.gg", LocalDateTime.now());
    }

    public static List<ClaimDocumentRequest> getDocumentRequestList() {
        return List.of(new ClaimDocumentRequest(DocumentType.OTHER, "foo", "bar"),
            new ClaimDocumentRequest(DocumentType.PHOTOGRAPH, "foo", "bar"));
    }

    public static BiFunction<InsuranceStatus, String,
        ConsiderationOfTheInsuranceEventRequestDto> requestDtoFactory =
        (status, rejectionReason) ->
            new ConsiderationOfTheInsuranceEventRequestDto(
                UUID.randomUUID(),
                UUID.randomUUID(),
                BigDecimal.valueOf(150000),
                "Повреждение крыши из-за града",
                LocalDate.of(2024, 7, 15),
                status,
                rejectionReason,
                DocumentType.PHOTOGRAPH,
                "https://example.com/documents/inspection_report.pdf",
                "photo1.jpg"
            );
}