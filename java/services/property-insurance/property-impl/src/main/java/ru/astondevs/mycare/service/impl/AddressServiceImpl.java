package ru.astondevs.mycare.service.impl;

import java.util.UUID;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;
import ru.astondevs.mycare.dto.AddressDto;
import ru.astondevs.mycare.exception.notfound.AddressNotFoundException;
import ru.astondevs.mycare.mapper.AddressMapper;
import ru.astondevs.mycare.model.entity.Address;
import ru.astondevs.mycare.repository.AddressRepository;
import ru.astondevs.mycare.service.AddressService;
import ru.astondevs.mycare.util.ConstantsUtil;

@Service
@RequiredArgsConstructor
@FieldDefaults(makeFinal = true, level = AccessLevel.PRIVATE)
public class AddressServiceImpl implements AddressService {

    AddressRepository repo;

    AddressMapper addressMapper;

    @Override
    public Address findAddressById(UUID id) {
        return repo.findById(id)
            .orElseThrow(() -> new AddressNotFoundException(
                ConstantsUtil.ADDRESS_NOT_FOUND_WITH_ID.formatted(id)));
    }

    @Override
    public AddressDto save(AddressDto addressDto) {
        Address saved = repo.save(addressMapper.mapToEntity(addressDto));
        return addressMapper.mapToDto(saved);
    }
}
