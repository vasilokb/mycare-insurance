package ru.astondevs.mycare.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.time.LocalDateTime;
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
import org.springframework.test.web.servlet.ResultMatcher;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import ru.astondevs.mycare.dto.person.PersonForContactUpdateDto;
import ru.astondevs.mycare.service.impl.PersonForContactService;
import java.time.LocalDate;
import java.util.UUID;

/**
 * Модульные тесты для {@linkplain PersonForContactController}
 *
 * @author Filipp Stavcev
 */
@WebMvcTest(PersonForContactController.class)
public class PersonForContactControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private PersonForContactService service;

    @Autowired
    private ObjectMapper objectMapper;

    private static UUID companyId;

    @BeforeAll
    static void setUpBeforeAll() {
        companyId = UUID.randomUUID();
    }

    @Test
    void updatePersonForContact() throws Exception {
        PersonForContactUpdateDto validDto = createValidPersonForContactUpdateDto();

        Mockito.doNothing().when(service).updatePersonForContact(Mockito.any(UUID.class),
            Mockito.any(PersonForContactUpdateDto.class));

        performRequest(put("/api/v1/user-service/personForContact/{companyId}", companyId),
            validDto, status().isOk());
    }

    @Test
    void addPersonForContact() throws Exception {
        PersonForContactUpdateDto validDto = createValidPersonForContactUpdateDto();

        Mockito.doNothing().when(service).create(Mockito.any(UUID.class),
            Mockito.any(PersonForContactUpdateDto.class));

        performRequest(post("/api/v1/user-service/personForContact/{companyId}", companyId),
            validDto, status().isOk());
    }

    @Test
    void updatePersonForContact_InvalidInput() throws Exception {
        PersonForContactUpdateDto invalidDto = createInvalidPersonForContactUpdateDto();

        performRequest(put("/api/v1/user-service/personForContact/{companyId}", companyId),
            invalidDto, status().isBadRequest());
    }

    @Test
    void addPersonForContact_InvalidInput() throws Exception {
        PersonForContactUpdateDto invalidDto = createInvalidPersonForContactUpdateDto();

        performRequest(post("/api/v1/user-service/personForContact/{companyId}", companyId),
            invalidDto, status().isBadRequest());
    }

    private void performRequest(@NotNull MockHttpServletRequestBuilder requestBuilder,
        PersonForContactUpdateDto dto,
        ResultMatcher expectedStatus) throws Exception {
        mockMvc.perform(requestBuilder
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(dto)))
            .andExpect(expectedStatus);
    }

    @Contract(" -> new")
    private @NotNull PersonForContactUpdateDto createInvalidPersonForContactUpdateDto() {
        return new PersonForContactUpdateDto(
            null,
            "string",
            "string",
            "string",
            LocalDateTime.now(),
            true,
            true,
            "stringstri",
            "stringstri",
            "string",
            LocalDate.now(),
            LocalDate.now(),
            LocalDate.now()
        );
    }

    @Contract(" -> new")
    private @NotNull PersonForContactUpdateDto createValidPersonForContactUpdateDto() {
        return new PersonForContactUpdateDto(
            "string",
            "string",
            "string",
            "string",
            LocalDateTime.now(),
            true,
            true,
            "stringstri",
            "stringstri",
            "string",
            LocalDate.now(),
            LocalDate.now(),
            LocalDate.now()
        );
    }
}
