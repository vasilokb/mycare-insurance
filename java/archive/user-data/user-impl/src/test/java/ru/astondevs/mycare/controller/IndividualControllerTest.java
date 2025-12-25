package ru.astondevs.mycare.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.times;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.time.Instant;
import java.time.LocalDate;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import ru.astondevs.mycare.dto.individual.archive.IndividualArchiveDto;
import ru.astondevs.mycare.dto.individual.IndividualDto;
import ru.astondevs.mycare.service.IndividualArchiveService;
import ru.astondevs.mycare.service.IndividualService;
import java.util.UUID;

/**
 * Модульные тесты для {@linkplain IndividualController}
 *
 * @author Filipp Stavcev
 */
@WebMvcTest(IndividualController.class)
public class IndividualControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private IndividualService individualService;

    @MockBean
    private IndividualArchiveService individualArchiveService;

    @Autowired
    private ObjectMapper objectMapper;

    private IndividualDto individualDto;
    private IndividualArchiveDto individualArchiveDto;
    private UUID individualId;

    @BeforeEach
    void setUp() {
        individualId = UUID.randomUUID();
        individualDto = new IndividualDto();
        individualDto.setIndividualId(individualId);
        individualArchiveDto = new IndividualArchiveDto();
    }

    @Test
    void getIndividual() throws Exception {
        Mockito.when(individualService.get(individualId)).thenReturn(individualDto);

        mockMvc.perform(get("/api/v1/user-service/{individualId}", individualId))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON))
            .andExpect(jsonPath("$.individualId").value(individualId.toString()));
    }

    @Test
    void updateIndividualPassportData() throws Exception {
        individualArchiveDto.setIndividualId(UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        individualArchiveDto.setFirstName("string");
        individualArchiveDto.setLastName("string");
        individualArchiveDto.setMiddleName("string");
        individualArchiveDto.setSeries("string");
        individualArchiveDto.setNumber("string");
        individualArchiveDto.setIssuedBy("string");
        individualArchiveDto.setIssueDate(LocalDate.of(2024, 7, 9));
        individualArchiveDto.setValidUntil(LocalDate.of(2024, 7, 9));
        individualArchiveDto.setDeactivationDate(Instant.parse("2024-07-09T20:29:47.911Z"));

        mockMvc.perform(put("/api/v1/user-service/individuals/{individualId}", individualId)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(individualArchiveDto)))
            .andExpect(status().isOk());

        ArgumentCaptor<IndividualArchiveDto> captor = ArgumentCaptor.forClass(IndividualArchiveDto.class);
        verify(individualArchiveService, times(1))
            .updateIndividualData(eq(individualId), captor.capture());

        IndividualArchiveDto capturedDto = captor.getValue();
        assertEquals(individualArchiveDto.getIndividualId(), capturedDto.getIndividualId());
        assertEquals(individualArchiveDto.getFirstName(), capturedDto.getFirstName());
        assertEquals(individualArchiveDto.getLastName(), capturedDto.getLastName());
        assertEquals(individualArchiveDto.getMiddleName(), capturedDto.getMiddleName());
        assertEquals(individualArchiveDto.getSeries(), capturedDto.getSeries());
        assertEquals(individualArchiveDto.getNumber(), capturedDto.getNumber());
        assertEquals(individualArchiveDto.getIssuedBy(), capturedDto.getIssuedBy());
        assertEquals(individualArchiveDto.getIssueDate(), capturedDto.getIssueDate());
        assertEquals(individualArchiveDto.getValidUntil(), capturedDto.getValidUntil());
        assertEquals(individualArchiveDto.getDeactivationDate(), capturedDto.getDeactivationDate());
    }
}
