package ru.astondevs.mycare.service.impl

import jakarta.persistence.EntityNotFoundException
import jakarta.transaction.Transactional
import org.springframework.stereotype.Service
import ru.astondevs.mycare.dto.insurance.CargoInsuranceCreateDto
import ru.astondevs.mycare.dto.insurance.ConstructionInstallationInsuranceDto
import ru.astondevs.mycare.dto.insurance.PolicyInsuranceDto
import ru.astondevs.mycare.dto.insurance.RiskInsuranceUpdateStatusDto
import ru.astondevs.mycare.dto.insurance.RisksInsuranceIdDto
import ru.astondevs.mycare.mapper.insurance.InsuranceDtoMapper
import ru.astondevs.mycare.mapper.insurance.PolicyInsuranceMapper
import ru.astondevs.mycare.model.entity.RiskInsurance
import ru.astondevs.mycare.repository.RiskInsuranceRepository
import ru.astondevs.mycare.service.RiskInsuranceService
import ru.astondevs.mycare.service.chain.claim.dto.RiskCargoCreationChainDto
import ru.astondevs.mycare.service.chain.claim.dto.RiskConstructionCreationChainDto
import ru.astondevs.mycare.service.chain.insurance.cargo.creation.RiskCargoCreationChainPart
import ru.astondevs.mycare.service.chain.insurance.construction.creation.RiskConstructionCreationChainPart
import java.util.UUID

/**
 * Сервис для управления заявками на страхование
 *
 * @author Azimov Ruslan
 */
@Service
class RiskInsuranceServiceImpl(
    private val insuranceRepository: RiskInsuranceRepository,
    private val policyInsuranceMapper: PolicyInsuranceMapper,
    private val riskConstructionCreationChainPart: List<RiskConstructionCreationChainPart>,
    private val riskCargoCreationChainPart: List<RiskCargoCreationChainPart>,
    private val insuranceDtoMapper: InsuranceDtoMapper
) : RiskInsuranceService {

    /***
     * Метод для добавления заявки на страхование груза
     *
     * @param CargoInsuranceCreateDto Дто которые используется для создания заявления
     * @return [RisksInsuranceIdDto] Дто возвращаемое в ответе
     */
    @Transactional
    override fun createCargoInsurance(
        cargoInsuranceCreateDto: CargoInsuranceCreateDto
    ): RisksInsuranceIdDto {
        val cargoCreationChainDto =
            RiskCargoCreationChainDto(cargoInsuranceCreateDto)
        for (chainPart in riskCargoCreationChainPart) {
            chainPart.process(cargoCreationChainDto)
        }

        return RisksInsuranceIdDto(cargoCreationChainDto.insurance!!.riskInsuranceId!!)
    }

    /***
     * Метод для оформления заявки на страхование строительно-монтажных работ
     *
     * @param constructionInsuranceDto Дто которые используется для создания заявления
     * @return [RisksInsuranceIdDto] Дто возвращаемое в ответе
     */
    @Transactional
    override fun createConstructionInstallationInsurance(
        constructionInsuranceDto: ConstructionInstallationInsuranceDto
    ): RisksInsuranceIdDto {
        val constructionCreationChainDto =
            RiskConstructionCreationChainDto(constructionInsuranceDto)
        for (chainPart in riskConstructionCreationChainPart) {
            chainPart.process(constructionCreationChainDto)
        }

        return RisksInsuranceIdDto(constructionCreationChainDto.insurance!!.riskInsuranceId!!)
    }

    /**
     * Метод для получения списка заявок на страхование
     */
    @Transactional
    override fun getPolicyInsurance(companyId: UUID): List<PolicyInsuranceDto> {
        val riskInsurance: List<RiskInsurance> =
            insuranceRepository.getPolicyInsuranceByCompanyId(companyId)
        val riskInsuranceDto: List<PolicyInsuranceDto> =
            riskInsurance.map { policyInsuranceMapper.toDto(it) }
        return riskInsuranceDto
    }

    /**
     * Метод для изменения заявки на оформление полиса страхования грузов (отклонение/одобрение)
     *
     * @param riskInsuranceId id заявления траховани, которое необхлдимо изменить
     * @param riskInsuranceUpdateStatusDto - Dto для изменения заявки на оформление полиса страхования
     * грузов (отклонение/одобрение)
     * @return [RisksInsuranceIdDto] Dto возвращаемое в ответе
     */
    @Transactional
    override fun updateInsuranceStatus(
        riskInsuranceId: UUID,
        riskInsuranceUpdateStatusDto: RiskInsuranceUpdateStatusDto
    ): RisksInsuranceIdDto {
        val insuranceById = insuranceRepository.findById(riskInsuranceId)
            .orElseThrow { EntityNotFoundException("Страховка с ID $riskInsuranceId не найдена") }
        val updateInsurance = insuranceDtoMapper.updateEntityFromDto(riskInsuranceUpdateStatusDto, insuranceById)
        insuranceRepository.save(updateInsurance)

        return RisksInsuranceIdDto(riskInsuranceId)
    }
}
