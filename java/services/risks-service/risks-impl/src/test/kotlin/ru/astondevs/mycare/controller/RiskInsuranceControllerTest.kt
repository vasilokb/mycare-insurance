package ru.astondevs.mycare.controller

import com.fasterxml.jackson.databind.ObjectMapper
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Nested
import org.junit.jupiter.api.Test
import org.mockito.Mockito
import org.mockito.kotlin.any
import org.mockito.kotlin.eq
import org.mockito.kotlin.whenever
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest
import org.springframework.boot.test.mock.mockito.MockBean
import org.springframework.context.annotation.ComponentScan.Filter
import org.springframework.context.annotation.FilterType
import org.springframework.http.MediaType
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders
import org.springframework.test.web.servlet.result.MockMvcResultMatchers.content
import org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath
import org.springframework.test.web.servlet.result.MockMvcResultMatchers.status
import ru.astondevs.mycare.dto.insurance.CargoInsuranceCreateDto
import ru.astondevs.mycare.dto.insurance.CargoInsuranceDto
import ru.astondevs.mycare.dto.insurance.ConstructionInstallationRequestDto
import ru.astondevs.mycare.dto.insurance.ConstructionInstallationInsuranceDto
import ru.astondevs.mycare.dto.insurance.PolicyInsuranceDto
import ru.astondevs.mycare.dto.insurance.RiskInsuranceRequestDto
import ru.astondevs.mycare.dto.insurance.RiskInsuranceUpdateStatusDto
import ru.astondevs.mycare.dto.insurance.RisksInsuranceIdDto
import ru.astondevs.mycare.model.entity.RiskInsurance
import ru.astondevs.mycare.model.enums.InsuranceStatus
import ru.astondevs.mycare.model.enums.PaymentFrequency
import ru.astondevs.mycare.model.enums.ProgramType
import ru.astondevs.mycare.service.impl.RiskInsuranceServiceImpl
import ru.astondevs.mycare.starterexceptionhandler.handler.GlobalServletExceptionHandler
import ru.astondevs.mycare.util.ConstantUtil
import ru.astondevs.mycare.util.dto.request.RiskInsuranceUpdateStatusDtoUtil
import java.math.BigDecimal
import java.time.LocalDate
import java.time.LocalDateTime
import java.util.UUID

@WebMvcTest(
    RiskInsuranceController::class,
    excludeFilters = [
        Filter(
            type = FilterType.ASSIGNABLE_TYPE,
            classes = [GlobalServletExceptionHandler::class]
        )
    ]
)
class RiskInsuranceControllerTest {

    @Autowired
    private lateinit var mockMvc: MockMvc

    @Autowired
    private lateinit var objectMapper: ObjectMapper

    @MockBean
    private lateinit var service: RiskInsuranceServiceImpl

    private lateinit var cargoInsuranceCreateDto: CargoInsuranceCreateDto
    private lateinit var risksInsuranceIdDto: RisksInsuranceIdDto

    companion object {
        private const val BASE_URL = "/api/v1/risks-service/insurance"
    }

    @Nested
    @DisplayName("Тесты для создания страхового полиса для груза")
    inner class CreateCargoInsuranceTests {

        @BeforeEach
        fun setUp() {
            val riskInsuranceRequestDto = RiskInsuranceRequestDto(
                companyId = UUID.randomUUID().toString(),
                cost = BigDecimal(10000),
                startDate = LocalDate.now(),
                endDate = LocalDate.now().plusDays(30),
                paymentFrequency = "ONCE_IN_MONTH",
                paymentSum = BigDecimal(1000),
                sumInsured = BigDecimal(200)
            )

            val cargoInsuranceDto = CargoInsuranceDto(
                cargoType = "STANDART",
                deliveryRegion = "RF",
                cargoCost = BigDecimal(50000),
                transportType = "AIR",
                cargoPeriod = "ONE_TIME"
            )

            cargoInsuranceCreateDto = CargoInsuranceCreateDto(
                riskInsurance = riskInsuranceRequestDto,
                cargoInsurance = cargoInsuranceDto
            )

            risksInsuranceIdDto = RisksInsuranceIdDto(riskInsuranceId = UUID.randomUUID())
        }

        @Test
        @DisplayName("Должен успешно создать заявку на страхование груза и вернуть ее ID")
        fun shouldCreateCargoInsuranceSuccessfully() {
            Mockito.`when`(service.createCargoInsurance(any())).thenReturn(risksInsuranceIdDto)

            mockMvc.perform(
                MockMvcRequestBuilders.post("$BASE_URL/cargo")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(objectMapper.writeValueAsString(cargoInsuranceCreateDto))
            )
                .andExpect(status().isCreated)
                .andExpect(jsonPath("$.riskInsuranceId").value(risksInsuranceIdDto.riskInsuranceId.toString()))
        }
    }

