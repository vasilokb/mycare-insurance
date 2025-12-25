package ru.astondevs.mycare.repository;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Optional;
import java.util.UUID;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import ru.astondevs.mycare.model.entity.Vacancy;
import ru.astondevs.mycare.util.ConstUtil;

/**
 * Интеграционные тесты для {@link InfoVacancyRepository}.
 *
 */
class InfoVacancyRepositoryTest extends IntegrationTest {

    @Autowired
    private InfoVacancyRepository repository;

    @Test
    @DisplayName("Возвращает вакансию по существующему id")
    void shouldReturnVacancy_whenVacancyExists() {
        UUID vacancyId = ConstUtil.VACANCY_ID;

        Optional<Vacancy> optionalVacancy = repository.findById(vacancyId);

        assertThat(optionalVacancy).isPresent();
    }

    @Test
    @DisplayName("Возвращает пустой объект, если вакансии с таким id нет")
    void shouldReturnEmpty_whenVacancyDoesNotExist() {
        UUID vacancyId = ConstUtil.VACANCY_ID_FAKE;

        Optional<Vacancy> optionalVacancy = repository.findById(vacancyId);

        assertThat(optionalVacancy).isNotPresent();
    }
}
