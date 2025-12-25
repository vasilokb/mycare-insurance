package ru.astondevs.mycare.service.chain.claim.impl

import org.junit.jupiter.api.*
import org.junit.jupiter.api.extension.ExtendWith
import org.mockito.InjectMocks
import org.mockito.Mock
import org.mockito.Mockito.`when`
import org.mockito.junit.jupiter.MockitoExtension
import org.mockito.kotlin.any
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever
import ru.astondevs.mycare.exception.AgreementNotFoundException
import ru.astondevs.mycare.model.entity.RiskAgreement
import ru.astondevs.mycare.repository.RiskAgreementRepository
import ru.astondevs.mycare.service.chain.claim.dto.RiskClaimCreationChainDto
import ru.astondevs.mycare.util.dto.chain.RiskClaimCreationChainDtoUtil
import ru.astondevs.mycare.util.model.RiskAgreementUtil
import java.util.*

/**
 * Класс для тестирования процесса по созданию заявления на выплату
 * В данном классе тестируется изменение договора в дто
 * @see RiskAgreementChainPart
 *
 * @author Artsiom Karpuk
 */
@ExtendWith(MockitoExtension::class)
class RiskAgreementChainPartTest {

    @InjectMocks
    private lateinit var chainPart: RiskAgreementChainPart

    @Mock
    private lateinit var agreementRepository: RiskAgreementRepository

    private lateinit var processDto: RiskClaimCreationChainDto

    companion object {
        private lateinit var riskAgreement: RiskAgreement

        @JvmStatic
        @BeforeAll
        fun init() {
            riskAgreement = RiskAgreementUtil.getAgreement()

        }
    }

    @BeforeEach
    fun setUp() {
        processDto = RiskClaimCreationChainDtoUtil.getWithRequestDto()
    }

    /**
     * Метод тестирует корректное изменение дто
     */
    @Test
    @DisplayName("Should return updated processDto if agreement exists")
    fun processShouldUpdateDtoWhenAgreementExist() {
        val riskAgreementId = processDto.requestDto?.riskAgreementId

        whenever(agreementRepository.findById(riskAgreementId!!))
            .thenReturn(Optional.of(riskAgreement))

        val updatedDto = chainPart.process(processDto)

        assert(riskAgreement == updatedDto.agreement)
        verify(agreementRepository).findById(riskAgreementId)
    }

    /**
     * Метод тестирует случай, когда id договора не найден
     */
    @Test
    @DisplayName("Should throw AgreementNotFoundException if agreement does not exist")
    fun processThrowsNotFoundIfAgreementDoesNotExist() {

        `when`(agreementRepository.findById(any())).thenReturn(Optional.empty())
        assertThrows<AgreementNotFoundException> {
            chainPart.process(processDto)
        }

        verify(agreementRepository).findById(processDto.requestDto?.riskAgreementId!!)
    }

    @Test
    fun processShouldThrowNPEWhenRequestDtoIsNull() {
        processDto.requestDto = null

        assertThrows<NullPointerException> {
            chainPart.process(processDto)
        }
    }
}