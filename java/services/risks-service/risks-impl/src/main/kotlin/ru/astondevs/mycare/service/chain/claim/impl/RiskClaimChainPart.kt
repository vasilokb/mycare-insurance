package ru.astondevs.mycare.service.chain.claim.impl

import org.springframework.stereotype.Component
import org.springframework.core.annotation.Order
import org.springframework.stereotype.Service
import ru.astondevs.mycare.mapper.insuranceclaim.InsuranceClaimMapper
import ru.astondevs.mycare.model.entity.RiskInsuranceClaim
import ru.astondevs.mycare.repository.RiskInsuranceClaimRepository
import ru.astondevs.mycare.service.chain.claim.RiskClaimCreationChainPart
import ru.astondevs.mycare.service.chain.claim.dto.RiskClaimCreationChainDto
import java.util.Collections

/**
 * Вторая часть цепочки процессов сохранение заявления на получение страховой выплаты в БД
 *
 * @author Artyom Karpuk
 */

@Component
@Order(2)
@Service
class RiskClaimChainPart(
    private var riskInsuranceClaimRepository: RiskInsuranceClaimRepository,
    private var insuranceClaimMapper: InsuranceClaimMapper
) : RiskClaimCreationChainPart {

    /**
     * Обновляет <b>processDto</b>, добавляя в него сохраненное в БД заявление на получение
     * страховой выплаты
     *
     * @param processDto DTO для передачи данных по цепочке процессов
     * @return DTO с обновленными данными для следующего процесса
     */
    override fun process(
        processDto: RiskClaimCreationChainDto
    ): RiskClaimCreationChainDto {
        val riskInsuranceClaim: RiskInsuranceClaim =
            insuranceClaimMapper.toEntity(processDto.requestDto)
        riskInsuranceClaim.riskAgreement = processDto.agreement!!
        riskInsuranceClaim.documents = Collections.emptyList()

        val savedRickInsuranceClaim = riskInsuranceClaimRepository.save(riskInsuranceClaim)
        processDto.claim = savedRickInsuranceClaim

        return processDto
    }
}