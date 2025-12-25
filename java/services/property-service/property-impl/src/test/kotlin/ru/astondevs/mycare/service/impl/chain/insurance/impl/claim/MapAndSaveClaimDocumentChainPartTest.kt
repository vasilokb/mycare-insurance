package ru.astondevs.mycare.service.impl.chain.insurance.impl.claim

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
import ru.astondevs.mycare.dto.ClaimDocumentDto
import ru.astondevs.mycare.dto.InsuranceClaimDto
import ru.astondevs.mycare.mapper.ClaimDocumentMapper
import ru.astondevs.mycare.mapper.InsuranceClaimMapper
import ru.astondevs.mycare.model.entity.ClaimDocument
import ru.astondevs.mycare.model.entity.InsuranceClaim
import ru.astondevs.mycare.model.enums.DocumentType
import ru.astondevs.mycare.repository.ClaimDocumentRepository
import ru.astondevs.mycare.service.impl.chain.claims.impl.MapAndSaveClaimDocumentChainPart
import ru.astondevs.mycare.service.impl.dto.InsuranceClaimCreateProcessDto
import java.time.LocalDateTime
import java.util.UUID

@ExtendWith(MockitoExtension::class)
class MapAndSaveClaimDocumentChainPartTest {
    @Mock
    private lateinit var claimDocumentRepository: ClaimDocumentRepository
    @Mock
    private lateinit var claimDocumentMapper: ClaimDocumentMapper

    @Mock
    private lateinit var insuranceMapper: InsuranceClaimMapper

    @InjectMocks
    private lateinit var mapAndSaveInsuranceClaimChainPart: MapAndSaveClaimDocumentChainPart
    private lateinit var claimDocumentDto: ClaimDocumentDto


    @BeforeEach
    fun setUp() {
        mapAndSaveInsuranceClaimChainPart = MapAndSaveClaimDocumentChainPart(
            claimDocumentRepository, claimDocumentMapper, insuranceMapper
        )

        claimDocumentDto = ClaimDocumentDto(
            UUID.randomUUID(),
            UUID.randomUUID(),
            DocumentType.PHOTOGRAPH,
            "Test Document",
            "http://example.com/document.pdf",
            LocalDateTime.now()
        )
    }

    @Test
    @DisplayName(
        ("Этот тест гарантирует, что process() правильно преобразует объект ClaimDocument,"
                + " связывает его с InsuranceClaim, сохраняет в репозитории и возвращает"
                + " входные данные без изменений.")
    )
    fun testProcess() {
        val previousData = InsuranceClaimCreateProcessDto(
            insuranceClaim = InsuranceClaimDto()
        )
        val insuranceClaimDto = InsuranceClaimDto()

        whenever(claimDocumentMapper.mapToEntity(any())).thenReturn(ClaimDocument())
        whenever(insuranceMapper.mapToEntityWithDefaults(any())).thenReturn(InsuranceClaim())

        previousData.claimDocument = claimDocumentDto
        previousData.insuranceClaim = insuranceClaimDto

        val result = mapAndSaveInsuranceClaimChainPart.process(
            previousData
        )

        Assertions.assertEquals(previousData, result)

        verify(claimDocumentRepository)
            .save<ClaimDocument?>(any<ClaimDocument>())
    }
}
