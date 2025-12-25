package ru.astondevs.mycare.service.impl.chain.commercial

import ru.astondevs.mycare.service.impl.dto.CommercialInsuranceProcessDto

/**
 * Интерфейс для компонентов цепочки создания страхования предприятий (коммерческая недвижимость)
 *
 *
 * Этот интерфейс определяет метод [.process], который
 * должен быть реализован всеми частями цепочки
 * создания страхования предприятий (коммерческая недвижимость). Метод предназначен для обработки
 * DTO [CommercialInsuranceProcessDto] и выполнения необходимых операций, таких как
 * отображение и сохранение сущностей
 */
interface CommercialInsuranceCreateChainPart {
    /**
     * Обрабатывает предоставленный [CommercialInsuranceProcessDto].
     *
     * @param previousData DTO, содержащий данные для обработки
     * @return обновленный [CommercialInsuranceProcessDto] с результатами обработки
     */
    fun process(previousData: CommercialInsuranceProcessDto): CommercialInsuranceProcessDto
}