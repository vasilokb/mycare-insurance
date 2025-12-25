package ru.astondevs.mycare.mapper.insuranceclaim

import org.mapstruct.Mapper
import org.mapstruct.Mapping
import ru.astondevs.mycare.dto.insuranceclaim.InsuranceClaimCargoCreationRequest
import ru.astondevs.mycare.dto.insuranceclaim.InsuranceClaimResponse
import ru.astondevs.mycare.dto.riskagreement.InsuranceClaimReviewRequestDto
import ru.astondevs.mycare.dto.riskagreement.InsuranceClaimReviewResponseDto
import ru.astondevs.mycare.model.entity.RiskInsuranceClaim
import ru.astondevs.mycare.model.enums.ClaimStatusType
import ru.astondevs.mycare.util.constants.MessageConst
import java.time.LocalDate
import java.util.UUID

/**
 * Маппер для преобразования сущностей RiskInsuranceClaim в объекты InsuranceClaimResponse.
 *
 * @author Aleksandr Bratchin
 */
@Mapper(
    uses = [ClaimDocumentMapper::class],
    imports = [LocalDate::class, MessageConst::class, ClaimStatusType::class])
interface InsuranceClaimMapper {

    /**
     * Преобразует сущность [RiskInsuranceClaim] в объект [InsuranceClaimResponse].
     *
     * @param claimDocument Сущность, представляющая заявление на страховую выплату.
     * @return Объект [InsuranceClaimResponse], содержащий данные из сущности [RiskInsuranceClaim].
     */
    @Mapping(target = "riskAgreementId", source = "riskAgreement.riskAgreementId")
    fun toDto(
        claimDocument: RiskInsuranceClaim?
    ): InsuranceClaimResponse

    /**
     * Преобразует сущность [insuranceClaimCargoCreationRequest] в объект [RiskInsuranceClaim].
     *
     * @param insuranceClaimCargoCreationRequest Dto для создания заявление на страховую выплату.
     * @return [RiskInsuranceClaim] Сущность, представляющая заявление на страховую выплату.
     */
    @Mapping(target = "claimStatus", expression = "java(ClaimStatusType.PENDING)")
    fun toEntity(insuranceClaimCargoCreationRequest: InsuranceClaimCargoCreationRequest?)
    : RiskInsuranceClaim

    fun toEntity(
        riskAgreementId: UUID,
        claimId: UUID,
        insuranceClaimReviewRequestDto: InsuranceClaimReviewRequestDto)
    : RiskInsuranceClaim

    @Mapping(target = "documents", ignore = true)
    @Mapping(source = "riskAgreementId", target = "riskAgreement.riskAgreementId")
    fun toEntity(insuranceClaimReviewRequestDto: InsuranceClaimReviewRequestDto,
                 riskAgreementId: UUID, claimId: UUID): RiskInsuranceClaim

    @Mapping(expression = "java(LocalDate.now())", target = "reviewDate")
    @Mapping(expression = "java((riskInsuranceClaim.getClaimStatus() == ClaimStatusType.APPROVED " +
            "? MessageConst.CLAIM_APPROVED " +
            ": MessageConst.CLAIM_REJECTED))", target = "message")
    fun toClaimReviewResponseDto(riskInsuranceClaim: RiskInsuranceClaim): InsuranceClaimReviewResponseDto
}
