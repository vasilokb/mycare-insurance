package ru.astondevs.mycare.util.model;

import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.model.entity.City;
import ru.astondevs.mycare.util.ConstUtil;

@UtilityClass
public class CityUtil {

    public City getCity() {
        return City.builder()
            .cityId(ConstUtil.CITY_ID)
            .name(ConstUtil.CITY_NAME)
            .country(ConstUtil.CITY_COUNTRY_NAME)
            .build();
    }

    public City getFullCity() {
        return City.builder()
            .cityId(ConstUtil.CITY_ID)
            .name(ConstUtil.CITY_NAME)
            .country(ConstUtil.CITY_COUNTRY_NAME)
            .region(ConstUtil.CITY_REGION_NAME)
            .district(ConstUtil.CITY_DISTRICT_NAME)
            .build();
    }
}
