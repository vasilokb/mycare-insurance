package ru.astondevs.mycare.mapper.phone;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import ru.astondevs.mycare.dto.phone.PhoneToCreateDto;
import ru.astondevs.mycare.model.entity.Individual;
import ru.astondevs.mycare.model.entity.Phone;
import ru.astondevs.mycare.service.chain.individual.IndividualChainPart;

/**
 * Маппер для преобразования {@linkplain Phone} и {@linkplain PhoneToCreateDto}
 *
 * @author Dmitrii Baltashov
 * @see IndividualChainPart
 */
@Mapper(componentModel = "spring")
public interface PhoneIndividualChainMapper {

    /**
     * Преобразует {@link PhoneToCreateDto} в {@link Phone}
     *
     * @param phoneToCreateDto Объект PhoneDto для преобразования
     * @return {@link Phone}
     */
    @Mapping(target = "individual", ignore = true)
    Phone mapToIndividualChainEntity(PhoneToCreateDto phoneToCreateDto);

    /**
     * Устанавливает дополнительные поля в объект {@link Phone}
     *
     * @param phone Объект Phone для установки данных
     * @param individual Объект Individual, представляющий физ.лицо
     * @return Обновленный {@link Phone}
     */
    default Phone setAdditionalFields(Phone phone, Individual individual) {
        phone.setIndividual(individual);
        return phone;
    }
}
