package ru.astondevs.mycare.mapper;

import org.mapstruct.Mapper;
import ru.astondevs.mycare.dto.address.request.AddressRequestDto;
import ru.astondevs.mycare.dto.address.request.PostAddressRequestDto;
import ru.astondevs.mycare.dto.address.response.AddressResponseDto;
import ru.astondevs.mycare.model.entity.Address;

@Mapper(componentModel = "spring")
public interface AddressMapper {
    Address toEntity(AddressRequestDto addressRequestDto);

    AddressResponseDto toDto(Address savedAddress);

    Address toEntity(AddressResponseDto addressPost);

    Address toEntity(PostAddressRequestDto postAddressRequestDto);
}
