package ru.astondevs.mycare.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.time.LocalDate;
import java.util.List;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.test.web.servlet.MockMvc;
import ru.astondevs.mycare.dto.InsuranceClaimDto;
import ru.astondevs.mycare.dto.request.InsuranceClaimRequest;
import ru.astondevs.mycare.dto.response.InsuranceClaimResponse;
import ru.astondevs.mycare.model.enums.InsuranceStatus;
import ru.astondevs.mycare.service.impl.InsuranceClaimServiceImpl;
import ru.astondevs.mycare.starterexceptionhandler.handler.ExceptionHandlerDelegate;
import ru.astondevs.mycare.util.ConstUtil;
import ru.astondevs.mycare.util.InsuranceClaimTestUtil;

@WebMvcTest(InsuranceClaimController.class)
@AutoConfigureMockMvc(addFilters = false)
public class InsuranceClaimControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private InsuranceClaimServiceImpl service;

    @MockBean
    private ExceptionHandlerDelegate exceptionHandlerDelegate;

    @Autowired
    private InsuranceClaimController insuranceClaimController;

    @Autowired
    private ObjectMapper objectMapper;

    @DisplayName("Успешное создание заявки на страховую выплату для коммерческой недвижимости")
    @Test
    public void testCreateCommercialProperty() throws Exception {
        InsuranceClaimRequest request = InsuranceClaimTestUtil.getInsuranceClaimRequest();
        InsuranceClaimDto responseDto = InsuranceClaimTestUtil.getInsuranceClaimDto();

        when(service.create(any(InsuranceClaimRequest.class))).thenReturn(responseDto);

        mockMvc.perform(post(ConstUtil.SUBMIT_COMMERCIAL_PROPERTY_URL)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$").value(ConstUtil.TEST_CLAIM_ID.toString()));

        verify(service).create(any(InsuranceClaimRequest.class));
    }

    @DisplayName("Должен вернуть ошибку 400 при некорректных данных заявки")
    @Test
    public void testCreateCommercialProperty_shouldReturnBadRequest() throws Exception {
        InsuranceClaimRequest invalidRequest = InsuranceClaimTestUtil.getInvalidInsuranceClaimRequest();

        mockMvc.perform(post(ConstUtil.SUBMIT_COMMERCIAL_PROPERTY_URL)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(invalidRequest)))
            .andExpect(status().isBadRequest());
    }

    @DisplayName("Успешный поиск заявок на страховую выплату с фильтром")
    @Test
    void findClaimsByFiltersWithAllParametersReturnsFilteredClaims() {
        InsuranceStatus status = InsuranceStatus.APPROVED;
        LocalDate dateFrom = LocalDate.of(2024, 1, 1);
        LocalDate dateTo = LocalDate.of(2024, 12, 31);
        Pageable pageable = PageRequest.of(0, 10, Sort.by(Sort.Direction.DESC, "dateOfClaim"));

        InsuranceClaimResponse claim1 = new InsuranceClaimResponse();
        InsuranceClaimResponse claim2 = new InsuranceClaimResponse();
        List<InsuranceClaimResponse> expectedClaims = List.of(claim1, claim2);

        when(service.findByFilters(eq(status), eq(dateFrom), eq(dateTo), eq(pageable)))
            .thenReturn(expectedClaims);

        ResponseEntity<List<InsuranceClaimResponse>> response =
            insuranceClaimController.findClaimsByFilters(status, dateFrom, dateTo, pageable);

        Assertions.assertNotNull(response);
        Assertions.assertEquals(200, response.getStatusCode().value());
        Assertions.assertEquals(expectedClaims, response.getBody());
        verify(service).findByFilters(status, dateFrom, dateTo, pageable);
    }

    @DisplayName("Успешный поиск заявок на страховую выплату с фильтром без дат")
    @Test
    void findClaimsByFiltersWithoutDateFiltersReturnsClaims() {
        InsuranceStatus status = InsuranceStatus.PENDING;
        Pageable pageable = PageRequest.of(0, 20, Sort.by(Sort.Direction.DESC, "dateOfClaim"));

        InsuranceClaimResponse claim1 = new InsuranceClaimResponse();
        List<InsuranceClaimResponse> expectedClaims = List.of(claim1);

        when(service.findByFilters(eq(status), eq(null), eq(null), eq(pageable)))
            .thenReturn(expectedClaims);

        ResponseEntity<List<InsuranceClaimResponse>> response =
            insuranceClaimController.findClaimsByFilters(status, null, null, pageable);

        Assertions.assertNotNull(response);
        Assertions.assertEquals(200, response.getStatusCode().value());
        Assertions.assertEquals(expectedClaims, response.getBody());
        verify(service).findByFilters(status, null, null, pageable);
    }

    @DisplayName("Успешный поиск заявок на страховую выплату с одной датой")
    @Test
    void findClaimsByFiltersWithOnlyDateFromReturnsClaims() {
        InsuranceStatus status = InsuranceStatus.REJECTED;
        LocalDate dateFrom = LocalDate.of(2024, 6, 1);
        Pageable pageable = PageRequest.of(1, 5);

        InsuranceClaimResponse claim1 = new InsuranceClaimResponse();
        InsuranceClaimResponse claim2 = new InsuranceClaimResponse();
        List<InsuranceClaimResponse> expectedClaims = List.of(claim1, claim2);

        when(service.findByFilters(eq(status), eq(dateFrom), eq(null), eq(pageable)))
            .thenReturn(expectedClaims);

        ResponseEntity<List<InsuranceClaimResponse>> response =
            insuranceClaimController.findClaimsByFilters(status, dateFrom, null, pageable);

        Assertions.assertNotNull(response);
        Assertions.assertEquals(200, response.getStatusCode().value());
        Assertions.assertEquals(expectedClaims, response.getBody());
        verify(service).findByFilters(status, dateFrom, null, pageable);
    }

    @DisplayName("Возвращает bad request если формат даты не валидный")
    @Test
    void findClaimsByFiltersWithInvalidDateFormatShouldReturnBadRequest() throws Exception {
        InsuranceStatus status = InsuranceStatus.PENDING;
        mockMvc.perform(get("/api/v1/property-service/claims/filter/{status}", status)
                .param("dateFrom", "invalid-date-format")
                .contentType(MediaType.APPLICATION_JSON))
            .andExpect(status().isBadRequest());
    }

    @DisplayName("Возвращает пустой лист если дата начала после даты конца")
    @Test
    void findClaimsByFiltersWithDateFromAfterDateToShouldReturnEmptyList() throws Exception {
        LocalDate dateFrom = LocalDate.of(2023, 12, 31);
        LocalDate dateTo = LocalDate.of(2023, 1, 1);

        when(service.findByFilters(eq(InsuranceStatus.APPROVED), eq(dateFrom), eq(dateTo), any(Pageable.class)))
            .thenReturn(List.of());

        mockMvc.perform(get("/api/v1/property-service/claims/filter/APPROVED")
                .param("dateFrom", "2023-12-31")
                .param("dateTo", "2023-01-01")
                .contentType(MediaType.APPLICATION_JSON))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.length()").value(0));
    }
}
