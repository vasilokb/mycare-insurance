package ru.astondevs.mycare.service

import ru.astondevs.mycare.dto.AddressDto
import ru.astondevs.mycare.model.entity.Address
import java.util.*

interface AddressService {
    fun findAddressById(id: UUID): Address

    fun save(addressDto: AddressDto): AddressDto
}
