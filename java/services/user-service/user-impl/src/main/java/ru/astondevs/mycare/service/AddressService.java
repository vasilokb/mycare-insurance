package ru.astondevs.mycare.service;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.util.UUID;
import ru.astondevs.mycare.dto.address.request.AddressRequestDto;
import ru.astondevs.mycare.dto.address.request.PostAddressRequestDto;
import ru.astondevs.mycare.dto.address.response.AddressResponseDto;

public interface AddressService {

    void deleteAddress(UUID id);

    AddressResponseDto addAddress(AddressRequestDto addressRequestDto);

    AddressResponseDto updateAddress(
        @Valid @NotNull PostAddressRequestDto postAddressRequestDto);
}
