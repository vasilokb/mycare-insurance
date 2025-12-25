package ru.astondevs.mycare.service.impl.chain.insurance.impl

import org.junit.jupiter.api.Assertions.assertNotNull
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith
import org.mockito.InjectMocks
import org.mockito.Mock
import org.mockito.junit.jupiter.MockitoExtension
import org.mockito.kotlin.any
import org.mockito.kotlin.times
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever
import ru.astondevs.mycare.dto.ApartmentPropertyDto
import ru.astondevs.mycare.mapper.PropertyMapper
import ru.astondevs.mycare.model.entity.Property
import ru.astondevs.mycare.repository.PropertyRepository
import ru.astondevs.mycare.service.impl.dto.ApartmentInsuranceProcessDto

/**
 * Модульные тесты для [MapAndSaveApartmentChainPart]
 *
 * @author Pavel Zhykhar
 */
@ExtendWith(MockitoExtension::class)
class MapAndSaveApartmentChainPartTest {
    @Mock
    private lateinit var repository: PropertyRepository

    @Mock
    private lateinit var mapper: PropertyMapper

    @InjectMocks
    private lateinit var chainPart: MapAndSaveApartmentChainPart

    private lateinit var processDto: ApartmentInsuranceProcessDto
    private lateinit var property: Property

    @BeforeEach
    fun setUp() {
        processDto = ApartmentInsuranceProcessDto(
            apartmentParameters = ApartmentPropertyDto()
        )

        property = Property()
    }

    /**
     * Успешное преобразование и сохранение Property
     */
    @DisplayName("Успешное преобразование и сохранение Property")
    @Test
    fun testProcessSuccess() {
        whenever(
            mapper.mapToEntity(
                any<ApartmentPropertyDto>(
                )
            )
        ).thenReturn(property)
        whenever(
            repository.save<Property>(
                any<Property>(
                )
            )
        ).thenReturn(property)
        whenever(
            mapper.mapToApartmentDto(
                any<Property>(
                )
            )
        ).thenReturn(ApartmentPropertyDto())

        val result = chainPart.process(processDto)

        verify(mapper, times(1)).mapToEntity(
            any<ApartmentPropertyDto>(
            )
        )
        verify(repository, times(1)).save<Property>(property)
        verify(mapper, times(1)).mapToApartmentDto(property)

        assertNotNull(result.apartmentParameters)
    }
}
