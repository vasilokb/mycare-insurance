package ru.astondevs.mycare.service.chain.office.creation;

import ru.astondevs.mycare.service.chain.office.creation.dto.OfficeCreationProcessDto;
import ru.astondevs.mycare.model.entity.Office;
import ru.astondevs.mycare.service.chain.office.creation.impl.GettingCityChainPart;
import ru.astondevs.mycare.service.chain.office.creation.impl.CreatingOfficeChainPart;

/**
 * Интерфейс цепочки обработки данных для внесения нового {@linkplain Office} офиса в БД.
 * <p>
 * Этот интерфейс определяет метод для обработки данных на каждом шаге цепочки внесения нового
 * офиса.
 *
 * @author Zolin Egor
 * @see GettingCityChainPart - 1 шаг
 * @see CreatingOfficeChainPart - 2 шаг
 */
public interface OfficeCreationChainPart {

    /**
     * Обрабатывает данные для внесения нового офиса на текущем шаге цепочки
     *
     * @param processDto Данные, полученные на предыдущем шаге цепочки
     * @return Обновленные данные для следующего шага цепочки
     */
    OfficeCreationProcessDto process(OfficeCreationProcessDto processDto);
}
