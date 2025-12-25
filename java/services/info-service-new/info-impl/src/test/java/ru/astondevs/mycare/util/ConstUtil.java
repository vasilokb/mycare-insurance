package ru.astondevs.mycare.util;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.UUID;
import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.model.enums.BlockStatus;
import ru.astondevs.mycare.model.enums.EmploymentType;
import ru.astondevs.mycare.model.enums.FeedbackStatus;
import ru.astondevs.mycare.model.enums.ScheduleType;
import ru.astondevs.mycare.model.enums.VacancyStatus;
import ru.astondevs.mycare.model.enums.WorkDays;

@UtilityClass
public class ConstUtil {

    public static final String[] CITIES_ARRAY = new String[]{"Минск", "Москва"};
    public static final String CITES_URL = "/api/v1/info-service-new/cities";
    public final String OFFICE_URL = "/api/v1/info-service-new/offices";
    public final String DETAILED_VACANCY_URL = "/api/v1/info-service-new/vacancies";

    public final UUID OFFICE_ID = UUID.fromString("62e1006d-3e6e-46bc-b8b6-66db3d47359b");
    public final UUID NOT_VALID_OFFICE_ID = UUID.fromString("92e1006d-3e6e-46bc-b8b6-66db3d47359b");
    public final UUID CITY_ID = UUID.fromString("62e1006d-3e6e-46bc-b8b6-66db3d47359b");
    public final String OFFICE_NAME = "Офис";
    public final String OFFICE_STREET = "Пушкина";
    public final String OFFICE_HOUSE_NUMBER = "123";
    public final Double OFFICE_GEO_LAT = 50.000123;
    public final Double OFFICE_GEO_LON = 100.3214;
    public final String OFFICE_COUNTRY_CODE = "+7";
    public final String OFFICE_PHONE_NUMBER = "1233214323";
    public final String OFFICE_EMAIL = "asd@dsa.ru";
    public final LocalTime OFFICE_START_TIME_WEEKDAY = LocalTime.of(8, 0);
    public final LocalTime OFFICE_END_TIME_WEEKDAY = LocalTime.of(18, 0);
    public final WorkDays OFFICE_WORK_DAYS = WorkDays.FIVE_TWO;
    public final String CITY_NAME = "Самара";
    public final String CITY_COUNTRY_NAME = "Россия";
    public final String OFFICE_BUILD_NUMBER = "2";
    public final String OFFICE_FLOOR = "3";
    public final String OFFICE_APARTMENT_NUMBER = "26";
    public final String OFFICE_PHOTO_URL = "https://photo.ru/photo.jpg";
    public final LocalTime OFFICE_LUNCH_START_WEEKDAY = LocalTime.of(14, 0);
    public final LocalTime OFFICE_LUNCH_END_WEEKDAY = LocalTime.of(15, 0);
    public final LocalTime OFFICE_START_TIME_WEEKEND = LocalTime.of(9, 0);
    public final LocalTime OFFICE_END_TIME_WEEKEND = LocalTime.of(16, 0);
    public final LocalTime OFFICE_LUNCH_START_WEEKEND = LocalTime.of(12, 0);
    public final LocalTime OFFICE_LUNCH_END_WEEKEND = LocalTime.of(13, 0);
    public final LocalDateTime OFFICE_CREATED_AT = LocalDateTime.now().minusWeeks(2);
    public final LocalDateTime OFFICE_UPDATED_AT = LocalDateTime.now();
    public final String CITY_REGION_NAME = "Сербский";
    public final String CITY_DISTRICT_NAME = "Омский";
    public final String FAKE_CITY_NAME = "Неаполь";
    public final String SUCCESSFUL_OFFICE_DELETE_MESSAGE = "Офис с указанным идентификатором был успешно удален из системы.";


    public final UUID NEWS_ID = UUID.fromString("62e1006d-3e6e-46bc-b8b6-66db3d47359b");
    public final String NEWS_TITLE = "Главные новости";
    public final String NEWS_TEXT = "Что-то случилось";
    public final String NEWS_FILE = "file.example.com";
    public final LocalDateTime NEWS_PUBLICATION_DATE_TIME = LocalDateTime.now().minusDays(2);
    public final String NEWS_URL = "/api/v1/info-service-new/news";

