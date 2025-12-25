package ru.astondevs.mycare.service.chain.claim.impl

import org.springframework.core.annotation.Order
import org.springframework.stereotype.Component
import org.springframework.stereotype.Service
import ru.astondevs.mycare.exception.AgreementNotFoundException
import ru.astondevs.mycare.repository.RiskAgreementRepository
import ru.astondevs.mycare.service.chain.claim.RiskClaimCreationChainPart
import ru.astondevs.mycare.service.chain.claim.dto.RiskClaimCreationChainDto
import ru.astondevs.mycare.util.constants.ExceptionMessage
import java.text.MessageFormat

/**
 * Первая часть RiskClaimCreateChainPart цепочки процессов, создание заявления на
 * страховую выплату
 *
 * @author Artyom Karpuk
 */
@Component
@Order(1)
@Service
class RiskAgreementChainPart(
    private var agreementRepository: RiskAgreementRepository
) : RiskClaimCreationChainPart {

    /**
     * Обновляет <b>processDto</b>, добавляя в него найденный в БД по идентификатору страховой
     * договор
     *
     * @param processDto DTO для передачи данных по цепочке процессов
     * @return DTO с обновленными данными для следующего процесса
     */
    override fun process(
        processDto: RiskClaimCreationChainDto
    ): RiskClaimCreationChainDto {

        val riskAgreementId = processDto.requestDto?.riskAgreementId
        val riskAgreement = agreementRepository
            .findById(riskAgreementId!!)
            .orElseThrow {
                AgreementNotFoundException(
                    MessageFormat.format(
                        ExceptionMessage.AGREEMENT_NOT_FOUND.value,
                        riskAgreementId
                    )
                )
            }
        processDto.agreement = riskAgreement

        return processDto
    }
}