package ru.astondevs.mycare.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.multipart;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.mockito.Answers;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.mock.web.MockPart;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import ru.astondevs.mycare.controller.impl.AutoInsuranceClaimControllerImpl;
import ru.astondevs.mycare.dto.request.ClaimRejectStatusDto;
import ru.astondevs.mycare.dto.response.AutoClaimCreationResponseDto;
import ru.astondevs.mycare.dto.response.AutoClaimInfoResponseDto;
import ru.astondevs.mycare.kafka.dto.ClaimStatusUpdateDto;
import ru.astondevs.mycare.model.enums.ClaimStatus;
import ru.astondevs.mycare.service.AutoInsuranceClaimService;
import ru.astondevs.mycare.starterexceptionhandler.handler.GlobalServletExceptionHandler;
import ru.astondevs.mycare.util.ConstantUtil;
import ru.astondevs.mycare.util.JsonTestUtils;
import ru.astondevs.mycare.util.dto.response.AutoClaimInfoResponseDtoUtil;

@RunWith(SpringRunner.class)
@WebMvcTest(AutoInsuranceClaimControllerImpl.class)
class AutoInsuranceClaimControllerTest {

    private static UUID individualId;
    private static List<AutoClaimInfoResponseDto> claimsDtoExpected;

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private AutoInsuranceClaimService autoInsuranceClaimService;

    @MockBean(answer = Answers.CALLS_REAL_METHODS)
    private GlobalServletExceptionHandler globalServletExceptionHandler;

    private final ObjectMapper objectMapper = createObjectMapper();

    private static final String BASE_URL = "/api/v1/auto-service/claims";

    @BeforeAll
    static void init() {
        individualId = ConstantUtil.INDIVIDUAL_ID;
        claimsDtoExpected = new ArrayList<>();
        claimsDtoExpected.add(AutoClaimInfoResponseDtoUtil.getValid());
        claimsDtoExpected.add(AutoClaimInfoResponseDtoUtil.getValid());
    }

