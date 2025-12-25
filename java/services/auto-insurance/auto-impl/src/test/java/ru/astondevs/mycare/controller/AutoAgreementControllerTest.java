package ru.astondevs.mycare.controller;

import static org.mockito.BDDMockito.when;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Answers;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;
import ru.astondevs.mycare.controller.impl.AutoAgreementControllerImpl;
import ru.astondevs.mycare.dto.request.AgreementRenewingRequestDto;
import ru.astondevs.mycare.dto.response.AgreementCreationResponseDto;
import ru.astondevs.mycare.dto.response.AutoAgreementInfoResponseDto;
import ru.astondevs.mycare.dto.response.InsuranceCreationResponseDto;
import ru.astondevs.mycare.model.enums.PaymentFrequency;
import ru.astondevs.mycare.service.AutoAgreementService;
import ru.astondevs.mycare.starterexceptionhandler.handler.GlobalServletExceptionHandler;
import ru.astondevs.mycare.util.ConstantUtil;
import ru.astondevs.mycare.util.dto.response.AutoAgreementInfoResponseDtoUtil;

@ExtendWith(SpringExtension.class)
@WebMvcTest(AutoAgreementControllerImpl.class)
class AutoAgreementControllerTest {

    private static UUID individualId;
    private static List<AutoAgreementInfoResponseDto> expectedAgreements;

    private final ObjectMapper objectMapper = new ObjectMapper().registerModule(new JavaTimeModule());

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private AutoAgreementService autoAgreementService;

    @MockBean(answer = Answers.CALLS_REAL_METHODS)
    private GlobalServletExceptionHandler globalServletExceptionHandler;

    @BeforeAll
    static void init() {
        individualId = ConstantUtil.INDIVIDUAL_ID;
        expectedAgreements = List.of(
            AutoAgreementInfoResponseDtoUtil.getValid(),
            AutoAgreementInfoResponseDtoUtil.getValid()
        );
    }

    @Test
    @DisplayName("Получение договоров по индивидуальному ID: успешный сценарий")
    void getAgreementsByIndividualId_Success() throws Exception {
        // ARRANGE
        when(autoAgreementService.getAgreementByIndividualId(individualId))
            .thenReturn(expectedAgreements);

        // ACT & ASSERT
        mockMvc.perform(get(ConstantUtil.AUTO_AGREEMENT_URL)
                .param("individual_id", individualId.toString())
                .accept(MediaType.APPLICATION_JSON))
            .andDo(print())
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$.length()").value(expectedAgreements.size()))
            .andExpect(jsonPath("$[0].agreementNumber").value(expectedAgreements.get(0).agreementNumber()))
            .andExpect(jsonPath("$[1].agreementNumber").value(expectedAgreements.get(1).agreementNumber()));

        // ASSERT (verify interaction)
        verify(autoAgreementService, times(1)).getAgreementByIndividualId(individualId);
    }

    @Test
    @DisplayName("Создание договора: успешный сценарий")
    void createAutoAgreement_Success() throws Exception {
        // ARRANGE
        UUID autoInsuranceId = UUID.randomUUID();
        AgreementCreationResponseDto expectedResponse = new AgreementCreationResponseDto(UUID.randomUUID());
        when(autoAgreementService.create(autoInsuranceId)).thenReturn(expectedResponse);

        // ACT & ASSERT
        mockMvc.perform(post(ConstantUtil.AUTO_AGREEMENT_URL + "/{autoInsuranceId}", autoInsuranceId))
            .andDo(print())
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.autoAgreementId").value(expectedResponse.autoAgreementId().toString()));

        // ASSERT (verify interaction)
        verify(autoAgreementService, times(1)).create(autoInsuranceId);
    }

    @Test
    @DisplayName("Продление договора: успешный сценарий")
    void renewAgreement_Success() throws Exception {
        // ARRANGE
        UUID agreementId = UUID.randomUUID();
        AgreementRenewingRequestDto requestDto = AgreementRenewingRequestDto.builder()
            .cost(new BigDecimal("15000.00"))
            .startDate(LocalDate.of(2024, 6, 19))
            .endDate(LocalDate.of(2025, 6, 18))
            .paymentFrequency(PaymentFrequency.ONCE_IN_SIX_MONTHS)
            .paymentSum(new BigDecimal("5000.00"))
            .build();
        InsuranceCreationResponseDto expectedResponse = new InsuranceCreationResponseDto(UUID.randomUUID());
        when(autoAgreementService.renew(agreementId, requestDto)).thenReturn(expectedResponse);

        // ACT & ASSERT
        mockMvc.perform(post(ConstantUtil.AUTO_AGREEMENT_URL + "/{agreementId}/renew", agreementId)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(requestDto)))
            .andDo(print())
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.autoInsuranceId").value(expectedResponse.autoInsuranceId().toString()));

        // ASSERT (verify interaction)
        verify(autoAgreementService, times(1)).renew(agreementId, requestDto);
    }
}
