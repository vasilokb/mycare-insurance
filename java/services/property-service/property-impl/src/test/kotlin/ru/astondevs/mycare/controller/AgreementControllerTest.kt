package ru.astondevs.mycare.controller

import com.fasterxml.jackson.databind.ObjectMapper
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test
import org.mockito.kotlin.any
import org.mockito.kotlin.eq
import org.mockito.kotlin.whenever
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest
import org.springframework.boot.test.mock.mockito.MockBean
import org.springframework.http.MediaType
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders
import org.springframework.test.web.servlet.result.MockMvcResultMatchers
import ru.astondevs.mycare.dto.AgreementDto
import ru.astondevs.mycare.dto.request.AgreementRequestBody
import ru.astondevs.mycare.dto.request.InsuranceClaimReviewRequestDto
import ru.astondevs.mycare.model.enums.PaymentStatus
import ru.astondevs.mycare.service.AgreementService
import ru.astondevs.mycare.service.impl.InsuranceClaimServiceImpl
import ru.astondevs.mycare.util.InsuranceClaimUtil
import java.time.LocalDate
import java.util.UUID

/**
 * Модульные тесты для [AgreementController]
 *
 * @author Pavel Zhykhar
 */
@WebMvcTest(AgreementController::class)
class AgreementControllerTest {
    @Autowired
    private lateinit var mockMvc: MockMvc

    @MockBean
    private lateinit var service: AgreementService

    @MockBean
    private lateinit var insuranceClaimService: InsuranceClaimServiceImpl

    @Autowired
    private lateinit var objectMapper: ObjectMapper


    /**
     * Проверяет корректное получение информации о договоре по его ID
     *
     *
     * Этот тест выполняет HTTP GET запрос к эндпоинту `/api/v1/property-service/agreements/{id}` с заданным ID полиса
     *
     *
     * Ожидаемые результаты:
     *
     *  * Статус ответа HTTP 200 (OK)
     *  * Тип содержимого ответа - JSON
     *  * Корректные значения полей в JSON-ответе:
     *
     *  * `propertyAgreementId` соответствует переданному UUID
     *  * `agreementNumber` соответствует "AG12345"
     *  * `date` соответствует "1999-09-19"
     *  * `paymentStatus` соответствует "PAID"
     *  * `active` = `true`
     *
     *
     *
     *
     * @throws Exception если запрос не удастся выполнить или если результат не соответствует ожиданиям
     */
    @Test
    @Throws(Exception::class)
    fun testGetAgreementById() {
        val agreementId = UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        val agreementDto: AgreementDto? = AgreementDto(
            propertyAgreementId = agreementId,
            agreementNumber = "AG12345",
            date = LocalDate.of(1999, 9, 19),
            isActive = true,
            paymentStatus = PaymentStatus.PAID
        )

        whenever(service.getAgreementById(agreementId))
            .thenReturn(agreementDto)

        mockMvc.perform(
            MockMvcRequestBuilders.get(
                "/api/v1/property-service/agreements/{id}",
                agreementId
            )
        )
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType(MediaType.APPLICATION_JSON))
        .andExpect(
            MockMvcResultMatchers.jsonPath("$.propertyAgreementId")
                .value(agreementId.toString())
        )
        .andExpect(MockMvcResultMatchers.jsonPath("$.agreementNumber").value("AG12345"))
        .andExpect(MockMvcResultMatchers.jsonPath("$.date").value("1999-09-19"))
        .andExpect(MockMvcResultMatchers.jsonPath("$.paymentStatus").value("PAID"))
        .andExpect(MockMvcResultMatchers.jsonPath("$.isActive").value(true))
    }

    /**
     * Проверяет успешное создание договора страхования
     *
     * @throws Exception если запрос не удастся выполнить или если результат не соответствует ожиданиям
     */
    @Test
    @Throws(Exception::class)
    fun testCreateAgreement() {
        val agreementId = UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        val requestBody = AgreementRequestBody(agreementId)
        val agreementDto: AgreementDto? = AgreementDto(
            propertyAgreementId = agreementId,
            agreementNumber = "AG12345",
            date = LocalDate.of(1999, 9, 19),
            isActive = true,
            paymentStatus = PaymentStatus.PAID
        )

        whenever(
            service.createAgreement(
                any<AgreementRequestBody>()
            )
        ).thenReturn(agreementDto)

        mockMvc.perform(
            MockMvcRequestBuilders.post("/api/v1/property-service/propertyagreement")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(requestBody))
        )
            .andExpect(MockMvcResultMatchers.status().isOk())
            .andExpect(
                MockMvcResultMatchers.jsonPath("$.propertyAgreementId")
                    .value(agreementId.toString())
            )
            .andExpect(MockMvcResultMatchers.jsonPath("$.message").value("Договор успешно создан"))
    }

    @Test
    @DisplayName("Заявление на выплату успешно обновляется")
    @Throws(Exception::class)
    fun insuranceClaimReviewPassesSuccessfully() {
        val requestBody =
            InsuranceClaimUtil.insuranceClaimReviewRequestDto
        val responseBody =
            InsuranceClaimUtil.insuranceClaimReviewResponseDto

        whenever(
            insuranceClaimService.reviewInsuranceClaim(
                eq(InsuranceClaimUtil.DEFAULT_PROPERTY_AGREEMENT_ID),
                eq(InsuranceClaimUtil.DEFAULT_CLAIM_ID),
                any<InsuranceClaimReviewRequestDto>()
            )
        )
            .thenReturn(responseBody)

        mockMvc.perform(
            MockMvcRequestBuilders.patch(
                "/api/v1/property-service/agreements/{propertyAgreementId}/claims/{claimId}",
                InsuranceClaimUtil.DEFAULT_PROPERTY_AGREEMENT_ID.toString(),
                InsuranceClaimUtil.DEFAULT_CLAIM_ID.toString()
            )
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(requestBody))
        )
            .andExpect(MockMvcResultMatchers.status().isOk())
            .andExpect(
                MockMvcResultMatchers.jsonPath("$.claimId")
                    .value(InsuranceClaimUtil.DEFAULT_CLAIM_ID.toString())
            )
    }
}