    private ObjectMapper createObjectMapper() {
        ObjectMapper mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());
        mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
        return mapper;
    }

    @Test
    @DisplayName("Получение списка заявок по индивидуальному ID")
    void getClaimsByIndividualId() throws Exception {
        // ARRANGE
        when(autoInsuranceClaimService.getClaimByIndividualId(individualId))
            .thenReturn(claimsDtoExpected);

        // ACT
        ResultActions result = mockMvc.perform(get(BASE_URL)
            .param("individual_id", individualId.toString())
            .accept(MediaType.APPLICATION_JSON));

        // ASSERT
        result.andDo(print())
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$.length()").value(claimsDtoExpected.size()))
            .andExpect(jsonPath("$[0].autoAgreementNumber")
                .value(AutoClaimInfoResponseDtoUtil.getValid().autoAgreementNumber()))
            .andExpect(jsonPath("$[1].autoAgreementNumber")
                .value(AutoClaimInfoResponseDtoUtil.getValid().autoAgreementNumber()));

        verify(autoInsuranceClaimService, times(1)).getClaimByIndividualId(individualId);
    }

    @Test
    @DisplayName("Создание заявки с файлами: успешный сценарий")
    void createAutoInsuranceClaimWithFilesSuccess() throws Exception {
        // ARRANGE
        String jsonTemplate = JsonTestUtils.loadJson("/test-data/auto-claim-request.json");
        UUID autoAgreementId = UUID.randomUUID();
        String jsonRequest = JsonTestUtils.prepareRequest(jsonTemplate, "autoAgreementId",
            autoAgreementId.toString());

        MockMultipartFile file1 = new MockMultipartFile(
            "documentList", "file1.pdf", "application/pdf",
            "PDF content".getBytes(StandardCharsets.UTF_8));

        when(autoInsuranceClaimService.create(any(), anyList()))
            .thenReturn(new AutoClaimCreationResponseDto(UUID.randomUUID()));

        // ACT
        ResultActions result = mockMvc.perform(multipart(BASE_URL + "/submit-autoinsurance")
            .file(file1)
            .part(new MockPart("autoClaim", jsonRequest.getBytes(StandardCharsets.UTF_8)) {{
                getHeaders().setContentType(MediaType.APPLICATION_JSON);
            }})
            .contentType(MediaType.MULTIPART_FORM_DATA));

        // ASSERT
        result.andDo(print())
            .andExpect(status().isCreated());
    }

    @Test
    @DisplayName("Получение информации по заявке: успешный сценарий")
    void getClaimInfoByIdSuccess() throws Exception {
        // ARRANGE
        UUID claimId = UUID.randomUUID();
        AutoClaimInfoResponseDto expectedResponse = AutoClaimInfoResponseDtoUtil.getValid();
        when(autoInsuranceClaimService.getClaimInfoById(claimId)).thenReturn(expectedResponse);

        // ACT
        ResultActions result = mockMvc.perform(get(BASE_URL + "/{claimId}", claimId));

        // ASSERT
        result.andDo(print())
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.autoAgreementNumber").value(expectedResponse.autoAgreementNumber()));
    }

    @Test
    @DisplayName("Отклонение заявки: успешный сценарий")
    void rejectClaimSuccess() throws Exception {
        // ARRANGE
        UUID claimId = UUID.randomUUID();
        ClaimRejectStatusDto dto = new ClaimRejectStatusDto("Причина отклонения");

        // ACT
        ResultActions result = mockMvc.perform(patch(BASE_URL + "/{claimId}/reject", claimId)
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(dto)));

        // ASSERT
        result.andDo(print())
            .andExpect(status().isNoContent());

        verify(autoInsuranceClaimService, times(1)).rejectClaim(claimId, dto);
    }

    @Test
    @DisplayName("Обновление статуса заявки: успешный сценарий, проверка статус 204")
    void updateClaimStatusSuccess() throws Exception {
        // ARRANGE
        UUID claimId = UUID.randomUUID();
        ClaimStatusUpdateDto dto = new ClaimStatusUpdateDto(
            ClaimStatus.REJECTED, "user@example.com", "Недостаточно документов");

        // ACT
        ResultActions result = mockMvc.perform(patch(BASE_URL + "/{claimId}/update-status", claimId)
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(dto)));

        // ASSERT
        result.andExpect(status().isNoContent());

        verify(autoInsuranceClaimService, times(1))
            .updateClaimStatusWithOutbox(claimId, dto);
    }

    @Test
    @DisplayName("Обновление статуса заявки: невалидный email, проверка статус 400")
    void shouldReturnBadRequestWhenEmailIsInvalid() throws Exception {
        // ARRANGE
        UUID claimId = UUID.randomUUID();
        ClaimStatusUpdateDto dto = new ClaimStatusUpdateDto(
            ClaimStatus.REJECTED, "invalid-email", "Причина отказа");

        // ACT
        ResultActions result = mockMvc.perform(patch(BASE_URL + "/{claimId}/update-status", claimId)
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(dto)));

        // ASSERT
        result.andExpect(status().isBadRequest());

        verifyNoInteractions(autoInsuranceClaimService);
    }

    @Test
    @DisplayName("Обновление статуса заявки: нет статуса, проверка статус 400")
    void shouldReturnBadRequestWhenStatusIsNull() throws Exception {
        // ARRANGE
        String payload = JsonTestUtils.loadJson("/test-data/reject-request.json");
        UUID claimId = UUID.randomUUID();

        // ACT
        ResultActions result = mockMvc.perform(patch(BASE_URL + "/{claimId}/update-status", claimId)
            .contentType(MediaType.APPLICATION_JSON)
            .content(payload));

        // ASSERT
        result.andExpect(status().isBadRequest());

        verifyNoInteractions(autoInsuranceClaimService);
    }

    @Test
    @DisplayName("Подтверждение что сервис вызывается с корректным ID")
    void approveClaimDelegatesToService() {
        AutoInsuranceClaimControllerImpl controller =
            new AutoInsuranceClaimControllerImpl(autoInsuranceClaimService);

        UUID claimId = UUID.randomUUID();

        controller.approveClaim(claimId);

        verify(autoInsuranceClaimService, times(1)).approveClaim(claimId);
        verifyNoMoreInteractions(autoInsuranceClaimService);
    }
}