    @Nested
    @DisplayName("Тесты для создания страхового полиса для строительно-монтажных работ")
    inner class CreateConstructionInstallationInsuranceTests {

        private lateinit var constructionInstallationInsuranceDto: ConstructionInstallationInsuranceDto
        private lateinit var risksInsuranceIdDto: RisksInsuranceIdDto

        @BeforeEach
        fun setUp() {
            val riskInsuranceRequestDto = RiskInsuranceRequestDto(
                companyId = UUID.randomUUID().toString(),
                cost = BigDecimal(20000),
                startDate = LocalDate.now(),
                endDate = LocalDate.now().plusDays(30),
                paymentFrequency = "ONCE_IN_MONTH",
                paymentSum = BigDecimal(2000),
                sumInsured = BigDecimal(200)
            )

            val constructionInstallationRequestDto = ConstructionInstallationRequestDto(
                constructionType = "CONSTRUCTION_SITES",
                constructionRegion = "CITY",
                constructionCost = BigDecimal(150000),
                constructionRiskType = "BASIC",
                constructionSquare = 100
            )

            constructionInstallationInsuranceDto = ConstructionInstallationInsuranceDto(
                riskInsurance = riskInsuranceRequestDto,
                constructionInstallation = constructionInstallationRequestDto
            )

            risksInsuranceIdDto = RisksInsuranceIdDto(riskInsuranceId = UUID.randomUUID())
        }

        @Test
        @DisplayName("Должен успешно создать заявку на страхование строительно-монтажных работ и вернуть ее ID")
        fun shouldCreateConstructionInstallationInsuranceSuccessfully() {
            Mockito.`when`(service.createConstructionInstallationInsurance(any()))
                .thenReturn(risksInsuranceIdDto)

            mockMvc.perform(
                MockMvcRequestBuilders.post("$BASE_URL/construction-installation")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(objectMapper.writeValueAsString(constructionInstallationInsuranceDto))
            )
                .andExpect(status().isCreated)
                .andExpect(jsonPath("$.riskInsuranceId").value(risksInsuranceIdDto.riskInsuranceId.toString()))
        }
    }

