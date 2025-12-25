package ru.astondevs.mycare.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import ru.astondevs.mycare.dto.PropertyInsuranceDto;
import ru.astondevs.mycare.dto.PropertyInsuranceSaveDto;
import ru.astondevs.mycare.dto.request.apartment.ApartmentInsuranceRequestBody;
import ru.astondevs.mycare.dto.response.PropertyInsuranceByIndividualIdResponseDto;
import ru.astondevs.mycare.dto.response.PropertyInsuranceCreationResponseDto;
import ru.astondevs.mycare.dto.response.PropertyTypeInsuranceDto;
import ru.astondevs.mycare.exception.notfound.PropertyInsuranceNotFoundException;
import ru.astondevs.mycare.model.enums.PropertyType;
import ru.astondevs.mycare.service.PropertyInsuranceService;
import ru.astondevs.mycare.starterexceptionhandler.exception.NotFoundException;
import ru.astondevs.mycare.starterexceptionhandler.handler.ExceptionHandlerDelegate;
import ru.astondevs.mycare.util.ConstUtil;
import ru.astondevs.mycare.util.PropertyInsuranceTestUtil;

@WebMvcTest(PropertyInsuranceController.class)
public class PropertyInsuranceControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ExceptionHandlerDelegate exceptionHandlerDelegate;

    @MockBean
    private PropertyInsuranceService service;

    @Autowired
    private ObjectMapper objectMapper;

    @Nested
    @DisplayName("Тесты на создание полиса страхования недвижимости")
    class CreatePropertyInsuranceTests {

        @Test
        @DisplayName("Должен успешно создать полис страхования недвижимости")
        void createPropertyInsurance_shouldReturnSuccess() throws Exception {
            ApartmentInsuranceRequestBody request = PropertyInsuranceTestUtil.getApartmentInsuranceRequestBody();
            PropertyInsuranceCreationResponseDto responseDto = PropertyInsuranceTestUtil.getPropertyInsuranceCreationResponseDto();

            when(service.createApartmentInsurance(
                any(ApartmentInsuranceRequestBody.class))).thenReturn(responseDto);

            mockMvc.perform(post(ConstUtil.PROPERTY_INSURANCE_BASE_URL)
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.propertyInsuranceId").value(
                    responseDto.propertyInsuranceId().toString()));
        }

        @Test
        @DisplayName("Должен вернуть ошибку 400 при некорректных данных запроса")
        void createPropertyInsurance_shouldReturnBadRequest() throws Exception {
            ApartmentInsuranceRequestBody invalidRequest = PropertyInsuranceTestUtil.getInvalidApartmentInsuranceRequestBody();

            mockMvc.perform(post(ConstUtil.PROPERTY_INSURANCE_BASE_URL)
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(objectMapper.writeValueAsString(invalidRequest)))
                .andExpect(status().isBadRequest());
        }
    }

    @Nested
    @DisplayName("Тесты на продление полиса страхования")
    class SavePropertyInsuranceRenewTests {

        @Test
        @DisplayName("Должен успешно продлить полис страхования и вернуть ID")
        void savePropertyInsuranceRenew_shouldReturnSuccess() throws Exception {
            PropertyInsuranceSaveDto insuranceSaveDto = PropertyInsuranceTestUtil.getPropertyInsuranceSaveDto();
            UUID generatedId = UUID.randomUUID();

            when(
                service.savePropertyInsuranceRenew(any(PropertyInsuranceSaveDto.class))).thenReturn(
                generatedId);

            mockMvc.perform(post(ConstUtil.PROPERTY_INSURANCE_RENEW_URL)
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(objectMapper.writeValueAsString(insuranceSaveDto)))
                .andExpect(status().isOk())
                .andExpect(content().json("\"" + generatedId + "\""));

            verify(service).savePropertyInsuranceRenew(any(PropertyInsuranceSaveDto.class));
        }

        @Test
        @DisplayName("Должен вернуть ошибку 400 при некорректных данных продления")
        void savePropertyInsuranceRenew_shouldReturnBadRequest() throws Exception {
            PropertyInsuranceSaveDto invalidDto = PropertyInsuranceTestUtil.getInvalidPropertyInsuranceSaveDto();

            mockMvc.perform(post(ConstUtil.PROPERTY_INSURANCE_RENEW_URL)
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(objectMapper.writeValueAsString(invalidDto)))
                .andExpect(status().isBadRequest());
        }
    }

    @Nested
    @DisplayName("Тесты на получение страховок по ID пользователя")
    class GetPropertyInsurancesByIndividualIdTests {

        @Test
        @DisplayName("Должен успешно вернуть список страховок по ID пользователя")
        void getPropertyInsurancesByIndividualId_shouldReturnSuccess() throws Exception {
            UUID individualId = PropertyInsuranceTestUtil.DEFAULT_INDIVIDUAL_ID;
            PropertyInsuranceDto insuranceDto = PropertyInsuranceTestUtil.getPropertyInsuranceDto();

            when(service.propertyById(individualId)).thenReturn(List.of(insuranceDto));

            mockMvc.perform(get(ConstUtil.PROPERTY_INSURANCE_AGREEMENTS_URL)
                    .param("individualId", individualId.toString()))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath(ConstUtil.JSON_PATH_PROPERTY_INSURANCE_ID)
                    .value(insuranceDto.getPropertyInsuranceId().toString()))
                .andExpect(jsonPath(ConstUtil.JSON_PATH_INDIVIDUAL_ID)
                    .value(insuranceDto.getIndividualId().toString()))
                .andExpect(jsonPath(ConstUtil.JSON_PATH_COST)
                    .value(ConstUtil.TEST_COST))
                .andExpect(jsonPath(ConstUtil.JSON_PATH_INSURANCE_STATUS)
                    .value(ConstUtil.TEST_INSURANCE_STATUS))
                .andExpect(jsonPath(ConstUtil.JSON_PATH_SUM_INSURED)
                    .value(ConstUtil.TEST_SUM_INSURED));
        }

        @Test
        @DisplayName("Должен вернуть пустой список при отсутствии страховок у пользователя")
        void getPropertyInsurancesByIndividualId_shouldReturnEmptyList() throws Exception {
            UUID individualId = PropertyInsuranceTestUtil.DEFAULT_INDIVIDUAL_ID;

            when(service.propertyById(individualId)).thenReturn(Collections.emptyList());

            mockMvc.perform(get(ConstUtil.PROPERTY_INSURANCE_AGREEMENTS_URL)
                    .param("individualId", individualId.toString()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$").isEmpty());
        }
    }

    @Nested
    @DisplayName("Тесты на получение заявок по ID пользователя")
    class GetInsuranceByIndividualIdTests {

        @Test
        @DisplayName("Должен успешно вернуть список заявок по ID пользователя")
        void getInsuranceByIndividualId_shouldReturnSuccess() throws Exception {
            UUID individualId = PropertyInsuranceTestUtil.DEFAULT_INDIVIDUAL_ID;
            PropertyInsuranceByIndividualIdResponseDto responseDto = PropertyInsuranceTestUtil.getPropertyInsuranceByIndividualIdResponseDto();

            when(service.getInsuranceByIndividualId(individualId)).thenReturn(List.of(responseDto));

            mockMvc.perform(get(ConstUtil.PROPERTY_INSURANCE_BY_ID_URL, individualId))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath(ConstUtil.JSON_PATH_PROPERTY_INSURANCE_ID)
                    .value(responseDto.propertyInsuranceId().toString()))
                .andExpect(jsonPath(ConstUtil.JSON_PATH_INDIVIDUAL_ID)
                    .value(responseDto.individualId().toString()))
                .andExpect(jsonPath(ConstUtil.JSON_PATH_INSURANCE_STATUS)
                    .value(ConstUtil.TEST_INSURANCE_STATUS))
                .andExpect(jsonPath(ConstUtil.JSON_PATH_SUM_INSURED)
                    .value(ConstUtil.TEST_SUM_INSURED))
                .andExpect(jsonPath(ConstUtil.JSON_PATH_COST)
                    .value(ConstUtil.TEST_COST));
        }
    }

    @Nested
    @DisplayName("Тесты на получение заявок по типу недвижимости и ID пользователя")
    class GetInsurancesByTypeAndIndividualIdTests {

        @Test
        @DisplayName("Должен успешно вернуть список заявок по типу недвижимости и ID пользователя")
        void getInsurancesByTypeAndIndividualId_shouldReturnSuccess() throws Exception {
            UUID individualId = PropertyInsuranceTestUtil.DEFAULT_INDIVIDUAL_ID;
            PropertyType propertyType = PropertyInsuranceTestUtil.DEFAULT_PROPERTY_TYPE;
            PropertyTypeInsuranceDto insuranceDto = PropertyInsuranceTestUtil.getPropertyTypeInsuranceDto();

            when(service.getInsurancesByTypeAndIndividualId(individualId, propertyType))
                .thenReturn(List.of(insuranceDto));

            mockMvc.perform(get(ConstUtil.PROPERTY_INSURANCE_BASE_URL)
                    .param("individualId", individualId.toString())
                    .param("propertyType", propertyType.toString()))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath(ConstUtil.JSON_PATH_PROPERTY_TYPE)
                    .value(propertyType.toString()))
                .andExpect(jsonPath(ConstUtil.JSON_PATH_CITY)
                    .value(ConstUtil.TEST_CITY))
                .andExpect(jsonPath(ConstUtil.JSON_PATH_STREET)
                    .value(ConstUtil.TEST_STREET))
                .andExpect(jsonPath(ConstUtil.JSON_PATH_SUM_INSURED)
                    .value(ConstUtil.TEST_SUM_INSURED))
                .andExpect(jsonPath(ConstUtil.JSON_PATH_COST)
                    .value(ConstUtil.TEST_COST));
        }

        @Test
        @DisplayName("Должен вернуть 400 при некорректных параметрах запроса")
        void getInsurancesByTypeAndIndividualId_shouldReturnBadRequest() throws Exception {
            mockMvc.perform(get(ConstUtil.PROPERTY_INSURANCE_BASE_URL)
                    .param("individualId", "invalid-uuid")
                    .param("propertyType", "INVALID_TYPE"))
                .andExpect(status().isBadRequest());
        }
    }
}
