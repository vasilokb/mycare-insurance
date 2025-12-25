package ru.astondevs.mycare.service.chain.agreement.renewal.impl

import org.springframework.core.annotation.Order
import org.springframework.stereotype.Component
import org.springframework.stereotype.Service
import ru.astondevs.mycare.mapper.insurance.InsuranceDtoMapper
import ru.astondevs.mycare.repository.RiskInsuranceRepository
import ru.astondevs.mycare.service.chain.agreement.renewal.RiskConstructionInstallationRenewalChainPart
import ru.astondevs.mycare.service.chain.agreement.renewal.dto.RiskConstructionInstallationRenewalChainDto
import java.time.LocalDateTime


/**
 * Вторая часть [RiskConstructionInstallationRenewalChainPart] цепочки процессов,
 * сохранение измененных страховки и строительно-монтажных работ в БД
 *
 * @author Igor Borzenkov
 */
@Component
@Order(2)
@Service
class RiskConstructionInstallationInsuranceSaveChainPart(
    private val insuranceRepository: RiskInsuranceRepository,
    private val insuranceMapper: InsuranceDtoMapper
) : RiskConstructionInstallationRenewalChainPart {

    /**
     * Создает новую версию RiskInsurance и связывает ее с существующим ConstructionInstallation
     */
    override fun process(processDto: RiskConstructionInstallationRenewalChainDto): RiskConstructionInstallationRenewalChainDto {
        val requestDto = processDto.requestDto
        val oldRiskInsurance = processDto.oldRiskInsurance!!
        val newRiskInsurance = insuranceMapper.toEntity(requestDto).apply {
            parentInsurance = oldRiskInsurance
            companyId = oldRiskInsurance.companyId
            creationDate = LocalDateTime.now()
            sumInsured = oldRiskInsurance.sumInsured
            programType = oldRiskInsurance.programType
        }

        val savedInsurance = insuranceRepository.save(newRiskInsurance)

        processDto.newRiskInsurance = savedInsurance
        return processDto
    }
}