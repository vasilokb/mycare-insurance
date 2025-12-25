package ru.astondevs.mycare.service.impl.chain.claims.impl

import org.springframework.core.annotation.Order
import org.springframework.stereotype.Component
import ru.astondevs.mycare.mapper.InsuranceClaimMapper
import ru.astondevs.mycare.model.entity.InsuranceClaim
import ru.astondevs.mycare.repository.InsuranceClaimRepository
import ru.astondevs.mycare.service.impl.chain.claims.InsuranceClaimCreateChainPart
import ru.astondevs.mycare.service.impl.dto.InsuranceClaimCreateProcessDto

/**
 * Первая часть [цепочки][InsuranceClaimCreateChainPart] процессов
 *
 * @author Pavel Zhykhar
 */
@Order(1)
@Component
class MapAndSaveInsuranceClaimChainPart(
    private val repository: InsuranceClaimRepository,
    private val insuranceClaimMapper: InsuranceClaimMapper
) : InsuranceClaimCreateChainPart {

    /**
     * Преобразует и сохраняет страховое заявление, обновляет данные процесса
     *
     * @param previousData Объект [InsuranceClaimCreateProcessDto], содержащий данные предыдущих этапов процесса
     * @return [InsuranceClaimCreateProcessDto] с обновленными данными о страховом заявлении после сохранения
     */
    override fun process(previousData: InsuranceClaimCreateProcessDto): InsuranceClaimCreateProcessDto {
        var insuranceClaim: InsuranceClaim =
            insuranceClaimMapper.mapToEntityWithDefaults(previousData.insuranceClaim!!)

        insuranceClaim = repository.save(insuranceClaim)

        previousData.insuranceClaim = insuranceClaimMapper.mapToDto(insuranceClaim)

        return previousData
    }
}
