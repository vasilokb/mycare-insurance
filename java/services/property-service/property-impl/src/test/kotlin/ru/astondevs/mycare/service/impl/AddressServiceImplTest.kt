package ru.astondevs.mycare.service.impl

import org.junit.jupiter.api.Assertions
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith
import org.mockito.InjectMocks
import org.mockito.Mock
import org.mockito.junit.jupiter.MockitoExtension
import org.mockito.kotlin.any
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever
import ru.astondevs.mycare.dto.AddressDto
import ru.astondevs.mycare.mapper.AddressMapperImpl
import ru.astondevs.mycare.model.entity.Address
import ru.astondevs.mycare.repository.AddressRepository
import ru.astondevs.mycare.starterexceptionhandler.exception.NotFoundException
import java.util.Optional
import java.util.UUID

@ExtendWith(MockitoExtension::class)
class AddressServiceImplTest {
    @Mock
    private lateinit var addressRepository: AddressRepository

    @InjectMocks
    private lateinit var addressService: AddressServiceImpl
    @Mock
    private lateinit var addressMapper: AddressMapperImpl

    private lateinit var addressId: UUID
    private lateinit var address: Address
    private lateinit var addressDto: AddressDto

    @BeforeEach
    fun setUp() {
        addressId = UUID.randomUUID()
        address = Address()
        addressMapper = AddressMapperImpl()
        addressDto = AddressDto(
            UUID.randomUUID(),
            "Россия",
            "Московская область",
            "Ленинский район",
            "Москва",
            "Тверская",
            "10",
            "1",
            "45"
        )

        addressService = AddressServiceImpl(addressRepository, addressMapper)
    }

    @Test
    @DisplayName("Успешное нахождение адреса по id")
    fun findAddressById_ShouldReturnAddress_WhenAddressExists() {
        whenever(addressRepository.findById(addressId)).thenReturn(
            Optional.of(address)
        )

        val result = addressService.findAddressById(addressId)

        Assertions.assertNotNull(result)
        Assertions.assertEquals(address, result)
        verify(addressRepository).findById(addressId)
    }

    @Test
    @DisplayName("Исключение NotFoundException, если адрес не найден.")
    fun findAddressById_ShouldThrowNotFoundException_WhenAddressDoesNotExist() {
        whenever(addressRepository.findById(addressId)).thenReturn(
            Optional.empty()
        )

        Assertions.assertThrows(NotFoundException::class.java) {
            addressService.findAddressById(
                addressId
            )
        }

        verify(addressRepository).findById(addressId)
    }

    @Test
    @DisplayName("Сохранение нового адреса и возврат соответствующего AddressDto")
    fun save_ShouldReturnSavedAddressDto() {
        val address = addressMapper.mapToEntity(addressDto)

        whenever(
            addressRepository.save(
                any<Address>()
            )
        ).thenReturn(address)

        val result = addressService.save(addressDto)

        Assertions.assertNotNull(result)
        Assertions.assertEquals(addressDto.addressId, result.addressId)
        Assertions.assertEquals(addressDto.country, result.country)
        Assertions.assertEquals(addressDto.city, result.city)
        Assertions.assertEquals(addressDto.street, result.street)
        Assertions.assertEquals(addressDto.houseNumber, result.houseNumber)
        verify(addressRepository).save<Address?>(
            any<Address>()
        )
    }
}
