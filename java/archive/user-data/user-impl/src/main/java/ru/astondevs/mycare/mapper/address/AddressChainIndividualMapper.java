package ru.astondevs.mycare.mapper.address;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import ru.astondevs.mycare.dto.address.AddressDto;
import ru.astondevs.mycare.model.entity.Address;
import ru.astondevs.mycare.model.entity.Individual;
import ru.astondevs.mycare.service.chain.individual.IndividualChainPart;

/**
 * Маппер для преобразования {@linkplain AddressDto} и {@linkplain Address}
 *
 * @author Dmitrii Baltashov
 * @see IndividualChainPart
 */
@Mapper(componentModel = "spring")
public interface AddressChainIndividualMapper {

    /**
     * Преобразует {@link AddressDto} в {@link Address}
     *
     * @param addressDto Объект AddressDto для преобразования
     * @return {@link Address}
     */
    @Mapping(target = "individual", ignore = true)
    Address mapToChainEntityWithIndividual(AddressDto addressDto);

    /**
     * Преобразует {@link AddressDto} в {@link Address} и устанавливает {@link Individual физ.лицо}
     *
     * @param addressDto Объект AddressDto для преобразования
     * @param individual Объект Individual, представляющий физ.лицо
     * @return Обновленный объект {@link Address} с установленным физ.лицом
     */
    default Address mapToEntityWithIndividual(AddressDto addressDto, Individual individual) {
        Address address = mapToChainEntityWithIndividual(addressDto);
        address.setIndividual(individual);

        return address;
    }
}
