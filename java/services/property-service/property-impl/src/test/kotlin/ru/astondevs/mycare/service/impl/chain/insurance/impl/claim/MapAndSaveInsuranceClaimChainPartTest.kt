package ru.astondevs.mycare.service.impl.chain.insurance.impl.claim

import org.junit.jupiter.api.Assertions
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith
import org.mockito.InjectMocks
import org.mockito.Mock
import org.mockito.junit.jupiter.MockitoExtension
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever
import ru.astondevs.mycare.dto.InsuranceClaimDto
import ru.astondevs.mycare.mapper.InsuranceClaimMapper
import ru.astondevs.mycare.model.entity.InsuranceClaim
import ru.astondevs.mycare.repository.InsuranceClaimRepository
import ru.astondevs.mycare.service.impl.chain.claims.impl.MapAndSaveInsuranceClaimChainPart
import ru.astondevs.mycare.service.impl.dto.InsuranceClaimCreateProcessDto

@ExtendWith(MockitoExtension::class)
class MapAndSaveInsuranceClaimChainPartTest {
    @Mock
    private lateinit var insuranceClaimRepository: InsuranceClaimRepository

    @Mock
    private lateinit var insuranceClaimMapper: InsuranceClaimMapper

    @InjectMocks
    private lateinit var mapAndSaveInsuranceClaimChainPart: MapAndSaveInsuranceClaimChainPart

    @BeforeEach
    fun setUp() {
        mapAndSaveInsuranceClaimChainPart = MapAndSaveInsuranceClaimChainPart(
            insuranceClaimRepository, insuranceClaimMapper
        )
    }


    @Test
    @DisplayName(
        ("Этот тест проверяет, правильно ли метод process() преобразует," + " сохраняет и обновляет объект InsuranceClaimCreateProcessDto " + "с использованием маппера и репозитория.")
    )
    fun testProcess() {
        val previousData = InsuranceClaimCreateProcessDto(
            insuranceClaim = InsuranceClaimDto()
        )
        val insuranceClaim = InsuranceClaim()
        val mappedInsuranceClaim = InsuranceClaim()
        val expectedData = InsuranceClaimCreateProcessDto(
            insuranceClaim = InsuranceClaimDto()
        )

        whenever(
            insuranceClaimMapper.mapToEntityWithDefaults(
                previousData.insuranceClaim!!
            )
        ).thenReturn(insuranceClaim)
        whenever(
            insuranceClaimRepository.save<InsuranceClaim>(
                insuranceClaim
            )
        ).thenReturn(mappedInsuranceClaim)
        whenever(insuranceClaimMapper.mapToDto(mappedInsuranceClaim)).thenReturn(
            expectedData.insuranceClaim
        )

        val result = mapAndSaveInsuranceClaimChainPart.process(previousData)

        Assertions.assertEquals(expectedData.insuranceClaim, result.insuranceClaim)

        verify(insuranceClaimRepository).save<InsuranceClaim>(insuranceClaim)
        verify(insuranceClaimMapper).mapToEntityWithDefaults(previousData.insuranceClaim!!)
        verify(insuranceClaimMapper).mapToDto(mappedInsuranceClaim)
    }
}
