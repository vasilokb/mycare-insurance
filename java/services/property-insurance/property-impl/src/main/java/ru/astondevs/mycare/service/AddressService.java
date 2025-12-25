package ru.astondevs.mycare.service;

import java.util.UUID;
import ru.astondevs.mycare.dto.AddressDto;
import ru.astondevs.mycare.model.entity.Address;

public interface AddressService {

    Address findAddressById(UUID id);

    AddressDto save(AddressDto addressDto);
}
