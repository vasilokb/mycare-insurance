package ru.astondevs.mycare.mapper.address;

import org.mapstruct.Mapper;
import ru.astondevs.mycare.dto.address.AddressCreateDto;
import ru.astondevs.mycare.dto.address.AddressDto;
import ru.astondevs.mycare.dto.address.AddressToCreateDto;
import ru.astondevs.mycare.dto.address.AddressUpdateDto;
import ru.astondevs.mycare.model.entity.Address;
import ru.astondevs.mycare.service.chain.address.AddressUpdateChainPart;

/**
 * Маппер для преобразования {@linkplain AddressDto} и {@linkplain Address}
 *
 * @author Filipp Stavcev
 * @see AddressUpdateChainPart
 */
@Mapper(componentModel = "spring")
public interface AddressMapper {

    /**
     * Преобразует DTO объекта адреса в сущность для создания
     *
     * @param addressToCreateDto Объект DTO с информацией о создаваемом адресе
     * @return Сущность адреса, готовая для сохранения в базу данных
     */
    Address mapToCreateEntity(AddressToCreateDto addressToCreateDto);

    /**
     * Преобразует DTO объекта адреса в сущность для обновления
     *
     * @param addressUpdateDto Объект DTO с информацией об обновляемом адресе
     * @return Сущность адреса, готовая для обновления в базе данных
     */
    Address mapToUpdateEntity(AddressUpdateDto addressUpdateDto);

    /**
     * Преобразует сущность адреса в DTO
     *
     * @param address Сущность для преобразования
     * @return DTO с информацией об адресе
     */
    AddressCreateDto mapToDto(Address address);
}
