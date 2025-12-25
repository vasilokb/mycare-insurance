package ru.astondevs.mycare.controller

import com.fasterxml.jackson.databind.ObjectMapper
import java.util.UUID
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Nested
import org.junit.jupiter.api.Test
import org.mockito.kotlin.whenever
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest
import org.springframework.context.annotation.ComponentScan.Filter
import org.springframework.context.annotation.FilterType
import org.springframework.boot.test.mock.mockito.MockBean
import org.springframework.http.MediaType
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders
import org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath
import org.springframework.test.web.servlet.result.MockMvcResultMatchers.status
import ru.astondevs.mycare.dto.riskagreement.RiskAgreementResponseDto
import ru.astondevs.mycare.service.RiskAgreementService
import ru.astondevs.mycare.starterexceptionhandler.handler.GlobalServletExceptionHandler
import ru.astondevs.mycare.util.ConstantUtil
import ru.astondevs.mycare.util.constants.MessageConst
import ru.astondevs.mycare.util.dto.request.InsuranceClaimReviewRequestDtoUtil
import ru.astondevs.mycare.util.dto.response.InsuranceClaimReviewResponseDtoUtil


/**
 * Модульные тесты для [RiskAgreementController]
 *
 * @author Aleksandr Bratchin
 */
@WebMvcTest(
    controllers = [RiskAgreementController::class],
    excludeFilters = [
        Filter(
            type = FilterType.ASSIGNABLE_TYPE,
            classes = [GlobalServletExceptionHandler::class]
        )
    ]
)
class RiskAgreementControllerTest {

    @Autowired
    private lateinit var mockMvc: MockMvc

    @MockBean
    private lateinit var service: RiskAgreementService

    private lateinit var riskInsuranceId: UUID
    private lateinit var riskAgreementId: UUID
    private lateinit var riskClaimId: UUID
    private lateinit var riskAgreementResponseDto: RiskAgreementResponseDto

    @BeforeEach
    fun setUp() {
        riskInsuranceId = UUID.randomUUID()
        riskAgreementResponseDto = RiskAgreementResponseDto(riskInsuranceId)
        riskAgreementId = ConstantUtil.AGREEMENT_ID
        riskClaimId = ConstantUtil.CLAIM_ID
    }

    @Nested
    @DisplayName("Тесты на создание договора страхования")
    inner class CreateRiskAgreementTests {

        /**
         * Успешное создание договора страхования.
         *
         * Проверяет статус HTTP 201 и возвращаемый UUID договора.
         */
        @Test
        @DisplayName("Должен успешно создать договор страхования и вернуть его ID")
        fun shouldCreateRiskAgreementSuccessfully() {
            whenever(service.createRiskAgreement(riskInsuranceId)).thenReturn(riskAgreementResponseDto)

            mockMvc.perform(
                MockMvcRequestBuilders.post("/api/v1/risks-service/risk-agreement/" +
                        "construction-installation/{riskInsuranceId}", riskInsuranceId)
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(ObjectMapper().writeValueAsString(riskInsuranceId))
            )
                .andExpect(status().isCreated)
                .andExpect(jsonPath("$.riskAgreementId").value(riskAgreementResponseDto.riskAgreementId.toString()))
        }

        @Test
        @DisplayName("Рассмотрение договора происходит успешно")
        fun insuranceClaimReviewFinishesSuccessfully(){
            val request =
                InsuranceClaimReviewRequestDtoUtil.getInsuranceClaimReviewRequestDtoUtil()
            val response =
                InsuranceClaimReviewResponseDtoUtil.getInsuranceClaimReviewResponseDto()


            whenever(service.reviewInsuranceClaim(riskAgreementId, riskClaimId, request))
                .thenReturn(response)

            val om = ObjectMapper()
            // support Java 8 date time APIs
            om.registerModule(JavaTimeModule())

            mockMvc.perform(
                MockMvcRequestBuilders.put("/api/v1/risks-service/risk-agreement/" +
                        "construction-installation/agreements/{riskAgreementId}/claims/{claimId}",
                    riskAgreementId, riskClaimId)
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsString(request))
            )
                .andExpect(status().isOk)
                .andExpect(jsonPath("$.claimId").value(riskClaimId.toString()))
                .andExpect(jsonPath("$.message").value(MessageConst.CLAIM_APPROVED))
        }
    }
}
