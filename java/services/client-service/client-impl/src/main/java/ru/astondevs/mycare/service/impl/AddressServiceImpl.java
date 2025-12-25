package ru.astondevs.mycare.service.impl;

import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.astondevs.mycare.dto.address.request.AddressRequestDto;
import ru.astondevs.mycare.dto.address.response.AddressResponseDto;
import ru.astondevs.mycare.exception.ApplicationException;
import ru.astondevs.mycare.mapper.AddressMapper;
import ru.astondevs.mycare.model.entity.Address;
import ru.astondevs.mycare.repository.AddressRepository;
import ru.astondevs.mycare.service.AddressService;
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
            throw new ApplicationException(ConstantsUtil.ADDRESS_INVALID_ID);
        }
        addressRepository.deleteById(id);
    }

    @Override
    public AddressResponseDto addAddress(AddressRequestDto addressRequestDto) {
        if (addressRequestDto == null) {
            throw new ApplicationException(ConstantsUtil.ADDRESS_NOT_FOUND
            );
        }
        Address newAddress = addressMapper.toEntity(addressRequestDto);
        Address savedAddress = addressRepository.save(newAddress);

        return addressMapper.toDto(savedAddress);
    }

    @Override
    public List<AddressResponseDto> getIndividualAddressesByClientId(UUID clientId) {
        List<Address> addresses = addressRepository.getIndividualAddressesByClientId(clientId);
        return addressMapper.toDtoList(addresses);
    }
}
