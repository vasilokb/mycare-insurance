package ru.astondevs.mycare.mapper.insuranceclaim

import org.mapstruct.Mapper
import ru.astondevs.mycare.dto.shared.ClaimDocumentDto
import ru.astondevs.mycare.model.entity.ClaimDocument
import ru.astondevs.mycare.model.entity.RiskInsuranceClaim

/**
 * Дополнительный маппер для преобразования [ClaimDocument]
 * нужен потому что, что интерпретатор Kotlin не в может в default-методы
 *
 * @author Valerii Remizov
 */
@Mapper(componentModel = "spring")
abstract class ClaimDocumentMapperAbs{
    abstract fun toEntity(claimDocumentDto: ClaimDocumentDto) : ClaimDocument

    abstract fun toEntity(claimDocumentDtoList: List<ClaimDocumentDto>) : List<ClaimDocument>

    fun toEntity(claimDocumentDtoList: List<ClaimDocumentDto>, insuranceClaim: RiskInsuranceClaim)
            : List<ClaimDocument> {
            val result = toEntity(claimDocumentDtoList)

            result.forEach {
                it.claim = insuranceClaim
            }
        return result
    }
}