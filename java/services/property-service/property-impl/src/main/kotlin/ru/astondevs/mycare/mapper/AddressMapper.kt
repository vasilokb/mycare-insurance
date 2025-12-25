package ru.astondevs.mycare.mapper

import org.mapstruct.Mapper
import ru.astondevs.mycare.dto.AddressDto
import ru.astondevs.mycare.model.entity.Address

/**
 * Маппер для преобразования [Address] и [AddressDto]
 *
 * @author Filipp Stavcev
 */
@Mapper(componentModel = "spring")
interface AddressMapper {
    /**
     * Преобразует [Address] в [AddressDto]
     *
     * @param address объект, который нужно преобразовать
     * @return [AddressDto]
     */
    fun mapToDto(address: Address): AddressDto

    /**
     * Преобразует объект [AddressDto] в сущность [Address].
     *
     *
     * @param addressDto DTO, содержащий данные об адресе
     * @return объект [Address], созданный на основе данных из DTO
     */
    fun mapToEntity(addressDto: AddressDto): Address
}
