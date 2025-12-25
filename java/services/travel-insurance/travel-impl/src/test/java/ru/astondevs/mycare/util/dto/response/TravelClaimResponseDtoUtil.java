package ru.astondevs.mycare.util.dto.response;

import lombok.experimental.UtilityClass;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import ru.astondevs.mycare.dto.TravelClaimDocumentDto;
import ru.astondevs.mycare.dto.response.TravelClaimResponseDto;
import ru.astondevs.mycare.model.enums.DocumentType;
import ru.astondevs.mycare.model.enums.InsuranceStatus;
import ru.astondevs.mycare.model.enums.InsuranceType;
import ru.astondevs.mycare.model.enums.PaymentStatus;

@UtilityClass
public class TravelClaimResponseDtoUtil {

    public TravelClaimResponseDto getBasicDto() {
        return new TravelClaimResponseDto(
            UUID.randomUUID(),
            new BigDecimal("1000.00"),
            "Разбитый ноутбук",
            LocalDate.of(2024, 1, 15),
            LocalDateTime.of(2024, 1, 20, 14, 30),
            InsuranceStatus.PENDING,
            null,
            UUID.randomUUID(),
            UUID.randomUUID(),
            LocalDate.of(2023, 12, 1),
            true,
            PaymentStatus.PAID,
            "AGREEMENT-123",
            InsuranceType.BASIC,
            Collections.emptyList()
        );
    }

    public TravelClaimResponseDto getDtoWithDocument() {
        return new TravelClaimResponseDto(
            UUID.randomUUID(),
            new BigDecimal("1000.00"),
            "Разбитый ноутбук",
            LocalDate.of(2024, 1, 15),
            LocalDateTime.of(2024, 1, 20, 14, 30),
            InsuranceStatus.PENDING,
            null,
            UUID.randomUUID(),
            UUID.randomUUID(),
            LocalDate.of(2023, 12, 1),
            true,
            PaymentStatus.PAID,
            "AGREEMENT-123",
            InsuranceType.BASIC,
            List.of(
                new TravelClaimDocumentDto(
                    UUID.randomUUID(),
                    DocumentType.INSPECTION_REPORT,
                    "https://example.com/doc2.jpg",
                    LocalDateTime.now(),
                    "photo564.jpg"
                )
            )
        );
    }

    public TravelClaimResponseDto getRejectedDto() {
        return new TravelClaimResponseDto(
            UUID.randomUUID(),
            new BigDecimal("8564.00"),
            "растяжение",
            LocalDate.of(2025, 4, 12),
            LocalDateTime.of(2023, 5, 2, 14, 35),
            InsuranceStatus.REJECTED,
            "не страховой случай",
            UUID.randomUUID(),
            UUID.randomUUID(),
            LocalDate.of(2022, 11, 14),
            true,
            PaymentStatus.PAID,
            "568- СОГЛАШЕНИЕ",
            InsuranceType.BASIC,
            List.of(
                new TravelClaimDocumentDto(
                    UUID.randomUUID(),
                    DocumentType.PHOTOGRAPH,
                    "https://example.com/doc1.jpg",
                    LocalDateTime.now(),
                    "photo.jpg"
                )
            )
        );
    }
}
