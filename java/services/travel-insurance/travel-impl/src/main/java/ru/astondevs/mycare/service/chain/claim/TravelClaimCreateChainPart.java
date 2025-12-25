package ru.astondevs.mycare.service.chain.claim;

import ru.astondevs.mycare.model.entity.TravelClaim;
import ru.astondevs.mycare.service.chain.claim.impl.create.TravelAgreementChainPart;
import ru.astondevs.mycare.service.chain.claim.impl.create.TravelClaimChainPart;
import ru.astondevs.mycare.service.chain.claim.impl.create.TravelClaimDocumentChainPart;
import ru.astondevs.mycare.service.chain.dto.ClaimCreateProcessDto;

/**
 * Интерфейс цепочки обработки данных для создания {@linkplain TravelClaim заявления на страховую выплату}.
 * <p>
 * Этот интерфейс определяет метод для обработки данных на каждом шаге цепочки создания заявления.
 * </p>
 *
 * @author Nazar Darvesh
 * @see TravelAgreementChainPart - 1 шаг
 * @see TravelClaimChainPart - 2 шаг
 * @see TravelClaimDocumentChainPart - 3 шаг
 */
public interface TravelClaimCreateChainPart {

    /**
     * Обрабатывает данные для создания заявления на страховую выплату
     *
     * @param previousData Данные, полученные на предыдущем шаге цепочки
     * @return Обновленные данные для следующего шага цепочки
     */
    ClaimCreateProcessDto process(ClaimCreateProcessDto previousData);
}
