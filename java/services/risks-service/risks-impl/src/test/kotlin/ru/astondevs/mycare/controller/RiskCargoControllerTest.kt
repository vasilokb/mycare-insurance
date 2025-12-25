package ru.astondevs.mycare.controller

import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Nested
import org.junit.jupiter.api.Test
import org.mockito.kotlin.whenever
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest
import org.springframework.boot.test.mock.mockito.MockBean
import org.springframework.context.annotation.ComponentScan.Filter
import org.springframework.context.annotation.FilterType
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders
import org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath
import org.springframework.test.web.servlet.result.MockMvcResultMatchers.status
import ru.astondevs.mycare.dto.insurance.CargoAgreementResponseDto
import ru.astondevs.mycare.service.RiskAgreementService
import ru.astondevs.mycare.starterexceptionhandler.handler.GlobalServletExceptionHandler
import ru.astondevs.mycare.util.dto.response.CargoAgreementResponseDtoUtil
import java.util.*

/**
 * Unit-тесты для [RiskCargoController]
 *
 * @author Valerii Remizov
 */
@WebMvcTest(RiskCargoController::class,
    excludeFilters = [
        Filter(
            type = FilterType.ASSIGNABLE_TYPE,
            classes = [GlobalServletExceptionHandler::class]
        )
    ])
class RiskCargoControllerTest {
    @Autowired
    private lateinit var mockMvc: MockMvc

    @MockBean
    private lateinit var riskAgreementService: RiskAgreementService

    private lateinit var cargoAgreementResponseDto: CargoAgreementResponseDto

    @BeforeEach
    fun init() {
        cargoAgreementResponseDto = CargoAgreementResponseDtoUtil.getCargoAgreementResponseDto();
    }

    @Nested
    @DisplayName("Тесты для котроллера для грузов")
    inner class CreateRiskCargoTests {
        @Test
        @DisplayName("Должен вернуть подробную информацию по страховому полису")
        fun shouldReturnCargoAgreementInfoSuccessfully(){
            val riskAgreementId = UUID.randomUUID()

            whenever(riskAgreementService.getCargoAgreement(riskAgreementId))
                .thenReturn(cargoAgreementResponseDto)

            mockMvc.perform(
                MockMvcRequestBuilders.get("/api/v1/risks-service/cargo/agreements/$riskAgreementId")
            ).andExpect(status().isOk)
                .andExpect(jsonPath("$.riskAgreement.agreementNumber")
                    .value(cargoAgreementResponseDto.riskAgreement.agreementNumber))
                .andExpect(jsonPath("$.riskInsurance.sumInsured")
                    .value(cargoAgreementResponseDto.riskInsurance.sumInsured.toString()))
                .andExpect(jsonPath("$.cargo.cargoCost")
                    .value(cargoAgreementResponseDto.cargo.cargoCost.toString()))
        }
    }
}