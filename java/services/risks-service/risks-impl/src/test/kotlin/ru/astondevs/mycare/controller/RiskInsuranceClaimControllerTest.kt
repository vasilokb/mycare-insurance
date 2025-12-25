package ru.astondevs.mycare.controller

import com.fasterxml.jackson.databind.ObjectMapper
import java.math.BigDecimal
import java.time.LocalDate
import java.time.LocalDateTime
import java.util.UUID
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Nested
import org.junit.jupiter.api.Test
import org.mockito.Mockito
import org.mockito.kotlin.any
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest
import org.springframework.boot.test.mock.mockito.MockBean
import org.springframework.context.annotation.ComponentScan.Filter
import org.springframework.context.annotation.FilterType
import org.springframework.http.MediaType
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders
import org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath
import org.springframework.test.web.servlet.result.MockMvcResultMatchers.status
import ru.astondevs.mycare.dto.insuranceclaim.ConstructionInstallationRequest
import ru.astondevs.mycare.dto.insuranceclaim.ConstructionInstallationResponse
import ru.astondevs.mycare.dto.insuranceclaim.InsuranceClaimResponse
import ru.astondevs.mycare.model.enums.ClaimStatusType
import ru.astondevs.mycare.service.impl.RiskInsuranceClaimServiceImpl
import ru.astondevs.mycare.starterexceptionhandler.handler.GlobalServletExceptionHandler
import ru.astondevs.mycare.util.constants.MessageConst

/**
 * Модульные тесты для [RiskInsuranceClaimController]
 *
 * @author Aleksandr Bratchin
 */
@WebMvcTest(RiskInsuranceClaimController::class,
    excludeFilters = [
        Filter(
            type = FilterType.ASSIGNABLE_TYPE,
            classes = [GlobalServletExceptionHandler::class]
        )
    ])
class RiskInsuranceClaimControllerTest {

    @Autowired
    private lateinit var mockMvc: MockMvc

    @Autowired
    private lateinit var objectMapper: ObjectMapper

    @MockBean
    private lateinit var service: RiskInsuranceClaimServiceImpl

    @Nested
    @DisplayName("Тесты на получение информации о заявлении на страховую выплату")
    inner class GetInsuranceClaimResponseTests {

        private lateinit var insuranceClaimResponse: InsuranceClaimResponse
        private lateinit var constructionInstallationResponse: ConstructionInstallationResponse

        @BeforeEach
        fun setUp() {
            insuranceClaimResponse = InsuranceClaimResponse(
                claimId = UUID.randomUUID(),
                riskAgreementId = UUID.randomUUID(),
                claimAmount = BigDecimal("10000.0"),
                descriptionOfDamage = "Описание повреждений",
                dateOfIncident = LocalDate.of(2023, 10, 1),
                dateOfClaim = LocalDateTime.of(2023, 10, 2, 10, 0),
                claimStatus = ClaimStatusType.APPROVED,
                reasonForRejection = null,
                documents = emptyList()
            )

            constructionInstallationResponse = ConstructionInstallationResponse(
                claimId = UUID.randomUUID(),
                submissionDate = LocalDateTime.now(),
                message = MessageConst.CONSTRUCTION_INSTALLATION_MESSAGE_SUCCESS
            )
        }

        /**
         * Успешное получение данных о заявлении на страховую выплату.
         *
         * Проверяет корректность возвращаемого JSON-ответа и статус HTTP 200.
         */
        @Test
        @DisplayName("Должен успешно вернуть данные о заявлении на страховую выплату")
        fun shouldReturnInsuranceClaimDetailsSuccessfully() {
            val claimId = insuranceClaimResponse.claimId
            Mockito.`when`(service.getInsuranceClaimResponse(claimId))
                .thenReturn(insuranceClaimResponse)

            mockMvc.perform(
                MockMvcRequestBuilders.get("/api/v1/risks-service/claims/{claimId}", claimId)
                    .contentType(MediaType.APPLICATION_JSON)
            )
                .andExpect(status().isOk)
                .andExpect(jsonPath("$.claimId").value(claimId.toString()))
                .andExpect(jsonPath("$.riskAgreementId").value(insuranceClaimResponse.riskAgreementId.toString()))
                .andExpect(jsonPath("$.claimAmount").value(insuranceClaimResponse.claimAmount.toString()))
                .andExpect(jsonPath("$.descriptionOfDamage").value(insuranceClaimResponse.descriptionOfDamage))
                .andExpect(jsonPath("$.dateOfIncident").value(insuranceClaimResponse.dateOfIncident.toString()))
                .andExpect(jsonPath("$.dateOfClaim").value("2023-10-02T10:00:00"))
                .andExpect(jsonPath("$.claimStatus").value(insuranceClaimResponse.claimStatus.toString()))
                .andExpect(jsonPath("$.reasonForRejection").doesNotExist())
                .andExpect(jsonPath("$.documents").isEmpty)
        }

        @Test
        @DisplayName("Должен успешно создать заявление на получение страховой выплаты" +
                "(строительно-монтажных работы) и вернуть ее ID")
        fun shouldCreateConstructionInstallationInsuranceClaimSuccessfully() {
            Mockito.`when`(service.submitConstructionInstallation(any()))
                .thenReturn(constructionInstallationResponse)

            val constructionInstallationRequest = ConstructionInstallationRequest(
                riskAgreementId = UUID.randomUUID(),
                claimAmount = BigDecimal("10000.0"),
                descriptionOfDamage = "abc",
                dateOfIncident = LocalDate.of(2023, 10, 1),
                documents = emptyList()
            )

            mockMvc.perform(
                MockMvcRequestBuilders
                    .post("/api/v1/risks-service/claims/submit/construction-installation")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(objectMapper.writeValueAsString(constructionInstallationRequest))
            )
                .andExpect(status().isCreated)
                .andExpect(jsonPath("$.claimId")
                .value(constructionInstallationResponse.claimId.toString()))
        }
    }
}
