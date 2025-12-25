package ru.astondevs.mycare.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.UUID;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.test.web.servlet.ResultMatcher;
import ru.astondevs.mycare.dto.phone.PhoneAddDto;
import ru.astondevs.mycare.dto.phone.PhoneDto;
import ru.astondevs.mycare.dto.phone.PhoneIdDto;
import ru.astondevs.mycare.dto.phone.PhoneToCreateDto;
import ru.astondevs.mycare.enums.PhoneType;
import ru.astondevs.mycare.service.impl.PhoneService;

/**
 * Модульные тесты для {@linkplain PhoneController}
 *
 * @author Filipp Stavcev
 */
@WebMvcTest(PhoneController.class)
public class PhoneControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private PhoneService service;

    @Autowired
    private ObjectMapper objectMapper;

    private static UUID individualId;
    private static UUID companyId;

    @BeforeAll
    static void setUpBeforeAll() {
        individualId = UUID.randomUUID();
        companyId = UUID.randomUUID();
    }

    @Test
    void addPhoneToIndividual() throws Exception {
        PhoneToCreateDto validPhoneToCreateDto = createValidPhoneToCreateDto();
        Mockito.doNothing().when(service).addPhone(Mockito.any(UUID.class),
            Mockito.any(PhoneToCreateDto.class));
        performRequest(post("/api/v1/user-service/individuals/{individualId}/phones", individualId),
            validPhoneToCreateDto, status().isCreated());
    }

    @Test
    void addPhoneToIndividual_InvalidInput() throws Exception {
        PhoneToCreateDto invalidPhoneToCreateDto = createInvalidPhoneToCreateDto();
        performRequest(post("/api/v1/user-service/individuals/{individualId}/phones", individualId),
            invalidPhoneToCreateDto, status().isBadRequest());
    }

    @Test
    void addPhoneToCompany() throws Exception {
        PhoneDto validPhoneDto = createValidPhoneDto();
        Mockito.doNothing().when(service).create(Mockito.any(UUID.class), Mockito.any(PhoneDto.class));
        performRequest(post("/api/v1/user-service/phones/{companyId}", companyId),
            validPhoneDto, status().isOk());
    }

    @Test
    void addPhoneToCompany_InvalidInput() throws Exception {
        PhoneDto invalidPhoneDto = createInvalidPhoneDto();
        performRequest(post("/api/v1/user-service/phones/{companyId}", companyId),
            invalidPhoneDto, status().isBadRequest());
    }

    @Test
    void addPhoneToClient() throws Exception {
        PhoneAddDto validPhoneAddDto = createValidPhoneAddDto();
        PhoneIdDto phoneIdDto = new PhoneIdDto(UUID.randomUUID());
        Mockito.when(service.createPhoneToClient(Mockito.any(PhoneAddDto.class))).thenReturn(phoneIdDto);

        performRequest(post("/api/v1/user-service/client/phones"),
            validPhoneAddDto, status().isCreated());
    }

    private void performRequest(@NotNull MockHttpServletRequestBuilder requestBuilder, Object dto,
        ResultMatcher expectedStatus) throws Exception {
        mockMvc.perform(requestBuilder
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(dto)))
            .andExpect(expectedStatus);
    }

    @Contract(" -> new")
    private @NotNull PhoneToCreateDto createValidPhoneToCreateDto() {
        return new PhoneToCreateDto(PhoneType.MOBILE, "string");
    }

    @Contract(" -> new")
    private @NotNull PhoneToCreateDto createInvalidPhoneToCreateDto() {
        return new PhoneToCreateDto(null, "string");
    }

    @Contract(" -> new")
    private @NotNull PhoneDto createValidPhoneDto() {
        return new PhoneDto(PhoneType.MOBILE, "string");
    }

    @Contract(" -> new")
    private @NotNull PhoneDto createInvalidPhoneDto() {
        return new PhoneDto(null, "string");
    }

    @Contract(" -> new")
    private @NotNull PhoneAddDto createValidPhoneAddDto() {
        return new PhoneAddDto(UUID.randomUUID(), PhoneType.MOBILE, "string");
    }
}
