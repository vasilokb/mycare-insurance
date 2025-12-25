package ru.astondevs.mycare.util.dto.request

import ru.astondevs.mycare.dto.insuranceclaim.InsuranceClaimCargoCreationRequest
import ru.astondevs.mycare.model.enums.DocumentType
import ru.astondevs.mycare.util.ConstantUtil
import java.math.BigDecimal
import java.time.LocalDate

class ClaimCargoCreationRequestDtoUtil private constructor() {
    companion object {
        fun getInsuranceClaimCargoCreationRequestDto(): InsuranceClaimCargoCreationRequest =
            InsuranceClaimCargoCreationRequest(
                ConstantUtil.AGREEMENT_ID,
                BigDecimal(1234214),
                "Порча груза в результате наводнения в регионе и т д.",
                LocalDate.now().minusDays(5),
                listOf(
                    InsuranceClaimCargoCreationRequest.ClaimDocumentRequest(
                        DocumentType.PHOTOGRAPH,
                        "damage_photo.jpg",
                        "https://example.com/documents/damage_photo.jpg"
                    )
                )
            )
    }
}