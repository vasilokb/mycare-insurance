package ru.astondevs.mycare.service.chain.insurance.cargo.creation

import ru.astondevs.mycare.service.chain.claim.dto.RiskCargoCreationChainDto

/**
 * Интерфейс цепочки обработки данных для создания заявления
 * на страхования груза.
 * <p>
 * Этот интерфейс определяет метод для обработки данных на каждом шаге цепочки создания заявления.
 *
 * @author Artyom Karpuk
 * @see RiskInsuranceChainPart - 1 шаг
 * @see RiskConstructionChainPart - 2 шаг
 */
interface RiskCargoCreationChainPart {

    fun process(processDto: RiskCargoCreationChainDto) :
            RiskCargoCreationChainDto
}