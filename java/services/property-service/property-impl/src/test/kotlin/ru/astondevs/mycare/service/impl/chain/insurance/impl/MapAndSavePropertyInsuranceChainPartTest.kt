package ru.astondevs.mycare.service.impl.chain.insurance.impl

import org.junit.jupiter.api.Assertions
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
import ru.astondevs.mycare.dto.PropertyInsuranceDto
import ru.astondevs.mycare.mapper.PropertyInsuranceMapper
import ru.astondevs.mycare.model.entity.PropertyInsurance
import ru.astondevs.mycare.repository.PropertyInsuranceRepository
import ru.astondevs.mycare.service.impl.dto.ApartmentInsuranceProcessDto
import java.util.UUID

/**
 * Модульные тесты для [MapAndSavePropertyInsuranceChainPart]
 *
 * @author Pavel Zhykhar
 */
@ExtendWith(MockitoExtension::class)
class MapAndSavePropertyInsuranceChainPartTest {
    @Mock
    private lateinit var repository: PropertyInsuranceRepository

    @Mock
    private lateinit var propertyInsuranceMapper: PropertyInsuranceMapper

    @InjectMocks
    private lateinit var chainPart: MapAndSavePropertyInsuranceChainPart

    private lateinit var processDto: ApartmentInsuranceProcessDto
    private lateinit var propertyInsurance: PropertyInsurance

    @BeforeEach
    fun setUp() {
        chainPart = MapAndSavePropertyInsuranceChainPart(
            propertyInsuranceMapper,
            repository
        )

        processDto = ApartmentInsuranceProcessDto(
            individualId = UUID.randomUUID(),
            propertyInsurance = PropertyInsuranceDto(),
        )
        propertyInsurance = PropertyInsurance()
    }

    @DisplayName("Успешное преобразование и сохранение PropertyInsurance")
    @Test
    fun testProcessSuccess() {
        whenever(
            propertyInsuranceMapper.mapToEntity(any<ApartmentInsuranceProcessDto>())
        ).thenReturn(propertyInsurance)
        whenever(repository.save<PropertyInsurance>(any<PropertyInsurance>())).thenReturn(
            propertyInsurance
        )
        whenever(propertyInsuranceMapper.mapToDto(any<PropertyInsurance>())).thenReturn(
            PropertyInsuranceDto()
        )

        val result = chainPart.process(processDto)

        verify(
            propertyInsuranceMapper,
            times(1)
        ).mapToEntity(
            any<ApartmentInsuranceProcessDto>()
        )

        verify(
            repository,
            times(1)
        ).save<PropertyInsurance?>(
            propertyInsurance
        )
        verify(
            propertyInsuranceMapper,
            times(1)
        ).mapToDto(
            propertyInsurance
        )

        Assertions.assertNotNull(result.propertyInsurance)
        Assertions.assertEquals(processDto.individualId, propertyInsurance.individualId)
    }
}
