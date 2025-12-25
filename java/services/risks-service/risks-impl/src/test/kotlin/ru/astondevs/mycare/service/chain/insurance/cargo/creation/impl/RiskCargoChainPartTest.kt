package ru.astondevs.mycare.service.chain.insurance.cargo.creation.impl

import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith
import org.mockito.InjectMocks
import org.mockito.Mock
import org.mockito.junit.jupiter.MockitoExtension
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever
import ru.astondevs.mycare.mapper.insurance.CargoMapper
import ru.astondevs.mycare.repository.CargoRepository
import ru.astondevs.mycare.service.chain.claim.dto.RiskCargoCreationChainDto
import ru.astondevs.mycare.util.dto.chain.RiskCargoCreationChainDtoUtil
import ru.astondevs.mycare.util.model.CargoUtil

@ExtendWith(MockitoExtension::class)
class RiskCargoChainPartTest {

    @Mock
    private lateinit var cargoRepository: CargoRepository

    @Mock
    private lateinit var cargoMapper: CargoMapper

    @InjectMocks
    private lateinit var chainPart: RiskCargoChainPart

    private lateinit var processDto: RiskCargoCreationChainDto

    @BeforeEach
    fun setup() {
        processDto = RiskCargoCreationChainDtoUtil.getSecondDto()
    }

    @Test
    fun processSuccessfully() {
        val cargo = CargoUtil.getCargoWithoutId()
        val savedCargo = CargoUtil.getCargo()

        whenever(cargoMapper.toEntity(processDto.requestDto?.cargoInsurance!!)).thenReturn(
            cargo
        )
        whenever(cargoRepository.save(cargo)).thenReturn(
            savedCargo
        )

        val resultDto = chainPart.process(processDto)

        assert(resultDto.cargo == savedCargo)
        verify(cargoMapper).toEntity(processDto.requestDto?.cargoInsurance!!)
        verify(cargoRepository).save(cargo)
    }
}
