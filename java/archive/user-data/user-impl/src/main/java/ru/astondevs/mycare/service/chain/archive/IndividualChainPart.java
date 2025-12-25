package ru.astondevs.mycare.service.chain.archive;

import ru.astondevs.mycare.model.entity.Individual;
import ru.astondevs.mycare.service.chain.dto.PassportProcessDto;
import ru.astondevs.mycare.service.chain.archive.impl.GetIndividualDataChainPart;
import ru.astondevs.mycare.service.chain.archive.impl.IndividualArchiveSaveChainPart;
import ru.astondevs.mycare.service.chain.archive.impl.UpdateIndividualChainPart;

/**
 * Интерфейс, определяющий компонент цепочки обработки данных физ.лица
 *
 * @author Egor Chagorov
 * @see GetIndividualDataChainPart - 1 шаг
 * @see IndividualArchiveSaveChainPart - 2 шаг
 * @see UpdateIndividualChainPart - 3 шаг
 */
public interface IndividualChainPart {

    /**
     * Выполняет обработку данных {@link Individual физ.лица} в рамках цепочки
     *
     * @param previousData объект {@link PassportProcessDto}, содержащий данные для обработки
     * @return объект {@link PassportProcessDto} с результатом обработки
     */
    PassportProcessDto process(PassportProcessDto previousData);
}
