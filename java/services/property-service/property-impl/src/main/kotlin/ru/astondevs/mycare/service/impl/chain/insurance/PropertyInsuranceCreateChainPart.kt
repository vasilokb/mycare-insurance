package ru.astondevs.mycare.service.impl.chain.insurance

import ru.astondevs.mycare.service.impl.dto.ApartmentInsuranceProcessDto

/**
 * Интерфейс для компонентов цепочки создания страхования имущества
 *
 *
 * Этот интерфейс определяет метод [.process], который должен быть реализован всеми частями цепочки
 * создания страхования имущества. Метод предназначен для обработки DTO [ApartmentInsuranceProcessDto] и выполнения необходимых операций,
 * таких как отображение и сохранение сущностей
 */
interface PropertyInsuranceCreateChainPart {
    /**
     * Обрабатывает предоставленный [ApartmentInsuranceProcessDto].
     *
     * @param previousData DTO, содержащий данные для обработки
     * @return обновленный [ApartmentInsuranceProcessDto] с результатами обработки
     */
    fun process(previousData: ApartmentInsuranceProcessDto): ApartmentInsuranceProcessDto
}
