package ru.astondevs.mycare.util

import ru.astondevs.mycare.dto.request.ClaimDocumentRequest
import ru.astondevs.mycare.dto.request.ConsiderationOfTheInsuranceEventRequestDto
import ru.astondevs.mycare.dto.request.InsuranceClaimReviewRequestDto
import ru.astondevs.mycare.dto.response.InsuranceClaimReviewResponseDto
import ru.astondevs.mycare.model.entity.Agreement
import ru.astondevs.mycare.model.entity.ClaimDocument
import ru.astondevs.mycare.model.entity.InsuranceClaim
import ru.astondevs.mycare.model.enums.ClaimStatus
import ru.astondevs.mycare.model.enums.DocumentType
import ru.astondevs.mycare.model.enums.InsuranceStatus
import java.math.BigDecimal
import java.time.LocalDate
import java.time.LocalDateTime
import java.util.*
import java.util.function.BiFunction

object InsuranceClaimUtil {
    val DEFAULT_CLAIM_ID: UUID = UUID.randomUUID()
    val DEFAULT_PROPERTY_AGREEMENT_ID: UUID = UUID.randomUUID()
    val NOW: LocalDate = LocalDate.now()

    val insuranceClaimReviewRequestDto: InsuranceClaimReviewRequestDto
        get() = InsuranceClaimReviewRequestDto(
            BigDecimal("42"),
            "nasty things happened",
            "01-01-2001",
            "01-01-2001T00:00:00.000",
            ClaimStatus.APPROVED,
            documentRequestList
        )

    val insuranceClaimReviewResponseDto: InsuranceClaimReviewResponseDto
        get() = InsuranceClaimReviewResponseDto(
            DEFAULT_CLAIM_ID,
            NOW
        )

    val insuranceClaim: InsuranceClaim
        get() {
            val agreement =
                Agreement()

            return InsuranceClaim(
                DEFAULT_CLAIM_ID,
                agreement,
                BigDecimal("42"),
                "nasty, nasty things",
                LocalDate.now(),
                LocalDateTime.now(),
                InsuranceStatus.APPROVED,
                "none"
            )
        }

    fun createClaimDocument(): ClaimDocument {
        val insuranceClaim = InsuranceClaim()
        insuranceClaim.claimId = DEFAULT_CLAIM_ID

        return ClaimDocument(
            UUID.randomUUID(), insuranceClaim, DocumentType.PHOTOGRAPH,
            "gg", "https://gg.gg", LocalDateTime.now()
        )
    }

    val documentRequestList: List<ClaimDocumentRequest>
        get() = listOf(
            ClaimDocumentRequest(
                DocumentType.OTHER,
                "foo",
                "bar"
            ),
            ClaimDocumentRequest(
                DocumentType.PHOTOGRAPH,
                "foo",
                "bar"
            )
        )

    var requestDtoFactory: BiFunction<InsuranceStatus?, String?, ConsiderationOfTheInsuranceEventRequestDto?> =
        BiFunction { status: InsuranceStatus?, rejectionReason: String? ->
            ConsiderationOfTheInsuranceEventRequestDto(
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
            )
        }
}