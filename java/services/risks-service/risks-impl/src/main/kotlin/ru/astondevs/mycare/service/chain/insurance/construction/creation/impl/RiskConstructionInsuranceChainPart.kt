package ru.astondevs.mycare.service.chain.insurance.construction.creation.impl

import org.springframework.core.annotation.Order
import org.springframework.stereotype.Component
import org.springframework.stereotype.Service
import ru.astondevs.mycare.mapper.insurance.InsuranceDtoMapper
import ru.astondevs.mycare.model.enums.ProgramType
import ru.astondevs.mycare.repository.RiskInsuranceRepository
import ru.astondevs.mycare.service.chain.claim.dto.RiskConstructionCreationChainDto
import ru.astondevs.mycare.service.chain.insurance.construction.creation.RiskConstructionCreationChainPart

/**
 * Вторая часть [RiskConstructionCreationChainPart] цепочки процессов, создание заявления на
 * страхования строительно-монтажных работ
 *
 * @author Artyom Karpuk
 */
@Component
@Order(1)
@Service
class RiskConstructionInsuranceChainPart(
    private var insuranceRepository: RiskInsuranceRepository,
    private var insuranceMapper: InsuranceDtoMapper

): RiskConstructionCreationChainPart {

    /**
     * Обновляет [processDto], добавляя в него сущность [RiskInsurance]
     * договор
     *
     * @param processDto DTO для передачи данных по цепочке процессов
     * @return DTO с обновленными данными для следующего процесса
     */
    override fun process(processDto: RiskConstructionCreationChainDto): RiskConstructionCreationChainDto {
        val insurance = insuranceMapper.toEntity(processDto.requestDto!!.riskInsurance!!)
        insurance.programType = ProgramType.CONSTR
        processDto.insurance = insuranceRepository.save(insurance)
        return processDto
    }
}