package ru.astondevs.mycare.service.chain.insurance.cargo.creation.impl

import org.springframework.core.annotation.Order
import org.springframework.stereotype.Component
import org.springframework.stereotype.Service
import ru.astondevs.mycare.mapper.insurance.CargoMapper
import ru.astondevs.mycare.repository.CargoRepository
import ru.astondevs.mycare.service.chain.claim.dto.RiskCargoCreationChainDto
import ru.astondevs.mycare.service.chain.insurance.cargo.creation.RiskCargoCreationChainPart
import ru.astondevs.mycare.service.chain.insurance.construction.creation.RiskConstructionCreationChainPart

/**
 * Первая часть [RiskConstructionCreationChainPart] цепочки процессов, создание заявления на
 * страхования грузов
 *
 * @author Artyom Karpuk
 */
@Component
@Order(2)
@Service
class RiskCargoChainPart(
    private var cargoRepository: CargoRepository,
    private var cargoMapper: CargoMapper

): RiskCargoCreationChainPart {

    /**
     * Обновляет [processDto], добавляя в него сущность [Cargo]
     *
     * @param processDto DTO для передачи данных по цепочке процессов
     * @return DTO с обновленными данными для следующего процесса
     */
    override fun process(processDto: RiskCargoCreationChainDto): RiskCargoCreationChainDto {
        val cargo = cargoMapper.toEntity(processDto.requestDto!!.cargoInsurance!!)
        cargo.riskInsurance = processDto.insurance!!
        processDto.cargo = cargoRepository.save(cargo)
        return processDto
    }
}