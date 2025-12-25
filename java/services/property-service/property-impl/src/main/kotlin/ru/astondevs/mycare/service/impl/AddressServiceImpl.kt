package ru.astondevs.mycare.service.impl

import org.springframework.stereotype.Service
import ru.astondevs.mycare.dto.AddressDto
import ru.astondevs.mycare.mapper.AddressMapper
import ru.astondevs.mycare.model.entity.Address
import ru.astondevs.mycare.repository.AddressRepository
import ru.astondevs.mycare.service.AddressService
import ru.astondevs.mycare.starterexceptionhandler.exception.NotFoundException

@Service
class AddressServiceImpl(
    private val addressRepo: AddressRepository,
    private val addressMapper: AddressMapper,
) : AddressService {

    override fun findAddressById(id: java.util.UUID): Address {
        return addressRepo.findById(id)
            .orElseThrow {
                NotFoundException("Address with id: $id is not found.")
            }
    }

    override fun save(addressDto: AddressDto): AddressDto {
        val saved = addressRepo.save(
            addressMapper.mapToEntity(addressDto)
        )
        return addressMapper.mapToDto(saved)
    }
}
