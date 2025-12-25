package ru.astondevs.mycare.service.chain.agreement.renewing;

import ru.astondevs.mycare.model.entity.AutoAgreement;
import ru.astondevs.mycare.service.chain.agreement.renewing.dto.AgreementRenewingProcessDto;
import ru.astondevs.mycare.service.chain.agreement.renewing.impl.CreatingRenewalInsuranceChainPart;
import ru.astondevs.mycare.service.chain.agreement.renewing.impl.GettingInsuranceChainPart;
import ru.astondevs.mycare.service.chain.agreement.renewing.impl.SavingRenewalInsuranceChainPart;

/**
 * Интерфейс цепочки обработки данных для создания заявки на продление
 * {@linkplain AutoAgreement} договора страхования.
 * <p>
 * Этот интерфейс определяет метод для обработки данных на каждом шаге цепочки.
 *
 * @author Mikhail Snikhovskii
 * @see GettingInsuranceChainPart - 1 шаг
 * @see CreatingRenewalInsuranceChainPart - 2 шаг
 * @see SavingRenewalInsuranceChainPart - 3 шаг
 */
public interface AgreementRenewingChainPart {
    AgreementRenewingProcessDto process(AgreementRenewingProcessDto processDto);
}
