package ru.astondevs.mycare.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import java.text.MessageFormat;
import java.util.List;
import java.util.UUID;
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
import org.springframework.test.web.servlet.ResultActions;
import ru.astondevs.mycare.controller.impl.AutoInsuranceControllerImpl;
import ru.astondevs.mycare.dto.request.AutoInsuranceCreateRequest;
import ru.astondevs.mycare.dto.request.AutoInsuranceToCreateDto;
import ru.astondevs.mycare.dto.request.AutoProgramToCreateDto;
import ru.astondevs.mycare.dto.request.AutoToCreateDto;
import ru.astondevs.mycare.dto.response.InsuranceByIndividualIdResponseDto;
import ru.astondevs.mycare.dto.response.InsuranceCreationResponseDto;
import ru.astondevs.mycare.exception.InsuranceNotFoundException;
import ru.astondevs.mycare.model.entity.Auto;
import ru.astondevs.mycare.model.entity.AutoInsurance;
import ru.astondevs.mycare.model.entity.AutoProgram;
import ru.astondevs.mycare.service.AutoInsuranceService;
import ru.astondevs.mycare.starterexceptionhandler.handler.GlobalServletExceptionHandler;
import ru.astondevs.mycare.util.ConstantUtil;
import ru.astondevs.mycare.util.ExceptionMessage;
import ru.astondevs.mycare.util.dto.response.InsuranceByIndividualIdResponseDtoUtil;
import ru.astondevs.mycare.util.model.AutoInsuranceUtil;
import ru.astondevs.mycare.util.model.AutoProgramUtil;
import ru.astondevs.mycare.util.model.AutoUtil;

@ExtendWith(SpringExtension.class)
@WebMvcTest(AutoInsuranceControllerImpl.class)
class AutoInsuranceControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private AutoInsuranceService autoInsuranceService;

    @MockBean(answer = Answers.CALLS_REAL_METHODS)
    private GlobalServletExceptionHandler globalServletExceptionHandler;

    private final ObjectMapper objectMapper = createObjectMapper();

    @Test
    @DisplayName("Создание заявки на страхование: успешный сценарий")
    void createAutoInsurance_Success() throws Exception {
        // ARRANGE
        AutoInsuranceCreateRequest request = createValidRequest();
        InsuranceCreationResponseDto expectedResponse =
            new InsuranceCreationResponseDto(ConstantUtil.INSURANCE_ID);

        when(autoInsuranceService.create(any(AutoInsuranceCreateRequest.class)))
            .thenReturn(expectedResponse);

        // ACT
        ResultActions result = mockMvc.perform(post(ConstantUtil.INSURANCE_BASE_URL)
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(request)));

        // ASSERT
        result.andDo(print())
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.autoInsuranceId")
                .value(expectedResponse.autoInsuranceId().toString()));

        verify(autoInsuranceService, times(1)).create(any(AutoInsuranceCreateRequest.class));
    }

    @Test
    @DisplayName("Получение списка заявок по individualId: успешный сценарий")
    void getInsuranceByIndividualId_Success() throws Exception {
        // ARRANGE
        UUID individualId = ConstantUtil.INDIVIDUAL_ID;
        List<InsuranceByIndividualIdResponseDto> expectedList =
            InsuranceByIndividualIdResponseDtoUtil.getValidList();
        when(autoInsuranceService.getInsuranceByIndividualId(individualId))
            .thenReturn(expectedList);

        // ACT
        ResultActions result = mockMvc.perform(
            get(ConstantUtil.INSURANCE_BASE_URL + "/{individualId}", individualId));

        // ASSERT
        result.andDo(print())
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.length()").value(expectedList.size()));
    }

    @Test
    @DisplayName("Получение ошибки 404 при запросе списка заявок по individualId")
    void getInsuranceByIndividualId_NotFound() throws Exception {
        // ARRANGE
        UUID individualId = ConstantUtil.INDIVIDUAL_ID;
        when(autoInsuranceService.getInsuranceByIndividualId(individualId))
            .thenThrow(new InsuranceNotFoundException(
                    MessageFormat.format(
                        ExceptionMessage.INSURANCE_NOT_FOUND_BY_INDIVIDUAL_ID, individualId
                    )
                )
            );

        // ACT
        ResultActions result = mockMvc.perform(
            get(ConstantUtil.INSURANCE_BASE_URL + "/{individualId}", individualId));

        // ASSERT
        result.andDo(print())
            .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("Получение списка заявок по individualId: пустой список")
    void getInsuranceByIndividualId_EmptyList() throws Exception {
        // ARRANGE
        UUID individualId = ConstantUtil.INDIVIDUAL_ID;
        when(autoInsuranceService.getInsuranceByIndividualId(individualId))
            .thenReturn(List.of());

        // ACT
        ResultActions result = mockMvc.perform(
            get(ConstantUtil.INSURANCE_BASE_URL + "/{individualId}", individualId));

        // ASSERT
        result.andDo(print())
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.length()").value(0));
    }

    @Test
    @DisplayName("Получение списка заявок по individualId: невалидный UUID")
    void getInsuranceByIndividualId_InvalidUUID() throws Exception {
        // ARRANGE
        String invalidUUID = "invalid-uuid";

        // ACT
        ResultActions result = mockMvc.perform(
            get(ConstantUtil.INSURANCE_BASE_URL + "/{individualId}", invalidUUID));

        // ASSERT
        result.andDo(print())
            .andExpect(status().isBadRequest());
    }

    private AutoInsuranceCreateRequest createValidRequest() {
        return AutoInsuranceCreateRequest.builder()
            .auto(convertAutoToDto())
            .autoProgram(convertProgramToDto())
            .autoInsurance(convertInsuranceToDto())
            .build();
    }

    private AutoToCreateDto convertAutoToDto() {
        Auto auto = AutoUtil.getValid();
        return new AutoToCreateDto(
            "А123ВА",
            auto.getRegistered(),
            auto.getRegisteredCity(),
            auto.getPts(),
            auto.getVin(),
            auto.getCategory(),
            auto.getBrand(),
            auto.getModel(),
            auto.getYear(),
            auto.getModification(),
            auto.getPower()
        );
    }

    private AutoProgramToCreateDto convertProgramToDto() {
        AutoProgram program = AutoProgramUtil.getValid();
        return new AutoProgramToCreateDto(
            program.getTrafficAccident(),
            program.getAutoTheft(),
            program.getVandalism(),
            program.getFire(),
            program.getDisaster(),
            program.getFallingObjects(),
            program.getAnimalCollision(),
            program.getResponsibility()
        );
    }

    private AutoInsuranceToCreateDto convertInsuranceToDto() {
        AutoInsurance insurance = AutoInsuranceUtil.getAutoInsurance();
        return new AutoInsuranceToCreateDto(
            insurance.getIndividualId(),
            insurance.getInsuranceStatus(),
            insurance.getSumInsured(),
            insurance.getCost(),
            insurance.getInsuranceType(),
            insurance.getStartDate(),
            insurance.getEndDate(),
            insurance.getPaymentFrequency(),
            insurance.getPaymentSum()
        );
    }

    private ObjectMapper createObjectMapper() {
        return new ObjectMapper()
            .registerModule(new JavaTimeModule())
            .disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
    }
}
