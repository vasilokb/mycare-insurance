package ru.astondevs.mycare.service.chain.insurance.construction.creation.impl

import org.springframework.core.annotation.Order
import org.springframework.stereotype.Component
import org.springframework.stereotype.Service
import ru.astondevs.mycare.mapper.insurance.ConstructionInstallationDtoMapper
import ru.astondevs.mycare.repository.ConstructionInstallationRepository
import ru.astondevs.mycare.service.chain.claim.dto.RiskConstructionCreationChainDto
import ru.astondevs.mycare.service.chain.insurance.construction.creation.RiskConstructionCreationChainPart

/**
 * Первая часть [RiskConstructionCreationChainPart] цепочки процессов, создание заявления на
 * страхования строительно-монтажных работ
 *
 * @author Artyom Karpuk
 */
@Component
@Order(2)
@Service
class RiskConstructionChainPart(
    private var constructionRepository: ConstructionInstallationRepository,
    private var constructionMapper: ConstructionInstallationDtoMapper

): RiskConstructionCreationChainPart {

    /**
     * Обновляет [processDto], добавляя в него сущность [ConstructionInstallation]
     *
     * @param processDto DTO для передачи данных по цепочке процессов
     * @return DTO с обновленными данными для следующего процесса
     */
    override fun process(processDto: RiskConstructionCreationChainDto): RiskConstructionCreationChainDto {
        val construction = constructionMapper.toEntity(processDto.requestDto!!.constructionInstallation!!)
        construction.riskInsurance = processDto.insurance!!
        processDto.constructionInstallation = constructionRepository.save(construction)
        return processDto
    }
}