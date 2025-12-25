package ru.astondevs.mycare.util.model;

import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.model.entity.Vacancy;
import ru.astondevs.mycare.util.ConstUtil;

@UtilityClass
public class VacancyUtil {
    public Vacancy getVacancy() {
        return Vacancy.builder()
            .vacancyId(ConstUtil.VACANCY_ID)
            .title(ConstUtil.VACANCY_TITLE)
            .descriptionShort(ConstUtil.VACANCY_DESCRIPTION_SHORT)
            .salary(ConstUtil.VACANCY_SALARY)
            .tasks(ConstUtil.VACANCY_TASKS)
            .offers(ConstUtil.VACANCY_OFFERS)
            .requirements(ConstUtil.VACANCY_REQUIREMENTS)
            .contact(ContactUtil.getContact())
            .publicationDate(ConstUtil.VACANCY_PUBLISHING_DATE)
            .isActive(true)
            .status(ConstUtil.VACANCY_STATUS)
            .createdAt(ConstUtil.VACANCY_CREATED_AT)
            .updateAt(ConstUtil.VACANCY_UPDATE_AT)
            .education(ConstUtil.VACANCY_EDUCATION)
            .experience(ConstUtil.VACANCY_EXPERIENCE)
            .skills(ConstUtil.VACANCY_SKILLS)
            .employmentType(ConstUtil.VACANCY_EMPLOYMENT_TYPE)
            .scheduleType(ConstUtil.VACANCY_SCHEDULE_TYPE)
            .office(OfficeUtil.getFullOfficeWithCity())
            .isUpdated(true)
            .build();
    }
}
