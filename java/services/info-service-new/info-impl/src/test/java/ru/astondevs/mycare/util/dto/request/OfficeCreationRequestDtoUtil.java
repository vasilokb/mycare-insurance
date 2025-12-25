package ru.astondevs.mycare.util.dto.request;

import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.dto.request.OfficeCreationRequestDto;
import ru.astondevs.mycare.util.ConstUtil;

@UtilityClass
public class OfficeCreationRequestDtoUtil {

    public OfficeCreationRequestDto getOfficeCreationRequestDto() {
        return OfficeCreationRequestDto.builder()
            .officeName(ConstUtil.OFFICE_NAME)
            .street(ConstUtil.OFFICE_STREET)
            .houseNumber(ConstUtil.OFFICE_HOUSE_NUMBER)
            .geoLat(ConstUtil.OFFICE_GEO_LAT)
            .geoLon(ConstUtil.OFFICE_GEO_LON)
            .cityName(ConstUtil.CITY_NAME)
            .country(ConstUtil.CITY_COUNTRY_NAME)
            .email(ConstUtil.OFFICE_EMAIL)
            .countryCode(ConstUtil.OFFICE_COUNTRY_CODE)
            .phoneNumber(ConstUtil.OFFICE_PHONE_NUMBER)
            .startTimeWeekday(ConstUtil.OFFICE_START_TIME_WEEKDAY)
            .endTimeWeekday(ConstUtil.OFFICE_END_TIME_WEEKDAY)
            .startTimeWeekend(ConstUtil.OFFICE_START_TIME_WEEKEND)
            .endTimeWeekend(ConstUtil.OFFICE_END_TIME_WEEKEND)
            .lunchStartWeekday(ConstUtil.OFFICE_LUNCH_START_WEEKDAY)
            .lunchEndWeekday(ConstUtil.OFFICE_LUNCH_END_WEEKDAY)
            .lunchStartWeekend(ConstUtil.OFFICE_LUNCH_START_WEEKEND)
            .lunchEndWeekend(ConstUtil.OFFICE_LUNCH_END_WEEKEND)
            .workDays(ConstUtil.OFFICE_WORK_DAYS)
            .build();
    }

}
