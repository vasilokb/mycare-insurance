package ru.astondevs.mycare.service.impl.chain.build

import ru.astondevs.mycare.service.impl.dto.BuildingInsuranceProcessDto


/**
 * Интерфейс для компонентов цепочки создания страхования имущества предприятий (здание)
 *
 *
 * Этот интерфейс определяет метод [.process],
 * который должен быть реализован всеми частями цепочки
 * создания страхования имущества. Метод предназначен для обработки DTO [ ] и выполнения необходимых
 * операций, таких как отображение и сохранение сущностей
 */
interface BuildingPropertyInsuranceCreateChainPart {
    /**
     * Обрабатывает предоставленный [BuildingInsuranceProcessDto].
     *
     * @param previousData DTO, содержащий данные для обработки
     * @return обновленный [BuildingInsuranceProcessDto]
     * с результатами обработки
     */
    fun process(previousData: BuildingInsuranceProcessDto): BuildingInsuranceProcessDto
}
