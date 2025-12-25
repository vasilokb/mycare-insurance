package ru.astondevs.mycare.repository;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import ru.astondevs.mycare.model.entity.Office;
import ru.astondevs.mycare.util.ConstUtil;


/**
 * Интеграционные тесты для {@link InfoOfficeRepository}.
 *
 */
public class InfoOfficeRepositoryTest extends IntegrationTest {

    @Autowired
    private InfoOfficeRepository officeRepository;

    @Test
    @DisplayName("Возвращает офисы по существующему городу")
    void shouldReturnOffices_whenCityExists() {
        String cityName = ConstUtil.CITY_NAME.toLowerCase();

        List<Office> offices = officeRepository.findByCityNameIgnoreCase(cityName);

        assertThat(offices)
            .isNotEmpty()
            .allMatch(office -> office.getCity().getName().equalsIgnoreCase(ConstUtil.CITY_NAME));
    }

    @Test
    @DisplayName("Возвращает пустой список, если город не найден")
    void shouldReturnEmptyList_whenCityDoesNotExist() {
        String cityName = ConstUtil.FAKE_CITY_NAME.toLowerCase();

        List<Office> offices = officeRepository.findByCityNameIgnoreCase(cityName);

        assertThat(offices).isEmpty();
    }
}
