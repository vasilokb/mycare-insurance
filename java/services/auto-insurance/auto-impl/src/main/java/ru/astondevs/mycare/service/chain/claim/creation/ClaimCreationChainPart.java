package ru.astondevs.mycare.service.chain.claim.creation;

import ru.astondevs.mycare.model.entity.AutoInsuranceClaim;
import ru.astondevs.mycare.service.chain.claim.creation.impl.ClaimSavingChainPart;
import ru.astondevs.mycare.service.chain.claim.creation.impl.AgreementIdCheckingChainPart;
import ru.astondevs.mycare.service.chain.claim.creation.impl.DocumentsSavingChainPart;
import ru.astondevs.mycare.service.chain.claim.creation.dto.AutoClaimCreationChainDto;

/**
 * Интерфейс цепочки обработки данных для создания {@linkplain AutoInsuranceClaim} заявления на
 * страховую выплату.
 * <p>
 * Этот интерфейс определяет метод для обработки данных на каждом шаге цепочки создания заявления.
 *
 * @author Mikhail Snikhovskii
 * @see AgreementIdCheckingChainPart - 1 шаг
 * @see ClaimSavingChainPart - 2 шаг
 * @see DocumentsSavingChainPart - 3 шаг
 */
public interface ClaimCreationChainPart {

    AutoClaimCreationChainDto process(AutoClaimCreationChainDto processDto);
}
