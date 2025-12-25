package ru.astondevs.mycare.service.chain.insurance.cargo.creation.impl

import org.springframework.core.annotation.Order
import org.springframework.stereotype.Component
import org.springframework.stereotype.Service
import ru.astondevs.mycare.mapper.insurance.InsuranceDtoMapper
import ru.astondevs.mycare.model.enums.ProgramType
import ru.astondevs.mycare.repository.RiskInsuranceRepository
import ru.astondevs.mycare.service.chain.claim.dto.RiskCargoCreationChainDto
import ru.astondevs.mycare.service.chain.insurance.cargo.creation.RiskCargoCreationChainPart
import ru.astondevs.mycare.service.chain.insurance.construction.creation.RiskConstructionCreationChainPart

/**
 * Вторая часть [RiskConstructionCreationChainPart] цепочки процессов, создание заявления на
 * страхования грузов
 *
 * @author Artyom Karpuk
 */
@Component
@Order(1)
@Service
class RiskCargoInsuranceChainPart(
    private var insuranceRepository: RiskInsuranceRepository,
    private var insuranceMapper: InsuranceDtoMapper

): RiskCargoCreationChainPart {

    /**
     * Обновляет [processDto], добавляя в него сущность [RiskInsurance]
     * договор
     *
     * @param processDto DTO для передачи данных по цепочке процессов
     * @return DTO с обновленными данными для следующего процесса
     */
    override fun process(processDto: RiskCargoCreationChainDto): RiskCargoCreationChainDto {
        val insurance = insuranceMapper.toEntity(processDto.requestDto!!.riskInsurance!!)
        insurance.programType = ProgramType.CARGO
        processDto.insurance = insuranceRepository.save(insurance)
        return processDto
    }
}