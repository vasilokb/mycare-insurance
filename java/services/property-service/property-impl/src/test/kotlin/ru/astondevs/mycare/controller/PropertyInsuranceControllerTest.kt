package ru.astondevs.mycare.controller

import com.fasterxml.jackson.databind.ObjectMapper
import org.hamcrest.Matchers
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Nested
import org.junit.jupiter.api.Test
import org.mockito.Mockito
import org.mockito.kotlin.any
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest
import org.springframework.boot.test.mock.mockito.MockBean
import org.springframework.http.MediaType
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders
import org.springframework.test.web.servlet.result.MockMvcResultHandlers
import org.springframework.test.web.servlet.result.MockMvcResultMatchers
import ru.astondevs.mycare.dto.PropertyInsuranceSaveDto
import ru.astondevs.mycare.dto.response.PropertyTypeInsuranceDto
import ru.astondevs.mycare.model.enums.InsuranceStatus
import ru.astondevs.mycare.model.enums.PaymentFrequency
import ru.astondevs.mycare.model.enums.PropertyType
import ru.astondevs.mycare.service.PropertyInsuranceService
import ru.astondevs.mycare.starterexceptionhandler.exception.NotFoundException
import ru.astondevs.mycare.util.constants.TextConstants
import java.math.BigDecimal
import java.time.LocalDate
import ru.astondevs.mycare.dto.request.apartment.ApartmentInsuranceRequestBody
import java.util.UUID

/**
 * Модульные тесты для [PropertyInsuranceController]
 *
 * @author Pavel Zhykhar
 */
@WebMvcTest(PropertyInsuranceController::class)
class PropertyInsuranceControllerTest {
    @Autowired
    private lateinit var mockMvc: MockMvc

    @MockBean
    private lateinit var service: PropertyInsuranceService

    @Autowired
    private lateinit var objectMapper: ObjectMapper

