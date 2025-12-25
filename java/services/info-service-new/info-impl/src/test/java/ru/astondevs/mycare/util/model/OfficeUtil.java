package ru.astondevs.mycare.util.model;

import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.model.entity.Office;
import ru.astondevs.mycare.util.ConstUtil;

@UtilityClass
public class OfficeUtil {

    public Office getOffice() {
        return Office.builder()
            .officeId(ConstUtil.OFFICE_ID)
            .officeName(ConstUtil.OFFICE_NAME)
            .street(ConstUtil.OFFICE_STREET)
            .houseNumber(ConstUtil.OFFICE_HOUSE_NUMBER)
            .geoLat(ConstUtil.OFFICE_GEO_LAT)
            .geoLon(ConstUtil.OFFICE_GEO_LON)
            .city(CityUtil.getCity())
            .email(ConstUtil.OFFICE_EMAIL)
            .countryCode(ConstUtil.OFFICE_COUNTRY_CODE)
            .phoneNumber(ConstUtil.OFFICE_PHONE_NUMBER)
            .startTimeWeekday(ConstUtil.OFFICE_START_TIME_WEEKDAY)
            .endTimeWeekday(ConstUtil.OFFICE_END_TIME_WEEKDAY)
            .workDays(ConstUtil.OFFICE_WORK_DAYS)
            .build();
    }

    public Office getOfficeBeforeSaving() {
        Office office = getOffice();
        office.setOfficeId(null);
        return office;
    }

    public Office getFullOfficeWithCity(){
        return Office.builder()
            .officeId(ConstUtil.OFFICE_ID)
            .officeName(ConstUtil.OFFICE_NAME)
            .street(ConstUtil.OFFICE_STREET)
            .houseNumber(ConstUtil.OFFICE_HOUSE_NUMBER)
            .geoLat(ConstUtil.OFFICE_GEO_LAT)
            .geoLon(ConstUtil.OFFICE_GEO_LON)
            .email(ConstUtil.OFFICE_EMAIL)
            .countryCode(ConstUtil.OFFICE_COUNTRY_CODE)
            .phoneNumber(ConstUtil.OFFICE_PHONE_NUMBER)
            .startTimeWeekday(ConstUtil.OFFICE_START_TIME_WEEKDAY)
            .endTimeWeekday(ConstUtil.OFFICE_END_TIME_WEEKDAY)
            .workDays(ConstUtil.OFFICE_WORK_DAYS)
            .buildNumber(ConstUtil.OFFICE_BUILD_NUMBER)
            .floor(ConstUtil.OFFICE_FLOOR)
            .apartmentNumber(ConstUtil.OFFICE_APARTMENT_NUMBER)
            .photoUrl(ConstUtil.OFFICE_PHOTO_URL)
            .lunchStartWeekday(ConstUtil.OFFICE_LUNCH_START_WEEKDAY)
            .lunchEndWeekday(ConstUtil.OFFICE_LUNCH_END_WEEKDAY)
            .startTimeWeekend(ConstUtil.OFFICE_START_TIME_WEEKEND)
            .endTimeWeekend(ConstUtil.OFFICE_END_TIME_WEEKEND)
            .lunchStartWeekend(ConstUtil.OFFICE_LUNCH_START_WEEKEND)
            .lunchEndWeekend(ConstUtil.OFFICE_LUNCH_END_WEEKEND)
            .createdAt(ConstUtil.OFFICE_CREATED_AT)
            .updatedAt(ConstUtil.OFFICE_UPDATED_AT)
            .city(CityUtil.getFullCity())
            .build();
    }
}