    @Nested
    @DisplayName("Тесты для получения списка заявок по id компании")
    inner class GetInsuranceTests {
        private lateinit var policyInsuranceDto: PolicyInsuranceDto
        private lateinit var riskInsurance: RiskInsurance

        @BeforeEach
        fun setUp() {
            riskInsurance = RiskInsurance(
                riskInsuranceId = UUID.fromString("1b2e8fef-06f7-4dc4-848b-b26dc5ebf730"),
                companyId = UUID.fromString("1b2e8fef-06f7-4dc4-848b-b26dc5ebf730"),
                cost = BigDecimal(123456),
                creationDate = LocalDateTime.of(2024, 5, 6, 23, 23),
                isDeleted = false,
                startDate = LocalDate.of(2024, 6, 6),
                endDate = LocalDate.of(2025, 4, 20),
                insuranceStatus = InsuranceStatus.REJECTED,
                parentInsurance = null,
                rejectionReport = "Отклонена по политическим причинам компании",
                sumInsured = BigDecimal(1500000),
                paymentFrequency = PaymentFrequency.ONCE_IN_MONTH,
                paymentSum = BigDecimal(61728),
                programType = ProgramType.CONSTR
            )

            policyInsuranceDto = PolicyInsuranceDto(
                companyId = riskInsurance.companyId,
                riskInsuranceId = riskInsurance.riskInsuranceId,
                cost = riskInsurance.cost,
                creationDate = riskInsurance.creationDate,
                isDeleted = riskInsurance.isDeleted,
                startDate = riskInsurance.startDate,
                endDate = riskInsurance.endDate,
                insuranceStatus = riskInsurance.insuranceStatus,
                parentInsuranceId = riskInsurance,
                rejectionReport = riskInsurance.rejectionReport,
                sumInsured = riskInsurance.sumInsured,
                paymentFrequency = riskInsurance.paymentFrequency,
                paymentSum = riskInsurance.paymentSum,
                programType = riskInsurance.programType
            )
        }

        @Test
        @DisplayName("Должен успешно вывести все заявки на страхование по companyId")
        fun getInsuranceSuccessfully() {
            val policyInsuranceDtoList: List<PolicyInsuranceDto> = listOf(policyInsuranceDto)
            whenever(service.getPolicyInsurance(policyInsuranceDto.companyId!!))
                .thenReturn(policyInsuranceDtoList)

            mockMvc.perform(
                MockMvcRequestBuilders
                    .get(
                        "/api/v1/risks-service/insurance/{companyId}",
                        policyInsuranceDto.companyId
                    )
                    .contentType(MediaType.APPLICATION_JSON)
            )

                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.length()").value(policyInsuranceDtoList.size)) // Проверяем количество элементов
                .andExpect(jsonPath("$[0].companyId").value(policyInsuranceDto.companyId.toString())) // Проверяем companyId
                .andExpect(jsonPath("$[0].cost").value(policyInsuranceDto.cost)) // Проверяем стоимость
                .andExpect(jsonPath("$[0].insuranceStatus").value(policyInsuranceDto.insuranceStatus?.name)) // Проверяем статус
                .andExpect(jsonPath("$[0].rejectionReport").value(policyInsuranceDto.rejectionReport)) // Проверяем причину отказа
        }
    }

    @Nested
    @DisplayName("Изменение заявки полиса страхования грузов (отклонение/одобрение)")
    inner class UpdateInsuranceStatusTests {

        private lateinit var riskInsuranceId: UUID
        private lateinit var riskInsuranceUpdateStatusDto: RiskInsuranceUpdateStatusDto

        @BeforeEach
        fun setUp() {
            riskInsuranceId = ConstantUtil.INSURANCE_ID
            riskInsuranceUpdateStatusDto =
                RiskInsuranceUpdateStatusDtoUtil.getRiskInsuranceUpdateStatusDto()
        }

        @Test
        @DisplayName("Тест на успешное изменение заявки полиса страхования грузов (отклонение/одобрение)")
        fun updateInsuranceStatus() {
            Mockito.`when`(service.updateInsuranceStatus(eq(riskInsuranceId), any()))
                .thenReturn(RisksInsuranceIdDto(riskInsuranceId))

            mockMvc.perform(
                MockMvcRequestBuilders.patch("$BASE_URL/{riskInsuranceId}", riskInsuranceId)
                    .contentType(MediaType.APPLICATION_JSON)
                    .accept(MediaType.APPLICATION_JSON)
                    .content(objectMapper.writeValueAsString(riskInsuranceUpdateStatusDto))
            )
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.riskInsuranceId").value(riskInsuranceId.toString()))
        }

        /*        @Test
                @DisplayName("Тест на проверку ошибки при отсутствии ID заявки для изменения")
                fun updateInsuranceStatusThrowException() {
                    val notRiskInsuranceId = UUID.randomUUID()
                    Mockito.`when`(service.updateInsuranceStatus(eq(notRiskInsuranceId), any()))
                        .thenThrow(EntityNotFoundException("Страховка с ID $notRiskInsuranceId не найдена"))

                    mockMvc.perform(
                        MockMvcRequestBuilders.patch("$BASE_URL/{riskInsuranceId}", notRiskInsuranceId)
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(objectMapper.writeValueAsString(riskInsuranceUpdateStatusDto))
                    )
                        .andExpect(status().isNotFound)
                        .andExpect(jsonPath("$.message").exists())
                        .andExpect(jsonPath("$.message").value(containsString(notRiskInsuranceId.toString())))
                }*/
    }
}
