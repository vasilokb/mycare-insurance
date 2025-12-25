package ru.astondevs.mycare.controller;

import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.UUID;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;
import ru.astondevs.mycare.dto.response.DeleteOfficeResponseDto;
import ru.astondevs.mycare.dto.response.OfficeInfoResponseDto;
import ru.astondevs.mycare.service.InfoOfficeService;
import ru.astondevs.mycare.starterexceptionhandler.handler.GlobalServletExceptionHandler;
import ru.astondevs.mycare.util.ConstUtil;
import ru.astondevs.mycare.util.dto.response.OfficeInfoResponseDtoUtil;

@ActiveProfiles("test")
@RunWith(SpringRunner.class)
@WebMvcTest(InfoOfficeController.class)
class InfoOfficeControllerTest {

    private static OfficeInfoResponseDto officeDtoExpected;

    @MockBean
    GlobalServletExceptionHandler globalServletExceptionHandler;

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private InfoOfficeService infoOfficeService;

    @BeforeAll
    static void init() {
        officeDtoExpected = OfficeInfoResponseDtoUtil.getValid();
    }

    @Test
    @DisplayName("Should return a valid DTO by officeId")
    void getOfficeById() throws Exception {
        when(infoOfficeService.getOfficeById(ConstUtil.OFFICE_ID)).thenReturn(officeDtoExpected);
        System.out.println(ConstUtil.OFFICE_URL + "/" + ConstUtil.OFFICE_ID);
        mockMvc.perform(get(ConstUtil.OFFICE_URL + "/" + ConstUtil.OFFICE_ID)
                .accept(MediaType.APPLICATION_JSON))
            .andDo(print())
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON))
            .andExpect(jsonPath("$").exists())
            .andExpect(jsonPath("$.officeId").value(ConstUtil.OFFICE_ID.toString()))
            .andExpect(jsonPath("$.officeName").value(officeDtoExpected.officeName()))
            .andExpect(jsonPath("$.email").value(officeDtoExpected.email()))
            .andExpect(jsonPath("$.phoneNumber").value(officeDtoExpected.phoneNumber()));

        verify(infoOfficeService, times(1)).getOfficeById(ConstUtil.OFFICE_ID);
    }

    private final String validUUID = "550e8400-e29b-41d4-a716-446655440000";

    @Test
    void deleteOfficeById_shouldReturn200WhenOfficeDeletedSuccessfully() throws Exception {
        UUID uuid = UUID.fromString(validUUID);
        DeleteOfficeResponseDto responseDto = new DeleteOfficeResponseDto(
            uuid, "Офис с указанным идентификатором был успешно удален из системы.");

        when(infoOfficeService.deleteOfficeById(validUUID)).thenReturn(responseDto);

        mockMvc.perform(delete(ConstUtil.OFFICE_URL + "/{officeId}", validUUID)
                .accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON))
            .andExpect(jsonPath("$.officeId").value(validUUID))
            .andExpect(jsonPath("$.message").value(responseDto.message()));

        verify(infoOfficeService, times(1)).deleteOfficeById(validUUID);
    }

    @Test
    @DisplayName("200 OK для валидного cityName")
    void shouldReturnOkForValidCity() throws Exception {
        mockMvc.perform(get("/api/v1/info-service-new/offices/by-city")
                .param("cityName", "Москва"))
            .andExpect(status().isOk());
    }
}
