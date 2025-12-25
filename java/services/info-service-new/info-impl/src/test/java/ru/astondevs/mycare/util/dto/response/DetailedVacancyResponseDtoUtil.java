package ru.astondevs.mycare.util.dto.response;

import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.dto.response.DetailedVacancyResponseDto;
import ru.astondevs.mycare.dto.response.DetailedVacancyResponseDto.PlaceWorkDto;
import ru.astondevs.mycare.model.entity.Contact;
import ru.astondevs.mycare.util.ConstUtil;

@UtilityClass
public class DetailedVacancyResponseDtoUtil {

  public DetailedVacancyResponseDto getValid() {
    return DetailedVacancyResponseDto.builder()
        .vacancyId(ConstUtil.VACANCY_ID)
        .title(ConstUtil.VACANCY_TITLE)
        .descriptionShort(ConstUtil.VACANCY_DESCRIPTION_SHORT)
        .education(ConstUtil.VACANCY_EDUCATION)
        .experience(ConstUtil.VACANCY_EXPERIENCE)
        .skills(ConstUtil.VACANCY_SKILLS)
        .employType(ConstUtil.VACANCY_EMPLOYMENT_TYPE.getDescription())
        .scheduleWork(ConstUtil.VACANCY_SCHEDULE_TYPE.getDescription())
        .placeWork(PlaceWorkDto.builder()
            .city(ConstUtil.CITY_NAME)
            .street(ConstUtil.OFFICE_STREET)
            .officeName(ConstUtil.OFFICE_NAME)
            .houseNumber(ConstUtil.OFFICE_HOUSE_NUMBER)
            .buildNumber(ConstUtil.OFFICE_BUILD_NUMBER)
            .build())
        .salary(ConstUtil.VACANCY_SALARY)
        .contactName(new Contact(ConstUtil.CONTACT_ID, ConstUtil.CONTACT_FIRST_NAME,
            ConstUtil.CONTACT_LAST_NAME, ConstUtil.CONTACT_EMAIL, ConstUtil.CONTACT_PHONE,
            ConstUtil.CONTACT_TELEGRAM))
        .build();
  }

}
