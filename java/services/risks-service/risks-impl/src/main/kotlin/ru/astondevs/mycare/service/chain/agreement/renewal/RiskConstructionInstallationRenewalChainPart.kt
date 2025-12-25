package ru.astondevs.mycare.service.chain.agreement.renewal;


import ru.astondevs.mycare.service.chain.agreement.renewal.dto.RiskConstructionInstallationRenewalChainDto

/**
 * Интерфейс цепочки обработки данных для продления договора страхования строительно-монтажных работ
 *
 * <p>
 * Этот интерфейс определяет метод для обработки данных на каждом шаге цепочки создания заявления.
 *
 * @author Igor Borzenkov
 * @see RiskConstructionInstallationInsuranceGetChainPart - 1 шаг
 * @see RiskConstructionInstallationInsuranceSaveChainPart - 2 шаг
 */

interface RiskConstructionInstallationRenewalChainPart {
    fun process(processDto: RiskConstructionInstallationRenewalChainDto) :
            RiskConstructionInstallationRenewalChainDto
}

