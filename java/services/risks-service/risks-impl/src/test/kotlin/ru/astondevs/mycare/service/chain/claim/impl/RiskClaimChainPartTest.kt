package ru.astondevs.mycare.service.chain.claim.impl

import org.junit.jupiter.api.BeforeAll
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith
import org.mockito.InjectMocks
import org.mockito.Mock
import org.mockito.junit.jupiter.MockitoExtension
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever
import ru.astondevs.mycare.mapper.insuranceclaim.InsuranceClaimMapper
import ru.astondevs.mycare.model.entity.RiskInsuranceClaim
import ru.astondevs.mycare.repository.RiskInsuranceClaimRepository
import ru.astondevs.mycare.service.chain.claim.dto.RiskClaimCreationChainDto
import ru.astondevs.mycare.util.dto.chain.RiskClaimCreationChainDtoUtil
import ru.astondevs.mycare.util.model.RiskInsuranceClaimUtil

/**
 * Класс для тестирования процесса по созданию заявления на выплату
 * В данном классе тестируется изменение заявления в дто
 * @see RiskAgreementChainPart
 *
 * @author Artsiom Karpuk
 */
@ExtendWith(MockitoExtension::class)
class RiskClaimChainPartTest {

    @InjectMocks
    private lateinit var chainPart: RiskClaimChainPart

    @Mock
    private lateinit var claimRepository: RiskInsuranceClaimRepository

    @Mock
    private lateinit var claimMapper: InsuranceClaimMapper

    private lateinit var processDto: RiskClaimCreationChainDto

    companion object{
        private lateinit var savedClaim: RiskInsuranceClaim
        @JvmStatic
        @BeforeAll
        fun init(){
            savedClaim = RiskInsuranceClaimUtil.getInsuranceClaim()

        }
    }

    @BeforeEach
    fun setUp(){
        processDto = RiskClaimCreationChainDtoUtil.getWithRequestDtoAndAgreement()
    }

    /**
     * Метод тестирует корректное изменение дто
     */
    @Test
    @DisplayName("Should return updated processDto if agreement exists")
    fun processShouldUpdateDtoWhenAgreementExist() {
        val claimToSave = RiskInsuranceClaimUtil.getInsuranceClaimWithoutId()

        whenever(claimMapper.toEntity(processDto.requestDto))
            .thenReturn(claimToSave)
        whenever(claimRepository.save(claimToSave)).thenReturn(savedClaim)

        val updatedDto = chainPart.process(processDto)

        assert(savedClaim == updatedDto.claim)
        verify(claimRepository).save(claimToSave)
    }
}