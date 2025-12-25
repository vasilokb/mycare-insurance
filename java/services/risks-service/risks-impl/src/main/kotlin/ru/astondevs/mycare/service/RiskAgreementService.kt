package ru.astondevs.mycare.service

import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import ru.astondevs.mycare.dto.insurance.CargoAgreementResponseDto
import ru.astondevs.mycare.dto.insurance.RisksInsuranceIdDto
import ru.astondevs.mycare.dto.riskagreement.*
import ru.astondevs.mycare.exception.AgreementNotFoundException
import ru.astondevs.mycare.exception.CargoNotFoundException
import ru.astondevs.mycare.exception.ClaimNotFoundException
import ru.astondevs.mycare.mapper.agreement.AgreementMapper
import ru.astondevs.mycare.mapper.insurance.ConstructionInstallationDtoMapper
import ru.astondevs.mycare.mapper.insurance.InsuranceDtoMapper
import ru.astondevs.mycare.mapper.insuranceclaim.ClaimDocumentMapperAbs
import ru.astondevs.mycare.mapper.insuranceclaim.InsuranceClaimMapper
import ru.astondevs.mycare.model.entity.RiskAgreement
import ru.astondevs.mycare.model.enums.ProgramType
import ru.astondevs.mycare.repository.*
import ru.astondevs.mycare.service.chain.agreement.renewal.RiskCargoRenewalChainPart
import ru.astondevs.mycare.service.chain.agreement.renewal.RiskConstructionInstallationRenewalChainPart
import ru.astondevs.mycare.service.chain.agreement.renewal.dto.RiskCargoRenewalChainDto
import ru.astondevs.mycare.service.chain.agreement.renewal.dto.RiskConstructionInstallationRenewalChainDto
import ru.astondevs.mycare.util.constants.ExceptionMessage
import java.text.MessageFormat
import java.util.*
import kotlin.jvm.optionals.getOrNull

/**
 * Сервис для работы с договором страхования строительно-монтажных работ
 *
 * @author Aleksandr Bratchin
 */
