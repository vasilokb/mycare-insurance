package ru.astondevs.mycare.service.chain.agreement.renewal.impl

import org.springframework.core.annotation.Order
import org.springframework.stereotype.Component
import org.springframework.stereotype.Service
import ru.astondevs.mycare.mapper.insurance.InsuranceDtoMapper
import ru.astondevs.mycare.repository.CargoRepository
import ru.astondevs.mycare.repository.RiskInsuranceRepository
import ru.astondevs.mycare.service.chain.agreement.renewal.RiskCargoRenewalChainPart
import ru.astondevs.mycare.service.chain.agreement.renewal.dto.RiskCargoRenewalChainDto

/**
 * Вторая часть [RiskCargoRenewalChainPart] цепочки процессов,
 * сохранение измененных страховки и груза в БД
 *
 * @author Egor Zolin
 */
@Component
@Order(2)
@Service
class RiskCargoInsuranceSaveChainPart(
    private var insuranceRepository: RiskInsuranceRepository,
    private var insuranceMapper: InsuranceDtoMapper,
    private var cargoRepository: CargoRepository,

) : RiskCargoRenewalChainPart {

    /**
     * Сохраняет измененные [Cargo] и [RiskInsurance]
     * Обновляет [processDto], добавляя в него id сохраненного [RiskInsurance]
     *
     * @param processDto DTO для передачи данных по цепочке процессов
     * @return DTO с обновленными данными для следующего процесса
     */
    override fun process(processDto: RiskCargoRenewalChainDto): RiskCargoRenewalChainDto {
        val newRiskInsurance = insuranceMapper.toEntity(processDto.requestDto!!)
        val oldRiskInsurance = processDto.oldRiskInsurance!!

        newRiskInsurance.parentInsurance = oldRiskInsurance
        newRiskInsurance.companyId = oldRiskInsurance.companyId
        newRiskInsurance.creationDate = oldRiskInsurance.creationDate
        newRiskInsurance.sumInsured = oldRiskInsurance.sumInsured
        newRiskInsurance.programType = oldRiskInsurance.programType

        processDto.newRiskInsurance = insuranceRepository.save(newRiskInsurance)

        val newCargo = processDto.oldCargo!!
        newCargo.riskInsurance = newRiskInsurance
        cargoRepository.save(newCargo)

        return processDto
    }
}