package ru.astondevs.mycare.service.chain.insurance.construction.creation

import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith
import org.mockito.InjectMocks
import org.mockito.Mock
import org.mockito.junit.jupiter.MockitoExtension
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever
import ru.astondevs.mycare.mapper.insurance.ConstructionInstallationDtoMapper
import ru.astondevs.mycare.repository.ConstructionInstallationRepository
import ru.astondevs.mycare.service.chain.claim.dto.RiskConstructionCreationChainDto
import ru.astondevs.mycare.service.chain.insurance.construction.creation.impl.RiskConstructionChainPart
import ru.astondevs.mycare.util.dto.chain.RiskConstructionCreationChainDtoUtil
import ru.astondevs.mycare.util.model.ConstructionInstallationUtil

@ExtendWith(MockitoExtension::class)
class RiskConstuctionChainPartTest {
    @Mock
    private lateinit var ConstructionRepository: ConstructionInstallationRepository

    @Mock
    private lateinit var ConstructionMapper: ConstructionInstallationDtoMapper

    @InjectMocks
    private lateinit var chainPart: RiskConstructionChainPart

    private lateinit var processDto: RiskConstructionCreationChainDto

    @BeforeEach
    fun setup() {
        processDto = RiskConstructionCreationChainDtoUtil.getSecondDto()
    }

    @Test
    fun processSuccessfully() {
        val construction = ConstructionInstallationUtil.getConstructionInstallationWithoutId()
        val savedConstruction = ConstructionInstallationUtil.getConstructionInstallation()

        whenever(ConstructionMapper.toEntity(processDto.requestDto?.constructionInstallation!!)).thenReturn(
            construction
        )
        whenever(ConstructionRepository.save(construction)).thenReturn(
            savedConstruction
        )

        val resultDto = chainPart.process(processDto)

        assert(resultDto.constructionInstallation == savedConstruction)
        verify(ConstructionMapper).toEntity(processDto.requestDto?.constructionInstallation!!)
        verify(ConstructionRepository).save(construction)
    }
}