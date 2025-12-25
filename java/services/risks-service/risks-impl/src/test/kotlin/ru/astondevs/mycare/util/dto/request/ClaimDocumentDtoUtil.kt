package ru.astondevs.mycare.util.dto.request

import ru.astondevs.mycare.dto.shared.ClaimDocumentDto
import ru.astondevs.mycare.model.enums.DocumentType

class ClaimDocumentDtoUtil private constructor() {
    companion object{
        fun getClaimDocumentDto(): ClaimDocumentDto = ClaimDocumentDto(
            DocumentType.PHOTOGRAPH,
            "damage_photo.jpg",
            "https://example.com/documents/damage_photo.jpg",
        )

        fun getClaimDocumentDtoList(): List<ClaimDocumentDto> = listOf(
            getClaimDocumentDto(),
            getClaimDocumentDto(),
        )
    }
}