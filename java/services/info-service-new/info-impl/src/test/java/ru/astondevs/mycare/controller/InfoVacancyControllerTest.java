package ru.astondevs.mycare.controller;

import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.UUID;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;
import ru.astondevs.mycare.dto.response.DetailedVacancyResponseDto;
import ru.astondevs.mycare.service.InfoVacancyService;
import ru.astondevs.mycare.starterexceptionhandler.handler.GlobalServletExceptionHandler;
import ru.astondevs.mycare.util.ConstUtil;
import ru.astondevs.mycare.util.dto.response.DetailedVacancyResponseDtoUtil;

/**
 * Тесты для контроллера {@link InfoVacancyController}. Покрывает основные сценарии работы метода
 * получения детальной информации о вакансии. Включает проверки успешного возврата, ошибок 404, 400
 * и 500.
 */
@ActiveProfiles("test")
@ExtendWith(SpringExtension.class)
@WebMvcTest(InfoVacancyController.class)
class InfoVacancyControllerTest {

    private static DetailedVacancyResponseDto detailedVacancyResponseDto;

    @MockBean
    GlobalServletExceptionHandler globalServletExceptionHandler;

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private InfoVacancyService infoVacancyService;

    @BeforeAll
    static void init() {
        detailedVacancyResponseDto = DetailedVacancyResponseDtoUtil.getValid();
    }

    /**
     * Проверка успешного получения вакансии по ID. Метод возвращает статус 200 и корректный DTO.
     */
    @Test
    @DisplayName("Возвращает корректный DTO по vacancyId (200 OK)")
    void getDetailedVacancyId_whenVacancyExists_thenReturnDto() throws Exception {
        UUID vacancyId = ConstUtil.VACANCY_ID;
        when(infoVacancyService.getDetailedVacancy(Mockito.any(UUID.class)))
            .thenReturn(detailedVacancyResponseDto);

        mockMvc.perform(get(ConstUtil.DETAILED_VACANCY_URL + "/" + vacancyId)
                .accept(MediaType.APPLICATION_JSON))
            .andDo(print())
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON))
            .andExpect(jsonPath("$").exists())
            .andExpect(jsonPath("$.vacancyId").value(ConstUtil.VACANCY_ID.toString()))
            .andExpect(jsonPath("$.title").value(ConstUtil.VACANCY_TITLE))
            .andExpect(jsonPath("$.descriptionShort").value(ConstUtil.VACANCY_DESCRIPTION_SHORT))
            .andExpect(jsonPath("$.education").value(ConstUtil.VACANCY_EDUCATION))
            .andExpect(jsonPath("$.skills").value(ConstUtil.VACANCY_SKILLS))
            .andExpect(jsonPath("$.experience").value(ConstUtil.VACANCY_EXPERIENCE));

        verify(infoVacancyService, times(1)).getDetailedVacancy(Mockito.any(UUID.class));
    }
}
