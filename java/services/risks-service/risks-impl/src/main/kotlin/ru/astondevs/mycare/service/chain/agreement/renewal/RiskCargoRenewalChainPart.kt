package ru.astondevs.mycare.service.chain.agreement.renewal

import ru.astondevs.mycare.service.chain.agreement.renewal.dto.RiskCargoRenewalChainDto

/**
 * Интерфейс цепочки обработки данных для продления заявления
 * на страхования груза.
 * <p>
 * Этот интерфейс определяет метод для обработки данных на каждом шаге цепочки создания заявления.
 *
 * @author Egor Zolin
 * @see RiskCargoInsuranceGetChainPart - 1 шаг
 * @see RiskCargoInsuranceSaveChainPart - 2 шаг
 */
interface RiskCargoRenewalChainPart {

    fun process(processDto: RiskCargoRenewalChainDto) :
            RiskCargoRenewalChainDto
}