    /**
     * Проверяет корректное создание полиса страхования недвижимости
     *
     *
     * Этот тест выполняет HTTP POST запрос к эндпоинту `/api/v1/property-service/property-insurance`
     * с заголовком `individualId` и объектом запроса [ApartmentInsuranceRequestBody].
     *
     *
     * Ожидаемые результаты:
     *
     *  * Статус ответа HTTP 201 (Created)
     *  * Заголовок ответа `Location` содержит URL созданного ресурса
     *
     *
     * @throws Exception если запрос не удастся выполнить или если результат не соответствует
     * ожиданиям
     */
    @DisplayName("Проверяет корректное создание полиса страхования недвижимости")
    @Test
    @Throws(
        Exception::class
    )
    fun testCreatePropertyInsurance() {
        val propertyTypeId = UUID.randomUUID()
        val propertyId = UUID.randomUUID()
        val individualId = UUID.randomUUID()
        val adressId = UUID.randomUUID()
        val parentInsuranceId = UUID.randomUUID()

        val request = PropertyInsuranceSaveDto(
            propertyTypeId,
            propertyId,
            individualId,
            adressId,
            parentInsuranceId,
            BigDecimal.valueOf(25000),
            LocalDate.of(2024, 10, 1),
            LocalDate.of(2025, 10, 1),
            BigDecimal.valueOf(2000000),
            BigDecimal.valueOf(5000),
            "http://example.com/document.pdf",
            InsuranceStatus.PENDING,
            PaymentFrequency.ONCE_IN_MONTH
        )

        val expectedResponse = UUID.randomUUID()
        whenever(
            service.savePropertyInsuranceRenew(
                any<PropertyInsuranceSaveDto>()
            )
        ).thenReturn(
            expectedResponse
        )

        mockMvc.perform(
            MockMvcRequestBuilders.post("/api/v1/property-service/property-insurance/renew")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request))
        )
            .andExpect(MockMvcResultMatchers.status().isOk())
            .andExpect(MockMvcResultMatchers.content().json("\"" + expectedResponse + "\""))

        verify(service).savePropertyInsuranceRenew(any<PropertyInsuranceSaveDto>())
    }


    @Nested
    internal inner class SavePropertyInsuranceRenewTests {
        private var insuranceSaveDto: PropertyInsuranceSaveDto? = null
        private var generatedId: UUID? = null

        @BeforeEach
        fun setUp() {
            generatedId = UUID.randomUUID()
            insuranceSaveDto = PropertyInsuranceSaveDto(
                UUID.randomUUID(),
                UUID.randomUUID(),
                UUID.randomUUID(),
                UUID.randomUUID(),
                UUID.randomUUID(),
                BigDecimal.valueOf(40000),
                LocalDate.now(),
                LocalDate.now().plusYears(1),
                BigDecimal.valueOf(150000),
                BigDecimal.valueOf(15000),
                "https://example.com/doc",
                InsuranceStatus.PENDING,
                PaymentFrequency.ONCE_IN_MONTH
            )
        }

        /**
         * Проверяет, что метод контроллера savePropertyInsuranceRenew() корректно сохраняет данные
         * страховки недвижимости и возвращает идентификатор сохраненного заявления.
         */
        @Test
        @Throws(Exception::class)
        fun shouldReturnSavedInsuranceId() {
            whenever(
                service.savePropertyInsuranceRenew(
                    any<PropertyInsuranceSaveDto>()
                )
            ).thenReturn(
                generatedId
            )

            mockMvc.perform(
                MockMvcRequestBuilders.post("/api/v1/property-service/property-insurance/renew")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(objectMapper.writeValueAsString(insuranceSaveDto))
            )
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.jsonPath("$").value(generatedId.toString()))
        }
    }

    @Nested
    internal inner class GetInsurancesByTypeAndIndividualIdTests {
        private val INSURANCE_URL = "/api/v1/property-service/property-insurance"
        private var individualId: UUID? = null
        private var propertyType: PropertyType? = null

        private var propertyTypeInsurancesDtoExpected: List<PropertyTypeInsuranceDto>? = null

        @BeforeEach
        fun setUp() {
            individualId = UUID.randomUUID()
            propertyType = PropertyType.APARTMENT_PROPERTY
            propertyTypeInsurancesDtoExpected = listOf(
                PropertyTypeInsuranceDto(propertyType = propertyType)
            )
        }

        @Test
        @DisplayName("Should return valid response List DTO if insurance with input individualId and propertyType exists")
        @Throws(
            Exception::class
        )
        fun getClaimsByIndividualId() {
            whenever(
                service.getInsurancesByTypeAndIndividualId(
                    individualId!!, propertyType!!
                )
            )
                .thenReturn(propertyTypeInsurancesDtoExpected)

            mockMvc.perform(
                MockMvcRequestBuilders.get(INSURANCE_URL)
                    .param("individualId", individualId.toString())
                    .param("propertyType", propertyType.toString())
                    .accept(MediaType.APPLICATION_JSON)
            )
                .andDo(MockMvcResultHandlers.print())
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(MockMvcResultMatchers.jsonPath("$").isArray())
                .andExpect(
                    MockMvcResultMatchers.jsonPath("$.length()").value(
                        propertyTypeInsurancesDtoExpected!!.size
                    )
                )
                .andExpect(
                    MockMvcResultMatchers.jsonPath("$[0].propertyType").value(
                        propertyType.toString()
                    )
                )

            verify(service, Mockito.times(1))
                .getInsurancesByTypeAndIndividualId(
                    individualId!!,
                    propertyType!!
                )
        }

        @Test
        @DisplayName("Should return 404 Not Found if insurance with input individualId and propertyType does not exist")
        @Throws(
            Exception::class
        )
        fun getClaimsByIndividualIdNotFound() {
            val individualIdNotExist = UUID.randomUUID()
            val propertyTypeNotExist = PropertyType.HOUSE_PROPERTY

            whenever(
                service.getInsurancesByTypeAndIndividualId(
                    individualIdNotExist,
                    propertyTypeNotExist
                )
            )
            .thenThrow(
                NotFoundException(
                    TextConstants.INSURANCE_NOT_FOUND_BY_INDIVIDUAL_ID_AND_TYPE.description
                        .format(individualId, propertyType!!.description)
                )
            )

            mockMvc.perform(
                MockMvcRequestBuilders.get(INSURANCE_URL)
                    .param("individualId", individualIdNotExist.toString())
                    .param("propertyType", propertyTypeNotExist.toString())
                    .accept(MediaType.APPLICATION_JSON)
            )
                .andDo(MockMvcResultHandlers.print())
                .andExpect(MockMvcResultMatchers.status().isNotFound())
                .andExpect(
                    MockMvcResultMatchers.jsonPath("$.message").value(
                        Matchers.containsString(
                            TextConstants.INSURANCE_NOT_FOUND_BY_INDIVIDUAL_ID_AND_TYPE.description
                                .format(individualId, propertyType!!.description)
                        )
                    )
                )

            verify(service, Mockito.times(1))
                .getInsurancesByTypeAndIndividualId(
                    individualIdNotExist, propertyTypeNotExist
                )
        }

    }
}
