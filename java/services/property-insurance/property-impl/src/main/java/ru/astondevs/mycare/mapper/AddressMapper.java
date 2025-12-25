package ru.astondevs.mycare.mapper;

import org.mapstruct.Mapper;
import ru.astondevs.mycare.dto.AddressDto;
import ru.astondevs.mycare.model.entity.Address;

/**
 * Маппер для преобразования {@linkplain Address} и {@linkplain AddressDto}
 *
 * @author Filipp Stavcev
 */
@Mapper(componentModel = "spring")
public interface AddressMapper {

    /**
     * Преобразует {@link Address} в {@link AddressDto}
     *
     * @param address объект, который нужно преобразовать
     * @return {@link AddressDto}
     */
    AddressDto mapToDto(Address address);

    /**
     * Преобразует объект {@link AddressDto} в сущность {@link Address}.
     *
     *
     * @param addressDto DTO, содержащий данные об адресе
     * @return объект {@link Address}, созданный на основе данных из DTO
     */
    Address mapToEntity(AddressDto addressDto);
}
