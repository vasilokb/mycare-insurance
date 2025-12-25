package ru.astondevs.mycare.service.impl.chain.сommercial;

import ru.astondevs.mycare.service.impl.dto.CommercialInsuranceProcessDto;

/**
 * Интерфейс для компонентов цепочки создания страхования предприятий (коммерческая недвижимость)
 *
 * <p>Этот интерфейс определяет метод {@link #process(CommercialInsuranceProcessDto)}, который
 * должен быть реализован всеми частями цепочки
 * создания страхования предприятий (коммерческая недвижимость). Метод предназначен для обработки
 * DTO {@link CommercialInsuranceProcessDto} и выполнения необходимых операций, таких как
 * отображение и сохранение сущностей</p>
 */
public interface CommercialInsuranceCreateChainPart {

    /**
     * Обрабатывает предоставленный {@link CommercialInsuranceProcessDto}.
     *
     * @param previousData DTO, содержащий данные для обработки
     * @return обновленный {@link CommercialInsuranceProcessDto} с результатами обработки
     */
    CommercialInsuranceProcessDto process(CommercialInsuranceProcessDto previousData);
}