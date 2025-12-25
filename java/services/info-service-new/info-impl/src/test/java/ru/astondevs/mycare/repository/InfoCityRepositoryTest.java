package ru.astondevs.mycare.repository;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Optional;
import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import ru.astondevs.mycare.model.entity.City;
import ru.astondevs.mycare.util.ConstUtil;

/**
 * Интеграционные тесты для {@link InfoCityRepository}.
 *
 */
class InfoCityRepositoryTest extends IntegrationTest {

    @Autowired
    private InfoCityRepository infoCityRepository;

    @BeforeEach
    void setUp() {
        City city = new City();
        city.setCityId(UUID.fromString("00cf946b-9fa0-475f-8ef0-60bdf5898a42"));
        city.setName("Самара");
        city.setCountry("Россия");
        city.setRegion("Самарская область");
        city.setDistrict("Советский район");

        infoCityRepository.save(city);
    }

    @Test
    @DisplayName("Поиск города по имени: успешно найден")
    void findByName_ShouldReturnCity_WhenCityExists() {
        Optional<City> result = infoCityRepository.findByName(ConstUtil.CITY_NAME);

        assertThat(result).isPresent();
    }

    @Test
    @DisplayName("Поиск города по несуществующему имени: результат пустой")
    void findByName_ShouldReturnEmpty_WhenCityNotExists() {
        Optional<City> result = infoCityRepository.findByName(ConstUtil.FAKE_CITY_NAME);

        assertThat(result).isNotPresent();
    }
}
