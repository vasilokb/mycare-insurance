package ru.astondevs.mycare.service.impl.chain.insurance.impl

import org.junit.jupiter.api.Assertions
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith
import org.mockito.InjectMocks
import org.mockito.Mock
import org.mockito.Mockito
import org.mockito.junit.jupiter.MockitoExtension
import org.mockito.kotlin.any
import org.mockito.kotlin.times
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever
import ru.astondevs.mycare.dto.AddressDto
import ru.astondevs.mycare.mapper.AddressMapper
import ru.astondevs.mycare.model.entity.Address
import ru.astondevs.mycare.repository.AddressRepository
import ru.astondevs.mycare.service.impl.dto.ApartmentInsuranceProcessDto
import java.util.*


/**
 * Модульные тесты для [MapAndSaveAddressChainPart]
 *
 * @author Pavel Zhykhar
 */
@ExtendWith(MockitoExtension::class)
class MapAndSaveAddressChainPartTest {
    @Mock
    private lateinit var repository: AddressRepository

    @Mock
    private lateinit var mapper: AddressMapper

    @InjectMocks
    private lateinit var chainPart: MapAndSaveAddressChainPart

    private lateinit var processDto: ApartmentInsuranceProcessDto
    private lateinit var address: Address

    @BeforeEach
    fun setUp() {
        processDto = ApartmentInsuranceProcessDto(
            individualId = UUID.randomUUID(),
            address = AddressDto()
        )
        address = Address()

        chainPart = MapAndSaveAddressChainPart(
            repository,
            mapper,
        )
    }

    /**
     * Успешное преобразование и сохранение адреса
     */
    @DisplayName("Успешное преобразование и сохранение адреса")
    @Test
    fun testProcessSuccess() {
        whenever(mapper.mapToEntity(any<AddressDto>()))
            .thenReturn(address)
        whenever(repository.save<Address?>(any<Address>()))
            .thenReturn(address)
        whenever(mapper.mapToDto(any<Address>()))
            .thenReturn(
                AddressDto()
            )

        val result = chainPart.process(processDto)

        verify(mapper, Mockito.times(1)).mapToEntity(
            any<AddressDto>(
            )
        )
        verify(repository, times(1)).save<Address>(address)
        verify(mapper, times(1)).mapToDto(address)

        Assertions.assertNotNull(result.address)
    }
}
