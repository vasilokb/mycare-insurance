package ru.astondevs.mycare.service.chain.agreement.renewal.dto

import ru.astondevs.mycare.dto.riskagreement.RiskAgreementCargoRenewDto
import ru.astondevs.mycare.model.entity.Cargo
import ru.astondevs.mycare.model.entity.RiskInsurance
import java.util.UUID

/**
 * DTO для передачи данных по цепочке процессов продления заявления на груз
 *
 * @author Zolin Egor
 */
class RiskCargoRenewalChainDto (
    var riskAgreementId: UUID? = null,
    var requestDto: RiskAgreementCargoRenewDto? = null,
    var oldRiskInsurance: RiskInsurance? = null,
    var oldCargo: Cargo? = null,
    var newRiskInsurance: RiskInsurance? = null,
)