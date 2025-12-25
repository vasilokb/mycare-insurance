package ru.astondevs.mycare.service.chain.agreement.renewal.dto;

import java.util.UUID;
import ru.astondevs.mycare.dto.riskagreement.RiskAgreementConstructionInstallationRenewDto;
import ru.astondevs.mycare.model.entity.ConstructionInstallation;
import ru.astondevs.mycare.model.entity.RiskInsurance;

/**
 * DTO для передачи данных по цепочке процессов продления заявления на страхование строительно-монтажных работ
 *
 * @author Igor Borzenkov
 */
class RiskConstructionInstallationRenewalChainDto(
    var riskAgreementId: UUID? = null,
    var requestDto: RiskAgreementConstructionInstallationRenewDto? = null,
    var oldRiskInsurance: RiskInsurance? = null,
    var oldConstructionInstallation: ConstructionInstallation? = null,
    var newRiskInsurance: RiskInsurance? = null
)
