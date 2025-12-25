package ru.astondevs.mycare.util.model

import ru.astondevs.mycare.model.entity.ClaimDocument
import ru.astondevs.mycare.model.enums.DocumentType
import ru.astondevs.mycare.util.ConstantUtil
import java.time.LocalDateTime

class ClaimDocumentUtil {
    companion object{
        fun getClaimDocument(): ClaimDocument = ClaimDocument(
            ConstantUtil.DOCUMENT_ID,
            RiskInsuranceClaimUtil.getInsuranceClaim(),
            DocumentType.PHOTOGRAPH,
            "damage_photo.jpg",
            "https://example.com/documents/damage_photo.jpg",
            LocalDateTime.now()
        )

        fun getClamDocumentList(): List<ClaimDocument>{
            val claimDocument1 = getClaimDocument()
            val claimDocument2 = getClaimDocument()

            claimDocument2.documentId = ConstantUtil.DOCUMENT_ID_2

            return listOf(claimDocument1, claimDocument2)
        }

    }
}