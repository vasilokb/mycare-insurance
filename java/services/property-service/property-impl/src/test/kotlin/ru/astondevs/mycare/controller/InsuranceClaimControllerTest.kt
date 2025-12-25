package ru.astondevs.mycare.controller

import com.fasterxml.jackson.databind.ObjectMapper
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test
import org.mockito.kotlin.any
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest
import org.springframework.boot.test.mock.mockito.MockBean
import org.springframework.http.MediaType
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders
import org.springframework.test.web.servlet.result.MockMvcResultMatchers
import ru.astondevs.mycare.dto.InsuranceClaimDto
import ru.astondevs.mycare.dto.request.ClaimDocumentRequest
import ru.astondevs.mycare.dto.request.InsuranceClaimRequest
import ru.astondevs.mycare.model.enums.DocumentType
import ru.astondevs.mycare.model.enums.InsuranceStatus
import ru.astondevs.mycare.service.impl.InsuranceClaimServiceImpl
import java.math.BigDecimal
import java.time.LocalDate
import java.util.UUID

/**
 * Модульные тесты для [InsuranceClaimController]
 *
 * @author Pavel Zhykhar
 */
@WebMvcTest(InsuranceClaimController::class)
@AutoConfigureMockMvc(addFilters = false)
class InsuranceClaimControllerTest {
    @Autowired
    private lateinit var mockMvc: MockMvc

    @MockBean
    private lateinit var service: InsuranceClaimServiceImpl

    @Autowired
    private lateinit var objectMapper: ObjectMapper

    @DisplayName("Успешное создание заявки на страховую выплату для коммерческой недвижимости")
    @Test
    @Throws(
        Exception::class
    )
    fun testCreateCommercialProperty() {
        val documentRequest: ClaimDocumentRequest? = ClaimDocumentRequest(
            documentType = DocumentType.PHOTOGRAPH,
            documentName = "Damage Photo",
            documentUrl = "http://example.com/photo.jpg",
        )

        val request = InsuranceClaimRequest(
            propertyAgreementId = UUID.randomUUID(),
            claimAmount = BigDecimal.valueOf(10000),
            descriptionOfDamage = "Повреждения крыши",
            dateOfIncident = LocalDate.of(2024, 9, 25),
            documents = documentRequest
        )

        val claimId = UUID.randomUUID()
        val responseDto: InsuranceClaimDto? = InsuranceClaimDto(
            claimId = claimId,
            propertyAgreementId = request.propertyAgreementId,
            claimAmount = request.claimAmount,
            descriptionOfDamage = request.descriptionOfDamage,
            dateOfIncident = request.dateOfIncident,
            dateOfClaim = LocalDate.now().atStartOfDay(),
            claimStatus = InsuranceStatus.PENDING
        )

        whenever(
            service.create(
                any<InsuranceClaimRequest>()
            )
        ).thenReturn(responseDto)

        mockMvc.perform(
            MockMvcRequestBuilders.post("/api/v1/property-service/claims/submit-commercial-property")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request))
        )
            .andExpect(MockMvcResultMatchers.status().isOk()) // ожидаем 200 OK
            .andExpect(MockMvcResultMatchers.jsonPath("$").value(claimId.toString()))

        verify(service).create(any<InsuranceClaimRequest>())
    }
}
