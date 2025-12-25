package ru.astondevs.mycare.service.chain.claim

import ru.astondevs.mycare.service.chain.claim.dto.RiskClaimCreationChainDto

/**
 * Интерфейс цепочки обработки данных для создания заявления на страховую выплату.
 * <p>
 * Этот интерфейс определяет метод для обработки данных на каждом шаге цепочки создания заявления.
 * @
 * @author Artyom Karpuk
 * @see RiskAgreementChainPart - 1 шаг
 * @see RiskClaimChainPart - 2 шаг
 * @see RiskClaimDocumentChainPart - 3 шаг
 */
interface RiskClaimCreationChainPart {

    fun process(processDto: RiskClaimCreationChainDto) :
            RiskClaimCreationChainDto
}