    public final BlockStatus BLOCK_STATUS = BlockStatus.BLOCK;
    public final String BLOCK_SHORT_NAME_PART = "Test";
    public final String BLOCK_PATTERN = "%" + BLOCK_SHORT_NAME_PART.toLowerCase() + "%";
    public final LocalDate BLOCK_DATE_FROM = LocalDate.now();
    public final LocalDateTime BLOCK_START_OF_DAY = BLOCK_DATE_FROM.atStartOfDay();
    public final LocalDate BLOCK_DATE_TO = LocalDate.now();
    public final LocalDateTime BLOCK_END_DATE = BLOCK_DATE_TO.atTime(LocalTime.MAX);


    public final UUID INSURANCE_SPECIALIST_ID = UUID.fromString("62e1006d-3e6e-46bc-b8b6-66db3d47359b");
    public final UUID USER_ID = UUID.fromString("62e1006d-3e6e-46bc-b8b6-66db3d47359b");

    public static final UUID FEEDBACK_ID = UUID.fromString("62e1006d-3e6e-46bc-b8b6-66db3d47359b");
    public final String FEEDBACK_FIRST_NAME = "Леня";
    public final String FEEDBACK_LAST_NAME = "Петкин";
    public static final String FEEDBACK_SHORT_NAME = "Лень";
    public final boolean FEEDBACK_IS_INDIVIDUAL = true;
    public final String FEEDBACK_TEXT = "Норм";
    public final String FEEDBACK_RATING = "5/5";
    public final FeedbackStatus FEEDBACK_STATUS = FeedbackStatus.PUBLISHED;

    public final UUID CONTACT_ID = UUID.fromString("6d34b47c-4167-4a29-a486-db42ca241121");
    public final String CONTACT_FIRST_NAME = "John";
    public final String CONTACT_LAST_NAME = "Johnovich";
    public final String CONTACT_EMAIL = "mail@gmail.com";
    public final String CONTACT_PHONE = "+79998887766";
    public final String CONTACT_TELEGRAM = "Doe";

    public final UUID VACANCY_ID = UUID.fromString("aa4afd48-bf5e-4789-bb30-2d299a9a8227");
    public final String VACANCY_TITLE = "Java Developer";
    public final String VACANCY_DESCRIPTION_SHORT = "Short description";
    public final String VACANCY_EDUCATION = "high";
    public final String VACANCY_EXPERIENCE = "tasks";
    public final String VACANCY_TASKS = "offers";
    public final LocalDate VACANCY_PUBLISHING_DATE = LocalDate.of(2025, 12, 13);
    public final String VACANCY_OFFERS = "requirements";
    public final LocalDateTime VACANCY_CREATED_AT = LocalDateTime.of(2022, 12, 1, 9, 0);
    public final LocalDateTime VACANCY_UPDATE_AT = LocalDateTime.of(2022, 12, 1, 9, 0);
    public final String VACANCY_REQUIREMENTS = "some requirements";
    public final String VACANCY_SKILLS = "some skills";
    public final VacancyStatus VACANCY_STATUS = VacancyStatus.PUBLISHED;
    public final EmploymentType VACANCY_EMPLOYMENT_TYPE = EmploymentType.FULL_TIME;
    public final ScheduleType VACANCY_SCHEDULE_TYPE = ScheduleType.STANDARD;
    public final BigDecimal VACANCY_SALARY = BigDecimal.valueOf(1000);
    public final UUID VACANCY_ID_FAKE = UUID.fromString("18260870-3ed4-4657-9c68-6031853dcc6b");

    public final String OFFICE_NOT_FOUND_ERROR = "Office not found";
    public final String CONTACT_NOT_FOUND_ERROR = "Contact not found";

    public final String RUSSIAN_CODE = "7";
    public final String RUSSIAN_NUMBER = "9993334444";

    public final String BELARUSIAN_CODE = "375";
    public final String BELARUSIAN_NUMBER = "111333666";


    public final String TOPIC = "topic";
    public final String KEY = "key";
    public final String VALUE = "value";
}
