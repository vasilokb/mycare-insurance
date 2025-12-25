package ru.astondevs.mycare.service.chain.claim.impl

import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith
import org.mockito.InjectMocks
import org.mockito.Mock
import org.mockito.junit.jupiter.MockitoExtension
import org.mockito.kotlin.any
import org.mockito.kotlin.times
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever
import ru.astondevs.mycare.dto.insuranceclaim.InsuranceClaimCargoCreationRequest
import ru.astondevs.mycare.mapper.insuranceclaim.ClaimDocumentMapper
import ru.astondevs.mycare.model.entity.ClaimDocument
import ru.astondevs.mycare.repository.ClaimDocumentRepository
import ru.astondevs.mycare.service.chain.claim.dto.RiskClaimCreationChainDto
import ru.astondevs.mycare.util.dto.chain.RiskClaimCreationChainDtoUtil
import ru.astondevs.mycare.util.model.ClaimDocumentUtil

@ExtendWith(MockitoExtension::class)
class RiskClaimDocumentChainPartTest {
    @InjectMocks
    private lateinit var chainPart: RiskClaimDocumentChainPart

    @Mock
    private lateinit var claimDocumentRepository: ClaimDocumentRepository

    @Mock
    private lateinit var claimDocumentMapper: ClaimDocumentMapper

    private lateinit var processDto: RiskClaimCreationChainDto

    @BeforeEach
    fun setUp() {
        processDto = RiskClaimCreationChainDtoUtil.getWithoutDocuments()
    }

    @Test
    fun processSuccessfully() {
        val documents = processDto.requestDto?.documents!!
        val expectedDocuments = documents.map { request ->
            ClaimDocumentUtil.getClaimDocument()
        }

        whenever(claimDocumentMapper.toEntity(any())).thenAnswer { invocation ->
            invocation.getArgument<InsuranceClaimCargoCreationRequest.ClaimDocumentRequest>(0)
            ClaimDocumentUtil.getClaimDocument()
        }

        whenever(claimDocumentRepository.saveAll(any<List<ClaimDocument>>())).thenReturn(
            expectedDocuments
        )

        val result = chainPart.process(processDto)

        assert(result.claimDocuments?.size == documents.size)
        verify(claimDocumentMapper, times(documents.size)).toEntity(any())
        verify(claimDocumentRepository).saveAll(any<List<ClaimDocument>>())
    }
}