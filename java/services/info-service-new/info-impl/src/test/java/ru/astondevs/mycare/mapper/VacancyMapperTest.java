package ru.astondevs.mycare.mapper;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;
import ru.astondevs.mycare.dto.response.DetailedVacancyResponseDto;
import ru.astondevs.mycare.model.entity.Vacancy;
import ru.astondevs.mycare.util.dto.response.DetailedVacancyResponseDtoUtil;
import ru.astondevs.mycare.util.model.VacancyUtil;

/**
 * Юнит тесты для {@link VacancyMapper}.
 *
 */
class VacancyMapperTest {

    private static Vacancy vacancy;
    private static DetailedVacancyResponseDto expectedDto;

    private final VacancyMapper mapper = Mappers.getMapper(VacancyMapper.class);

    @BeforeAll
    static void init() {
        vacancy = VacancyUtil.getVacancy();
        expectedDto = DetailedVacancyResponseDtoUtil.getValid();
    }

    @Test
    @DisplayName("Маппинг Vacancy в DetailedVacancyResponseDto работает корректно")
    void shouldMapVacancyToDetailedVacancyResponseDtoCorrectly() {
        DetailedVacancyResponseDto result = mapper.toDetailedVacancyResponseDto(vacancy);

        assertEquals(expectedDto.vacancyId(), result.vacancyId());
        assertEquals(expectedDto.title(), result.title());
        assertEquals(expectedDto.descriptionShort(), result.descriptionShort());
        assertEquals(expectedDto.experience(), result.experience());
        assertEquals(expectedDto.education(), result.education());
        assertEquals(expectedDto.employType(), result.employType());
        assertEquals(expectedDto.scheduleWork(), result.scheduleWork());
        assertEquals(expectedDto.placeWork().officeName(), result.placeWork().officeName());
        assertEquals(expectedDto.skills(), result.skills());
        assertEquals(expectedDto.contactName().getContactId(), result.contactName().getContactId());
    }
}
