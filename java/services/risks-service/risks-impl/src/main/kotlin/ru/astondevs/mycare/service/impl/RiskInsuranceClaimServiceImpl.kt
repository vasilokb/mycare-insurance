package ru.astondevs.mycare.service.impl

import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import ru.astondevs.mycare.dto.insuranceclaim.*
import ru.astondevs.mycare.exception.ClaimNotFoundException
import ru.astondevs.mycare.mapper.insuranceclaim.ConstructionInstallationMapper
import ru.astondevs.mycare.mapper.insuranceclaim.InsuranceClaimMapper
import ru.astondevs.mycare.repository.RiskInsuranceClaimRepository
import ru.astondevs.mycare.service.RiskInsuranceClaimService
import ru.astondevs.mycare.service.chain.claim.RiskClaimCreationChainPart
import ru.astondevs.mycare.service.chain.claim.dto.RiskClaimCreationChainDto
import ru.astondevs.mycare.starterexceptionhandler.exception.NotFoundException
import ru.astondevs.mycare.util.constants.ExceptionMessage
import java.text.MessageFormat
import java.util.*

/**
 * Сервис для работы с заявлениями на страховую выплату
 *
 * @author Aleksandr Bratchin
 */
@Service
class RiskInsuranceClaimServiceImpl(
    private val repository: RiskInsuranceClaimRepository,
    private val insuranceClaimMapper: InsuranceClaimMapper,
    private val riskClaimCreationChainParts: List<RiskClaimCreationChainPart>,
    private val constructionInstallationMapper: ConstructionInstallationMapper,
) : RiskInsuranceClaimService {

    /**
     * Возвращает информацию по заявке на страховую выплату для указанного идентификатора.
     *
     * @param claimId уникальный идентификатор заявления на выплату
     * @return объект [InsuranceClaimResponse], содержащий детализированную информацию по заявке
     * @throws NoSuchElementException если заявление с указанным идентификатором не найдено
     */
    @Transactional(readOnly = true)
    override fun getInsuranceClaimResponse(claimId: UUID) = insuranceClaimMapper.toDto(
        repository.findById(claimId).orElseThrow {
            ClaimNotFoundException(
                MessageFormat.format(
                    ExceptionMessage.CLAIM_NOT_FOUND.value,
                    claimId
                )
            )
        }
    )

    /**
     * Создает заявление на получение страховой выплаты
     *
     * @param requestBody DTO, содержащее информацию из запроса на создание заявки на получение
     *                   страховой выплаты
     * @return InsuranceClaimCargoCreationResponse DTO, содержащее идентификатор созданной заявки на
     * получение страховой выплаты
     */
    @Transactional
    override fun createCargoInsuranceClaim(requestBody: InsuranceClaimCargoCreationRequest)
            : InsuranceClaimCargoCreationResponse {
        val processDto = RiskClaimCreationChainDto(requestBody)
        for (part: RiskClaimCreationChainPart in riskClaimCreationChainParts) {
            part.process(processDto)
        }
        return InsuranceClaimCargoCreationResponse(processDto.claim!!.claimId)
    }

    @Transactional
    override fun submitConstructionInstallation(constructionInstallationRequest: ConstructionInstallationRequest)
            : ConstructionInstallationResponse {
        val riskInsuranceClaim =
            constructionInstallationMapper.toEntity(constructionInstallationRequest)

        repository.save(riskInsuranceClaim)

        return constructionInstallationMapper.toDto(riskInsuranceClaim)
    }

    /**
     * Возвращает информацию по заявке на страховую выплату для указанного идентификатора.
     *
     * @param companyId уникальный идентификатор компании
     * @return список объектов [InsuranceClaimResponse],
     * содержащих информацию по заявкам от компании и связанным документам
     * @throws NotFoundException если заявления компании не найдены
     */
    @Transactional(readOnly = true)
    override fun getByCompanyId(companyId: UUID): List<InsuranceClaimResponse> {
        val claims = repository.findAllByRiskAgreementRiskInsuranceCompanyId(companyId)
        if (claims.isEmpty())
            throw ClaimNotFoundException(
                MessageFormat.format(
                    ExceptionMessage.CLAIM_NOT_FOUND_BY_COMPANY_ID.value,
                    companyId
                )
            )
        val claimsDto = claims.map { insuranceClaimMapper.toDto(it) }
        return claimsDto
    }
}
