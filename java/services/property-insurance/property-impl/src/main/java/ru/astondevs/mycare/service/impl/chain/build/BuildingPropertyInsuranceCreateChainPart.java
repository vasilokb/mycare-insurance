package ru.astondevs.mycare.service.impl.chain.build;


import ru.astondevs.mycare.service.impl.dto.BuildingInsuranceProcessDto;

/**
 * Интерфейс для компонентов цепочки создания страхования имущества предприятий (здание)
 *
 * <p>Этот интерфейс определяет метод {@link #process(BuildingInsuranceProcessDto)},
 * который должен быть реализован всеми частями цепочки
 * создания страхования имущества. Метод предназначен для обработки DTO {@link
 * BuildingInsuranceProcessDto} и выполнения необходимых
 * операций, таких как отображение и сохранение сущностей</p>
 */
public interface BuildingPropertyInsuranceCreateChainPart {

    /**
     * Обрабатывает предоставленный {@link BuildingInsuranceProcessDto}.
     *
     * @param previousData DTO, содержащий данные для обработки
     * @return обновленный {@link BuildingInsuranceProcessDto}
     * с результатами обработки
     */
    BuildingInsuranceProcessDto process(BuildingInsuranceProcessDto previousData);

}
