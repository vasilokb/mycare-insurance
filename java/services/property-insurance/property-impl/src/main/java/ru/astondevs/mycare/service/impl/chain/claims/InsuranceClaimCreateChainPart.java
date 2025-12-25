package ru.astondevs.mycare.service.impl.chain.claims;

import ru.astondevs.mycare.model.entity.InsuranceClaim;
import ru.astondevs.mycare.service.impl.dto.InsuranceClaimCreateProcessDto;

/**
 * Интерфейс цепочки обработки данных для поиска {@linkplain InsuranceClaim}
 * <p>
 * Этот интерфейс определяет метод для обработки данных на каждом шаге цепочки создания страховок недвижимости
 * </p>
 *
 * @author Pavel Zhykhar
 */
public interface InsuranceClaimCreateChainPart {

    /**
     * Обрабатывает данные для
     *
     * @param previousData Данные, полученные на предыдущем шаге цепочки
     * @return Обновленные данные для следующего шага цепочки
     */
    InsuranceClaimCreateProcessDto process(InsuranceClaimCreateProcessDto previousData);
}
