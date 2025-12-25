package ru.astondevs.mycare.controller;

import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.mockito.ArgumentMatchers.any;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

import jakarta.persistence.EntityNotFoundException;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.Collections;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import ru.astondevs.mycare.dto.AgreementDto;
import ru.astondevs.mycare.dto.request.AgreementRequestBody;
import ru.astondevs.mycare.dto.request.InsuranceClaimReviewRequestDto;
import ru.astondevs.mycare.dto.response.InsuranceClaimReviewResponseDto;
import ru.astondevs.mycare.model.enums.PaymentStatus;
import ru.astondevs.mycare.service.AgreementService;
import ru.astondevs.mycare.service.impl.InsuranceClaimServiceImpl;
import ru.astondevs.mycare.starterexceptionhandler.handler.ExceptionHandlerDelegate;
import ru.astondevs.mycare.util.ConstUtil;
import ru.astondevs.mycare.util.InsuranceClaimUtil;

@WebMvcTest(AgreementController.class)
public class AgreementControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ExceptionHandlerDelegate exceptionHandlerDelegate;

    @MockBean
    private AgreementService service;

    @MockBean
    private InsuranceClaimServiceImpl insuranceClaimService;

    @Autowired
    private ObjectMapper objectMapper;

    @Nested
    @DisplayName("Тесты на получение договора по ID")
    class GetAgreementByIdTests {

        @Test
        @DisplayName("Должен успешно вернуть информацию о договоре по ID")
        void getAgreementById_shouldReturnSuccess() throws Exception {
            AgreementDto agreementDto = AgreementDto.builder()
                .propertyAgreementId(ConstUtil.PROPERTY_AGREEMENT_ID)
                .agreementNumber(ConstUtil.TEST_AGREEMENT_NUMBER)
                .date(ConstUtil.TEST_AGREEMENT_DATE)
                .isActive(true)
                .paymentStatus(PaymentStatus.valueOf(ConstUtil.TEST_PAYMENT_STATUS))
                .build();

            when(service.getAgreementById(ConstUtil.PROPERTY_AGREEMENT_ID)).thenReturn(
                agreementDto);

            mockMvc.perform(get(ConstUtil.AGREEMENTS_BY_ID_URL, ConstUtil.PROPERTY_AGREEMENT_ID))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath(ConstUtil.JSON_PATH_PROPERTY_AGREEMENT_ID).value(
                    ConstUtil.PROPERTY_AGREEMENT_ID.toString()))
                .andExpect(jsonPath(ConstUtil.JSON_PATH_AGREEMENT_NUMBER).value(
                    ConstUtil.TEST_AGREEMENT_NUMBER))
                .andExpect(jsonPath(ConstUtil.JSON_PATH_DATE).value(
                    ConstUtil.TEST_AGREEMENT_DATE.toString()))
                .andExpect(jsonPath(ConstUtil.JSON_PATH_PAYMENT_STATUS).value(
                    ConstUtil.TEST_PAYMENT_STATUS))
                .andExpect(jsonPath(ConstUtil.JSON_PATH_ACTIVE).value(true));
        }
    }

    @Nested
    @DisplayName("Тесты на создание договора")
    class CreateAgreementTests {

        @Test
        @DisplayName("Должен успешно создать договор страхования")
        void createAgreement_shouldReturnSuccess() throws Exception {
            AgreementRequestBody requestBody = new AgreementRequestBody(
                ConstUtil.PROPERTY_AGREEMENT_ID);
            AgreementDto agreementDto = AgreementDto.builder()
                .propertyAgreementId(ConstUtil.PROPERTY_AGREEMENT_ID)
                .agreementNumber(ConstUtil.TEST_AGREEMENT_NUMBER)
                .date(ConstUtil.TEST_AGREEMENT_DATE)
                .isActive(true)
                .paymentStatus(PaymentStatus.valueOf(ConstUtil.TEST_PAYMENT_STATUS))
                .build();

            when(service.createAgreement(any(AgreementRequestBody.class))).thenReturn(agreementDto);

            mockMvc.perform(post(ConstUtil.PROPERTY_AGREEMENT_URL)
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(objectMapper.writeValueAsString(requestBody)))
                .andExpect(status().isOk())
                .andExpect(jsonPath(ConstUtil.JSON_PATH_PROPERTY_AGREEMENT_ID).value(
                    ConstUtil.PROPERTY_AGREEMENT_ID.toString()))
                .andExpect(jsonPath(ConstUtil.JSON_PATH_MESSAGE).value(ConstUtil.SUCCESS_MESSAGE));
        }

        @Test
        @DisplayName("Должен вернуть ошибку 400 при некорректном запросе на создание договора")
        void createAgreement_shouldReturnBadRequest() throws Exception {
            AgreementRequestBody invalidRequestBody = new AgreementRequestBody(null);

            mockMvc.perform(post(ConstUtil.PROPERTY_AGREEMENT_URL)
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(objectMapper.writeValueAsString(invalidRequestBody)))
                .andExpect(status().isBadRequest());
        }
    }

    @Test
    @DisplayName("Должен вернуть пустой список при отсутствии полисов у пользователя")
    void getAgreementByIndividualId_shouldReturnEmptyList() throws Exception {
        when(service.getPropertyAgreement(ConstUtil.INDIVIDUAL_ID))
            .thenReturn(Collections.emptyList());

        mockMvc.perform(get(ConstUtil.AGREEMENT_BY_INDIVIDUAL_ID_URL, ConstUtil.INDIVIDUAL_ID))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON))
            .andExpect(jsonPath(ConstUtil.JSON_PATH_ARRAY).isArray())
            .andExpect(jsonPath(ConstUtil.JSON_PATH_ARRAY).isEmpty());
    }

    @Test
    @DisplayName("Заявление на выплату успешно обновляется")
    void insuranceClaimReviewPassesSuccessfully() throws Exception {
        InsuranceClaimReviewRequestDto requestBody = InsuranceClaimUtil.getInsuranceClaimReviewRequestDto();
        InsuranceClaimReviewResponseDto responseBody = InsuranceClaimUtil.getInsuranceClaimReviewResponseDto();

        when(insuranceClaimService.reviewInsuranceClaim(
            eq(InsuranceClaimUtil.DEFAULT_PROPERTY_AGREEMENT_ID),
            eq(InsuranceClaimUtil.DEFAULT_CLAIM_ID),
            any(InsuranceClaimReviewRequestDto.class)))
            .thenReturn(responseBody);

        mockMvc.perform(patch(ConstUtil.AGREEMENTS_CLAIMS_URL,
                InsuranceClaimUtil.DEFAULT_PROPERTY_AGREEMENT_ID.toString(),
                InsuranceClaimUtil.DEFAULT_CLAIM_ID.toString())
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(requestBody)))
            .andExpect(status().isOk())
            .andExpect(jsonPath(ConstUtil.JSON_PATH_CLAIM_ID_RESPONSE).value(
                InsuranceClaimUtil.DEFAULT_CLAIM_ID.toString()));
    }
}
