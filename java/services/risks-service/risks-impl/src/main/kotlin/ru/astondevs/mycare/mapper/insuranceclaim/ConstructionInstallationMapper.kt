package ru.astondevs.mycare.mapper.insuranceclaim

import org.mapstruct.AfterMapping
import org.mapstruct.Mapper
import org.mapstruct.Mapping
import org.mapstruct.MappingTarget
import ru.astondevs.mycare.dto.insurance.ConstructionInstallationRequestDto
import ru.astondevs.mycare.dto.insuranceclaim.ConstructionInstallationRequest
import ru.astondevs.mycare.dto.insuranceclaim.ConstructionInstallationResponse
import ru.astondevs.mycare.dto.shared.ClaimDocumentDto
import ru.astondevs.mycare.model.entity.ClaimDocument
import ru.astondevs.mycare.model.entity.RiskInsuranceClaim
import ru.astondevs.mycare.model.enums.ClaimStatusType
import ru.astondevs.mycare.util.constants.MessageConst
import java.time.LocalDateTime

/**
 * Маппер для преобразования для отправки заявления на получение страховой выплаты по страхованию
 * строительно-монтажных работ
 *
 * @author Valerii Remizov
 */
@Mapper(imports = [LocalDateTime::class,
    ClaimStatusType::class,
    MessageConst::class], componentModel = "spring")
abstract class ConstructionInstallationMapper {
    /**
     * Преобразует заброс для отправки заявления [ConstructionInstallationRequestDto] в сущность для
     * сохранения в БД [RiskInsuranceClaim]
     *
     * @param constructionInstallationRequest DTO запроса
     * @return сущность [RiskInsuranceClaim]
     */
    @Mapping(source = "riskAgreementId", target = "riskAgreement.riskAgreementId")
    @Mapping(expression = "java(LocalDateTime.now())", target = "dateOfClaim")
    @Mapping(expression = "java(ClaimStatusType.PENDING)", target = "claimStatus")
    abstract fun toEntity(constructionInstallationRequest: ConstructionInstallationRequest)
        : RiskInsuranceClaim

    @Mapping(target = "claim", ignore = true)
    abstract fun toRiskClaimDocument(dto: ClaimDocumentDto): ClaimDocument

    @AfterMapping
    fun afterMapping(@MappingTarget riskInsuranceClaim: RiskInsuranceClaim) {
        riskInsuranceClaim.documents.forEach{
            it.claim = riskInsuranceClaim//this links documents to claims
            it.uploadDate = LocalDateTime.now()
        }
    }

    @Mapping(source = "dateOfClaim", target = "submissionDate")
    @Mapping(expression = "java(MessageConst.CONSTRUCTION_INSTALLATION_MESSAGE_SUCCESS)",
        target = "message")
    abstract fun toDto(riskInsuranceClaim: RiskInsuranceClaim): ConstructionInstallationResponse
}