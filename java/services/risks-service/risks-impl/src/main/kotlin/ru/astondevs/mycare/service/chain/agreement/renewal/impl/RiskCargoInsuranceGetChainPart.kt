package ru.astondevs.mycare.service.chain.agreement.renewal.impl

import org.springframework.core.annotation.Order
import org.springframework.stereotype.Component
import org.springframework.stereotype.Service
import ru.astondevs.mycare.exception.CargoNotFoundException
import ru.astondevs.mycare.exception.InsuranceNotFoundException
import ru.astondevs.mycare.repository.CargoRepository
import ru.astondevs.mycare.repository.RiskAgreementRepository
import ru.astondevs.mycare.service.chain.agreement.renewal.RiskCargoRenewalChainPart
import ru.astondevs.mycare.service.chain.agreement.renewal.dto.RiskCargoRenewalChainDto
import ru.astondevs.mycare.util.constants.ExceptionMessage
import java.text.MessageFormat

/**
 * Первая часть [RiskCargoRenewalChainPart] цепочки процессов,
 * поиск страховки по id и поиск груза по страховке
 *
 * @author Egor Zolin
 */
@Component
@Order(1)
@Service
class RiskCargoInsuranceGetChainPart(
    private var agreementRepository: RiskAgreementRepository,
    private var cargoRepository: CargoRepository
) : RiskCargoRenewalChainPart {

    /**
     * Проверяет наличие в БД [RiskInsurance] с переданным id и обновляет [processDto],
     * добавляя в него изменяемую [RiskInsurance] и [Cargo], связанный с изменяемой [RiskInsurance]
     *
     * @param processDto DTO для передачи данных по цепочке процессов
     * @return DTO с обновленными данными для следующего процесса
     */
    override fun process(processDto: RiskCargoRenewalChainDto): RiskCargoRenewalChainDto {
        processDto.oldRiskInsurance =
            agreementRepository.findRiskInsuranceByRiskAgreementId(
                processDto.riskAgreementId!!
            ) ?: throw InsuranceNotFoundException(
                MessageFormat.format(
                    ExceptionMessage.INSURANCE_NOT_FOUND_BY_AGREEMENT_ID.value,
                    processDto.riskAgreementId
                )
            )

        val riskInsuranceId = processDto.oldRiskInsurance?.riskInsuranceId
            ?: throw InsuranceNotFoundException(
                ExceptionMessage.INSURANCE_NOT_FOUND.value
            )

        processDto.oldCargo =
            cargoRepository.findCargoByRiskInsuranceRiskInsuranceId(riskInsuranceId)
                ?: throw CargoNotFoundException(
                    MessageFormat.format(
                        ExceptionMessage.CARGO_NOT_FOUND_BY_INSURANCE_ID.value,
                        riskInsuranceId
                    )
                )

        return processDto
    }
}