@Service
class RiskAgreementService(
    private val agreementRepository: RiskAgreementRepository,
    private val riskInsuranceRepository: RiskInsuranceRepository,
    private val riskInsuranceClaimRepository: RiskInsuranceClaimRepository,
    private val riskClaimDocumentRepository: ClaimDocumentRepository,
    private val cargoRepository: CargoRepository,
    private val constructionInstallationRepository: ConstructionInstallationRepository,
    private val agreementMapper: AgreementMapper,
    private val insuranceClaimMapper: InsuranceClaimMapper,
    private val insuranceDtoMapper: InsuranceDtoMapper,
    private val claimDocumentMapperAbs: ClaimDocumentMapperAbs,
    private val constructionInstallationDtoMapper: ConstructionInstallationDtoMapper,
    private var riskCargoRenewalChainPart: List<RiskCargoRenewalChainPart>,
    private val riskConstructionInstallationRenewalChainPart:
    List<RiskConstructionInstallationRenewalChainPart>
) {

    /**
     * Метод для создания договора страхования строительно-монтажных работ
     */
    @Transactional
    fun createRiskAgreement(riskInsuranceId: UUID): RiskAgreementResponseDto {
        val riskAgreement = RiskAgreement(
            agreementNumber = agreementRepository.generateAgreementNumber(ProgramType.CONSTR.prefix),
            riskInsurance = riskInsuranceRepository.findById(riskInsuranceId)
                .orElseThrow {
                    AgreementNotFoundException(
                        MessageFormat.format(
                            ExceptionMessage.AGREEMENT_NOT_FOUND.value,
                            riskInsuranceId
                        )
                    )
                }
        )
        return RiskAgreementResponseDto(agreementRepository.save(riskAgreement).riskAgreementId)
    }

    @Transactional
    fun getRiskAgreementsByCompanyId(companyId: UUID): List<RiskAgreementCompanyResponseDto> {
        val dtoList = agreementMapper
            .toDto(agreementRepository.getRiskAgreementsByRiskInsuranceCompanyId(companyId))

        if (dtoList.isEmpty()) {
            throw AgreementNotFoundException(
                MessageFormat.format(
                    ExceptionMessage.AGREEMENT_NOT_FOUND_BY_COMPANY.value,
                    companyId
                )
            )
        }

        return dtoList
    }

    /***
     * Метод для продления заявки на страхование груза
     *
     * @param riskAgreementCargoRenewDto Дто которые используется для создания заявления
     * @return [RisksInsuranceIdDto] Дто возвращаемое в ответе
     */
    @Transactional
    fun renewCargoAgreement(
        riskAgreementId: UUID,
        riskAgreementCargoRenewDto: RiskAgreementCargoRenewDto
    ): RisksInsuranceIdDto {
        val cargoRenewalChainDto =
            RiskCargoRenewalChainDto(riskAgreementId, riskAgreementCargoRenewDto)
        for (chainPart in riskCargoRenewalChainPart) {
            chainPart.process(cargoRenewalChainDto)
        }

        return RisksInsuranceIdDto(cargoRenewalChainDto.newRiskInsurance!!.riskInsuranceId!!)
    }

    @Transactional
    fun reviewInsuranceClaim(
        riskAgreementId: UUID,
        claimId: UUID,
        insuranceClaimReviewRequestDto: InsuranceClaimReviewRequestDto
    ): InsuranceClaimReviewResponseDto {
        val insuranceClaim = riskInsuranceClaimRepository.findById(claimId).orElseThrow {
            ClaimNotFoundException(
                MessageFormat.format(
                    ExceptionMessage.CLAIM_NOT_FOUND.value,
                    claimId
                )
            )
        }

        riskInsuranceClaimRepository.save(
            insuranceClaimMapper.toEntity(
                insuranceClaimReviewRequestDto, riskAgreementId, claimId
            )
        )

        riskClaimDocumentRepository.saveAll(
            claimDocumentMapperAbs
                .toEntity(insuranceClaimReviewRequestDto.documents, insuranceClaim)
        )

        return insuranceClaimMapper.toClaimReviewResponseDto(insuranceClaim)
    }

    @Transactional(readOnly = true)
    fun getCargoAgreement(riskAgreementId: UUID): CargoAgreementResponseDto {
        val riskAgreement = agreementRepository.findById(riskAgreementId).orElseThrow {
            AgreementNotFoundException(
                MessageFormat.format(
                    ExceptionMessage.AGREEMENT_NOT_FOUND.value,
                    riskAgreementId
                )
            )
        }


        val cargo = cargoRepository.findCargoByRiskInsuranceRiskInsuranceId(
            riskAgreement.riskInsurance.riskInsuranceId!!
        )

        return agreementMapper.toDto(riskAgreement, cargo!!)
    }

    /***
     * Метод для продления заявки на страхование строительно-монтажных работ
     *
     * @param RiskAgreementConstructionInstallationRenewDto Дто которые используется для создания заявления
     * @return [RisksInsuranceIdDto] Дто возвращаемое в ответе
     */
    @Transactional
    fun renewConstructionInstallationAgreement(
        riskAgreementId: UUID,
        riskAgreementConstructionInstallationRenewDto: RiskAgreementConstructionInstallationRenewDto
    ): RisksInsuranceIdDto {
        val chainDto = RiskConstructionInstallationRenewalChainDto(
            riskAgreementId = riskAgreementId,
            requestDto = riskAgreementConstructionInstallationRenewDto
        )

        riskConstructionInstallationRenewalChainPart.forEach { it.process(chainDto) }

        return RisksInsuranceIdDto(chainDto.newRiskInsurance!!.riskInsuranceId!!)
    }

    /**
     * Метод для создания договора страхования грузов.
     *
     * @return [RisksInsuranceIdDto] Dto возвращаемое в ответе
     */
    @Transactional
    fun createCargoRiskAgreement(riskInsuranceId: UUID): RiskAgreementResponseDto {
        val riskInsurance = riskInsuranceRepository.findById(riskInsuranceId).getOrNull()
            ?: throw AgreementNotFoundException(
                MessageFormat.format(
                    ExceptionMessage.AGREEMENT_NOT_FOUND.value,
                    riskInsuranceId
                )
            )

        val riskAgreement = RiskAgreement(
            agreementNumber = agreementRepository.generateAgreementNumber(ProgramType.CARGO.prefix),
            riskInsurance = riskInsurance
        )

        return RiskAgreementResponseDto(agreementRepository.save(riskAgreement).riskAgreementId)
    }

    @Transactional
    fun getConstructionInstallationAgreement(riskAgreementId: UUID): RiskAgreementConstructionResponseDto {
        val riskAgreement =
            agreementRepository.findById(riskAgreementId).getOrNull()
                ?: throw AgreementNotFoundException(
                    MessageFormat.format(
                        ExceptionMessage.AGREEMENT_NOT_FOUND.value,
                        riskAgreementId
                    )
                )
        val riskInsurance = riskAgreement.riskInsurance
        val constructionInstallation =
            constructionInstallationRepository.findConstructionInstallationByRiskInsuranceRiskInsuranceId(
                riskInsurance.riskInsuranceId!!
            ) ?: throw CargoNotFoundException(
                MessageFormat.format(
                    ExceptionMessage.CARGO_NOT_FOUND_BY_INSURANCE_ID.value,
                    riskInsurance.riskInsuranceId
                )
            )

        return RiskAgreementConstructionResponseDto(
            agreementMapper.toResponseDto(riskAgreement),
            insuranceDtoMapper.toDto(riskInsurance),
            constructionInstallationDtoMapper.toDto(constructionInstallation)
        )
    }
}
