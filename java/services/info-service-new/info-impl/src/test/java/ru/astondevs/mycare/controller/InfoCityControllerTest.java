package ru.astondevs.mycare.controller;

import static org.hamcrest.Matchers.hasSize;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.ArrayList;
import java.util.List;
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
import ru.astondevs.mycare.controller.impl.InfoCityControllerImpl;
import ru.astondevs.mycare.dto.response.CityResponseDto;
import ru.astondevs.mycare.service.InfoCityService;
import ru.astondevs.mycare.starterexceptionhandler.handler.GlobalServletExceptionHandler;
import ru.astondevs.mycare.util.ConstUtil;

/**
 * Unit-тесты для {@link InfoCityController}.
 * <p>
 * Проверяются следующие сценарии:
 * <ul>
 *   <li>Возврат корректного списка DTO городов</li>
 *   <li>Возврат пустого списка при отсутствии городов</li>
 * </ul>
 */
@RunWith(SpringRunner.class)
@WebMvcTest(InfoCityControllerImpl.class)
@ActiveProfiles("test")
class InfoCityControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    GlobalServletExceptionHandler globalServletExceptionHandler;

    @MockBean
    private InfoCityService infoCityService;

    private static List<CityResponseDto> citiesDtoExpected;

    @BeforeAll
    static void init() {
        citiesDtoExpected = new ArrayList<>();
        citiesDtoExpected.add(CityResponseDto.builder().name(ConstUtil.CITIES_ARRAY[0]).build());
        citiesDtoExpected.add(CityResponseDto.builder().name(ConstUtil.CITIES_ARRAY[1]).build());
    }

    @Test
    @DisplayName("Should return a valid DTO array list with cities")
    void shouldReturnCitiesList_whenServiceReturnsCities() throws Exception {
        when(infoCityService.getAllCities()).thenReturn(citiesDtoExpected);

        mockMvc.perform(get(ConstUtil.CITES_URL)
                .accept(MediaType.APPLICATION_JSON))
            .andDo(print())
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON))
            .andExpect(jsonPath("$").exists())
            .andExpect(jsonPath("$[0].name").value(ConstUtil.CITIES_ARRAY[0]))
            .andExpect(jsonPath("$[1].name").value(ConstUtil.CITIES_ARRAY[1]))
            .andExpect(jsonPath("$", hasSize(ConstUtil.CITIES_ARRAY.length)));

        verify(infoCityService, times(1)).getAllCities();
    }

    @Test
    @DisplayName("Should return an empty list when service returns no cities")
    void shouldReturnEmptyList_whenServiceReturnsEmpty() throws Exception {
        when(infoCityService.getAllCities()).thenReturn(new ArrayList<>());

        mockMvc.perform(get(ConstUtil.CITES_URL)
                .accept(MediaType.APPLICATION_JSON))
            .andDo(print())
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$", hasSize(0)));

        verify(infoCityService, times(1)).getAllCities();
    }
}
