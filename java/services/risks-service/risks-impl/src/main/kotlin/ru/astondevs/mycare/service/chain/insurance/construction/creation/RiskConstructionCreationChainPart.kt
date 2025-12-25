package ru.astondevs.mycare.service.chain.insurance.construction.creation

import ru.astondevs.mycare.service.chain.claim.dto.RiskConstructionCreationChainDto

/**
 * Интерфейс цепочки обработки данных для создания заявления
 * на страхования строительно-монтажных работ.
 * <p>
 * Этот интерфейс определяет метод для обработки данных на каждом шаге цепочки создания заявления.
 *
 * @author Artyom Karpuk
 * @see RiskInsuranceChainPart - 1 шаг
 * @see RiskConstructionChainPart - 2 шаг
 */
interface RiskConstructionCreationChainPart {

    fun process(processDto: RiskConstructionCreationChainDto) :
            RiskConstructionCreationChainDto
}