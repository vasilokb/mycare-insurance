package ru.astondevs.mycare.service.impl.chain.insurance;

import ru.astondevs.mycare.service.impl.dto.ApartmentInsuranceProcessDto;

/**
 * Интерфейс для компонентов цепочки создания страхования имущества
 *
 * <p>Этот интерфейс определяет метод {@link #process(ApartmentInsuranceProcessDto)}, который должен быть реализован всеми частями цепочки
 * создания страхования имущества. Метод предназначен для обработки DTO {@link ApartmentInsuranceProcessDto} и выполнения необходимых операций,
 * таких как отображение и сохранение сущностей</p>
 */
public interface PropertyInsuranceCreateChainPart {

    /**
     * Обрабатывает предоставленный {@link ApartmentInsuranceProcessDto}.
     *
     * @param previousData DTO, содержащий данные для обработки
     * @return обновленный {@link ApartmentInsuranceProcessDto} с результатами обработки
     */
    ApartmentInsuranceProcessDto process(ApartmentInsuranceProcessDto previousData);
}
