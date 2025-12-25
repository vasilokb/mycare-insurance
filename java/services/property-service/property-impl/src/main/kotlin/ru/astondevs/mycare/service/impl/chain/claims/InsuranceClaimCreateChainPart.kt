package ru.astondevs.mycare.service.impl.chain.claims

import ru.astondevs.mycare.service.impl.dto.InsuranceClaimCreateProcessDto
import ru.astondevs.mycare.model.entity.InsuranceClaim

/**
 * Интерфейс цепочки обработки данных для поиска [InsuranceClaim]
 *
 *
 * Этот интерфейс определяет метод для обработки данных на каждом шаге цепочки создания страховок недвижимости
 *
 *
 * @author Pavel Zhykhar
 */
interface InsuranceClaimCreateChainPart {
    /**
     * Обрабатывает данные для
     *
     * @param previousData Данные, полученные на предыдущем шаге цепочки
     * @return Обновленные данные для следующего шага цепочки
     */
    fun process(previousData: InsuranceClaimCreateProcessDto): InsuranceClaimCreateProcessDto
}
