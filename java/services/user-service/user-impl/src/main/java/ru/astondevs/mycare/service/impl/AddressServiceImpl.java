package ru.astondevs.mycare.service.impl;

import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.astondevs.mycare.dto.address.request.AddressRequestDto;
import ru.astondevs.mycare.dto.address.request.PostAddressRequestDto;
import ru.astondevs.mycare.dto.address.response.AddressResponseDto;
import ru.astondevs.mycare.exception.InvalidAddressIdException;
import ru.astondevs.mycare.exception.InvalidLockStatusException;
import ru.astondevs.mycare.mapper.AddressMapper;
import ru.astondevs.mycare.model.entity.Address;
import ru.astondevs.mycare.repository.AddressRepository;
import ru.astondevs.mycare.service.AddressService;
import ru.astondevs.mycare.starterexceptionhandler.exception.ApplicationException;
import ru.astondevs.mycare.util.ConstantsUtil;

@Service
@RequiredArgsConstructor
public class AddressServiceImpl implements AddressService {

    private final AddressRepository addressRepository;
    private final AddressMapper addressMapper;

    @Transactional
    @Override
    public void deleteAddress(UUID id) {
        if (id == null) {
            throw new InvalidAddressIdException(ConstantsUtil.ADDRESS_INVALID_ID);
        }
        addressRepository.deleteById(id);
    }

    @Override
    public AddressResponseDto addAddress(AddressRequestDto addressRequestDto) {
        Address newAddress = addressMapper.toEntity(addressRequestDto);
        Address savedAddress = addressRepository.save(newAddress);

        return addressMapper.toDto(savedAddress);
    }

    @Override
    public AddressResponseDto updateAddress(PostAddressRequestDto postAddressRequestDto) {
        if (postAddressRequestDto == null) {
            throw new ApplicationException(
                HttpStatus.BAD_REQUEST,
                ConstantsUtil.ADDRESS_NOT_FOUND
            );
        }
        Address newAddress = addressMapper.toEntity(postAddressRequestDto);
        Address savedAddress = addressRepository.save(newAddress);

        return addressMapper.toDto(savedAddress);
    }
}
