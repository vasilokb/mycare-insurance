package epics.epic_2.US_2_10;

import dictionary.AnnotationForEpic;
import dictionary.AnnotationForTag;
import core.BaseTests;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Feature;
import io.qameta.allure.Owner;
import io.qameta.allure.Story;
import io.qameta.allure.Epic;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import pages.ProfileCompanyPage;

@DisplayName("Изменение данных профиля компании")
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class ChangeCompanyProfileInfoInvalidTests extends BaseTests {

    static ProfileCompanyPage profileCompanyPage;

    @BeforeAll
    public static void preconditions() {
        profileCompanyPage = new ProfileCompanyPage();
        profileCompanyPage.openAllInfoBlocks();
    }

    //------------------Personal--------------------------
    @Epic(AnnotationForEpic.EPIC_2)
    @Tag(AnnotationForTag.UI)
    @Feature(value = "Профиль юр.лица")
    @Story(value = "US-2.10 Заполнение профиля ЮЛ")
    @Owner(value = "Сапожников Борис")
    @DisplayName("Валидация поля Имя")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest
    @ValueSource(strings = {"Жене4ка", "Жене?ка", "ЖЕнечка", "ЖЕНЕЧКА", "Genexka", "кто-то", "Кто--То", "Кто  то", "Еееееееееееееееееееееееееееееееееееееееее", ""})
    public void checkFirstNameFieldTest(String firstName) {
        profileCompanyPage.setFirstNameField(firstName);
        Assertions.assertFalse(profileCompanyPage.getFirstNameFieldErrorMessage().isEmpty());
        /*1. Опционально проверять что значение поля совпадает с вводимым значением (прояверяем что поле не запрещает ввод каких-либо символов)
        Assertions.assertEquals(name, profilePage.getFirstName());*/
        /*2. Опционально проверять активность кнопки отправки (disabled) - нужна обработка исключений от Assertion
        Assertions.assertFalse(profilePage.checkSendButtonIsEnabled());
        profilePage.setFirstName("Гомер");*/
        /*3. Опционально проверять соответствие текста сообщения об ошибке ожидаемому
        Assertions.assertFalse(profilePage.getFirstNameErrorMessage().equals("Сообщение"));*/
    }

    @Epic(AnnotationForEpic.EPIC_2)
    @Tag(AnnotationForTag.UI)
    @Feature(value = "Профиль юр.лица")
    @Story(value = "US-2.10 Заполнение профиля ЮЛ")
    @Owner(value = "Сапожников Борис")
    @DisplayName("Валидация поля Фамилия")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest
    @ValueSource(strings = {"Жене4ка", "Жене?ка", "ЖЕнечка", "ЖЕНЕЧКА", "Genexka", "кто-то", "Кто--То", "Кто  то", "Еееееееееееееееееееееееееееееееееееееееее", ""})
    public void checkLastNameFieldTest(String lastName) {
        profileCompanyPage.setLastNameField(lastName);
        Assertions.assertFalse(profileCompanyPage.getLastNameFieldErrorMessage().isEmpty());
    }

    @Epic(AnnotationForEpic.EPIC_2)
    @Tag(AnnotationForTag.UI)
    @Feature(value = "Профиль юр.лица")
    @Story(value = "US-2.10 Заполнение профиля ЮЛ")
    @Owner(value = "Сапожников Борис")
    @DisplayName("Валидация поля Отчество")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest
    @ValueSource(strings = {"Жене4ка", "Жене?ка", "ЖЕнечка", "ЖЕНЕЧКА", "Genexka", "кто-то", "Кто--То", "Кто  то", "Еееееееееееееееееееееееееееееееееееееееее"})
    public void checkMiddleNameFieldTest(String middleName) {
        profileCompanyPage.setMiddleNameField(middleName);
        Assertions.assertFalse(profileCompanyPage.getMiddleNameFieldErrorMessage().isEmpty());
    }

    @Epic(AnnotationForEpic.EPIC_2)
    @Tag(AnnotationForTag.UI)
    @Feature(value = "Профиль юр.лица")
    @Story(value = "US-2.10 Заполнение профиля ЮЛ")
    @Owner(value = "Сапожников Борис")
    @DisplayName("Валидация поля Дата рождения")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest
    @ValueSource(strings = {"01.01.1843", "01.01.2023", "01.01.2077", "", "01.01.к077", "01.01.2?77", "31.02.2001"})
    public void checkBirthDateFieldTest(String birthDate) {
        profileCompanyPage.setDateOfBirthField(birthDate);
        Assertions.assertFalse(profileCompanyPage.getDateOfBirthFieldErrorMessage().isEmpty());
    }
    //------------------Passport--------------------------
    @Epic(AnnotationForEpic.EPIC_2)
    @Tag(AnnotationForTag.UI)
    @Feature(value = "Профиль юр.лица")
    @Story(value = "US-2.10 Заполнение профиля ЮЛ")
    @Owner(value = "Сапожников Борис")
    @DisplayName("Валидация поля Серия паспорта")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest
    @ValueSource(strings = {"Abcd", "12345678901", "12?4", "123A567890", "123/567890", " ", ""})
    public void checkPassportSeriesFieldTest(String documentNum) {
        profileCompanyPage.setPassportSeriesField(documentNum);
        Assertions.assertFalse(profileCompanyPage.getPassportSeriesFieldErrorMessage().isEmpty());
    }

    @Epic(AnnotationForEpic.EPIC_2)
    @Tag(AnnotationForTag.UI)
    @Feature(value = "Профиль юр.лица")
    @Story(value = "US-2.10 Заполнение профиля ЮЛ")
    @Owner(value = "Сапожников Борис")
    @DisplayName("Валидация поля Номер паспорта")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest
    @ValueSource(strings = {"12", "12345678901", "12?4", "123A567890", "123/567890", " ", ""})
    public void checkPassportNumberFieldTest(String documentNum) {
        profileCompanyPage.setPassportNumberField(documentNum);
        Assertions.assertFalse(profileCompanyPage.getPassportNumberFieldErrorMessage().isEmpty());
    }

    @Epic(AnnotationForEpic.EPIC_2)
    @Tag(AnnotationForTag.UI)
    @Feature(value = "Профиль юр.лица")
    @Story(value = "US-2.10 Заполнение профиля ЮЛ")
    @Owner(value = "Сапожников Борис")
    @DisplayName("Валидация поля Дата выдачи")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest
    @ValueSource(strings = {"01.01.120O", "30.0!.1997", "H1.01.2025", "", "01.01.к077", "01.01.2?77"})
    public void checkPassportIssuedDateFieldTest(String dateIssuedDocument) {
        profileCompanyPage.setPassportIssuedDateField(dateIssuedDocument);
        Assertions.assertFalse(profileCompanyPage.getPassportIssuedDateFieldErrorMessage().isEmpty());
    }

    @Epic(AnnotationForEpic.EPIC_2)
    @Tag(AnnotationForTag.UI)
    @Feature(value = "Профиль юр.лица")
    @Story(value = "US-2.10 Заполнение профиля ЮЛ")
    @Owner(value = "Сапожников Борис")
    @DisplayName("Валидация поля Кем выдан")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest
    @ValueSource(strings = {"GU MVD of Russia", "", "ГУ МВД чего??", "ГУ МВД России ГУ МВД России ГУ МВД России ГУ МВД России ГУ МВД России ГУ МВД России ГУ МВД России ГУ "})
    public void checkPassportIssuedByFieldTest(String nameFacilityIssued) {
        profileCompanyPage.setPassportIssuedByField(nameFacilityIssued);
        Assertions.assertFalse(profileCompanyPage.getPassportIssuedByFieldErrorMessage().isEmpty());
        //Опционально проверять что текст переводится в верхний регистр
    }

    //------------------Basis Document--------------------------
    @Epic(AnnotationForEpic.EPIC_2)
    @Tag(AnnotationForTag.UI)
    @Feature(value = "Профиль юр.лица")
    @Story(value = "US-2.10 Заполнение профиля ЮЛ")
    @Owner(value = "Сапожников Борис")
    @DisplayName("Валидация поля Тип документа-основания")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest
    @ValueSource(strings = {"Abcd", "12345678901", "", "123A567890", "123/567890", " ", "12?4"})
    public void checkDocumentSeriesFieldTest(String documentNum) {
        profileCompanyPage.setDocumentTypeField(documentNum);
        Assertions.assertFalse(profileCompanyPage.getDocumentTypeFieldErrorMessage().isEmpty());
    }

    @Epic(AnnotationForEpic.EPIC_2)
    @Tag(AnnotationForTag.UI)
    @Feature(value = "Профиль юр.лица")
    @Story(value = "US-2.10 Заполнение профиля ЮЛ")
    @Owner(value = "Сапожников Борис")
    @DisplayName("Валидация поля Номер документа-основания")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest
    @ValueSource(strings = {"123456789", "12345678901", "12?4", "123A567890", "123/567890", " ", ""})
    public void checkDocumentNumberFieldTest(String documentNum) {
        profileCompanyPage.setDocumentNumberField(documentNum);
        Assertions.assertFalse(profileCompanyPage.getDocumentNumberFieldErrorMessage().isEmpty());
    }

    @Epic(AnnotationForEpic.EPIC_2)
    @Tag(AnnotationForTag.UI)
    @Feature(value = "Профиль юр.лица")
    @Story(value = "US-2.10 Заполнение профиля ЮЛ")
    @Owner(value = "Сапожников Борис")
    @DisplayName("Валидация поля Начало действия документа-основания")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest
    @ValueSource(strings = {"01.01.120O", "30.0!.1997", "Y1.01.2025", "", "01.01.к077", "01.01.2?77"})
    public void checkDateIssuedDocumentTest(String dateIssuedDocument) {
        profileCompanyPage.setDocumentStartDateField(dateIssuedDocument);
        Assertions.assertFalse(profileCompanyPage.getDocumentStartDateFieldErrorMessage().isEmpty());
    }

    @Epic(AnnotationForEpic.EPIC_2)
    @Tag(AnnotationForTag.UI)
    @Feature(value = "Профиль юр.лица")
    @Story(value = "US-2.10 Заполнение профиля ЮЛ")
    @Owner(value = "Сапожников Борис")
    @DisplayName("Валидация поля Окончание действия документа-основания")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest
    @ValueSource(strings = {"01.01.120O", "30.0!.1997", "R1.01.2025", "", "01.01.к077", "01.01.2?77"})
    public void checkNameFacilityIssuedTest(String nameFacilityIssued) {
        profileCompanyPage.setDocumentEndDateField(nameFacilityIssued);
        Assertions.assertFalse(profileCompanyPage.getDocumentEndDateFieldErrorMessage().isEmpty());
        //Опционально проверять что текст переводится в верхний регистр
    }

    //------------------Company Info------------------------------------------------------------------------------------------------------
    @Epic(AnnotationForEpic.EPIC_2)
    @Tag(AnnotationForTag.UI)
    @Feature(value = "Профиль юр.лица")
    @Story(value = "US-2.10 Заполнение профиля ЮЛ")
    @Owner(value = "Сапожников Борис")
    @DisplayName("Валидация поля Полное наименование компании")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest
    @ValueSource(strings = {"Springfield nuclear plant", "Атомная электростанция города Спрингфилд Атомная электростанция города Спрингфилд Атомная электростанция города Спрингфилд Атомная электростанция города Спрингфилд Атомная электростанция города Спрингфилд Атомная электростанция города Спрингфилд Атомная эл", ""})
    public void checkFullNameFieldTest(String fullName) {
        profileCompanyPage.setCompanyFullNameField(fullName);
        Assertions.assertFalse(profileCompanyPage.getCompanyFullNameFieldErrorMessage().isEmpty());
    }

    @Epic(AnnotationForEpic.EPIC_2)
    @Tag(AnnotationForTag.UI)
    @Feature(value = "Профиль юр.лица")
    @Story(value = "US-2.10 Заполнение профиля ЮЛ")
    @Owner(value = "Сапожников Борис")
    @DisplayName("Валидация поля Краткое наименование компании")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest
    @ValueSource(strings = {"Springfield nuclear plant", "Спрингфилдская АЭС Спрингфилдская АЭС Спрингфилдская АЭС Спрингфилдская АЭС Спрингфилдская АЭС Спрингфилдская АЭС Спрингфилдская АЭС Спрингфилдская АЭС Спрингфилдская АЭС Спрингфилдская АЭС Спрингфилдская АЭС Спрингфилдская АЭС Спрингфилдская АЭС Спрингфил", ""})
    public void checkShortNameFieldTest(String shortName) {
        profileCompanyPage.setCompanyShortNameField(shortName);
        Assertions.assertFalse(profileCompanyPage.getCompanyShortNameFieldErrorMessage().isEmpty());
    }

    @Epic(AnnotationForEpic.EPIC_2)
    @Tag(AnnotationForTag.UI)
    @Feature(value = "Профиль юр.лица")
    @Story(value = "US-2.10 Заполнение профиля ЮЛ")
    @Owner(value = "Сапожников Борис")
    @DisplayName("Валидация поля ИНН")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest
    @ValueSource(strings = {"12345678901", "1234567890123", "1234 56789012", "1234-56789012", "123A56789012", "одиндватри", ""})
    public void checkCompanyINNFieldTest(String companyINN) {
        profileCompanyPage.setCompanyINNField(companyINN);
        Assertions.assertFalse(profileCompanyPage.getCompanyINNFieldErrorMessage().isEmpty());
    }

    @Epic(AnnotationForEpic.EPIC_2)
    @Tag(AnnotationForTag.UI)
    @Feature(value = "Профиль юр.лица")
    @Story(value = "US-2.10 Заполнение профиля ЮЛ")
    @Owner(value = "Сапожников Борис")
    @DisplayName("Валидация поля ОГРН")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest
    @ValueSource(strings = {"123456789012", "12345678901234", "1234 567890123", "1234-567890123", "123A567890123", "одиндватри", ""})
    public void checkCompanyOGRNFieldTest(String companyOGRN) {
        profileCompanyPage.setCompanyOGRNField(companyOGRN);
        Assertions.assertFalse(profileCompanyPage.getCompanyOGRNFieldErrorMessage().isEmpty());
    }

    @Epic(AnnotationForEpic.EPIC_2)
    @Tag(AnnotationForTag.UI)
    @Feature(value = "Профиль юр.лица")
    @Story(value = "US-2.10 Заполнение профиля ЮЛ")
    @Owner(value = "Сапожников Борис")
    @DisplayName("Валидация поля КПП")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest
    @ValueSource(strings = {"12345678", "1234567890", "1234 56789", "1234-56789", "123A56789", "одиндватри", ""})
    public void checkCompanyKPPFieldTest(String companyKPP) {
        profileCompanyPage.setCompanyKPPField(companyKPP);
        Assertions.assertFalse(profileCompanyPage.getCompanyKPPFieldErrorMessage().isEmpty());
    }

    @Epic(AnnotationForEpic.EPIC_2)
    @Tag(AnnotationForTag.UI)
    @Feature(value = "Профиль юр.лица")
    @Story(value = "US-2.10 Заполнение профиля ЮЛ")
    @Owner(value = "Сапожников Борис")
    @DisplayName("Валидация поля Банк")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest
    @ValueSource(strings = {"ВаБанк 2", "ВаБанк ?", "Springfield Bank", "Банк города Спрингфилд Банк города Спрингфилд Банк города Спрингфилд Банк города Спрингфилд Банк горо", ""})
    public void checkCompanyBankFieldTest(String companyBank) {
        profileCompanyPage.setCompanyBankField(companyBank);
        Assertions.assertFalse(profileCompanyPage.getCompanyBankFieldErrorMessage().isEmpty());
    }

    @Epic(AnnotationForEpic.EPIC_2)
    @Tag(AnnotationForTag.UI)
    @Feature(value = "Профиль юр.лица")
    @Story(value = "US-2.10 Заполнение профиля ЮЛ")
    @Owner(value = "Сапожников Борис")
    @DisplayName("Валидация поля Номер счета")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest
    @ValueSource(strings = {"1234567890123456789", "123456789012345678901", "1234 5678901234567890", "1234-5678901234567890", "123A5678901234567890", "одиндватри", ""})
    public void checkAccountNumberFieldTest(String accountNumber) {
        profileCompanyPage.setCompanyAccountNumberField(accountNumber);
        Assertions.assertFalse(profileCompanyPage.getCompanyAccountNumberFieldErrorMessage().isEmpty());
    }

    @Epic(AnnotationForEpic.EPIC_2)
    @Tag(AnnotationForTag.UI)
    @Feature(value = "Профиль юр.лица")
    @Story(value = "US-2.10 Заполнение профиля ЮЛ")
    @Owner(value = "Сапожников Борис")
    @DisplayName("Валидация поля Страна")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest
    @ValueSource(strings = {"Моя 1 область", "Какая область?", "В0 какая область", "-ВОТ ТАКАЯ ОБЛАСТЬ", "My Region", "Такая--то республика", "Такой-то  автономный округ", "Мой самый самый самый самый любимый регион", ""})
    public void checkCountryFieldTest(String region) {
        profileCompanyPage.setCountryField(region);
        Assertions.assertFalse(profileCompanyPage.getCountryFieldErrorMessage().isEmpty());
    }

    @Epic(AnnotationForEpic.EPIC_2)
    @Tag(AnnotationForTag.UI)
    @Feature(value = "Профиль юр.лица")
    @Story(value = "US-2.10 Заполнение профиля ЮЛ")
    @Owner(value = "Сапожников Борис")
    @DisplayName("Валидация поля Регион")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest
    @ValueSource(strings = {"Моя 1 область", "Какая область?", "В0 какая область", "-ВОТ ТАКАЯ ОБЛАСТЬ", "My Region", "Такая--то республика", "Такой-то  автономный округ", "Мой самый самый самый самый любимый регион", ""})
    public void checkRegionFieldTest(String region) {
        profileCompanyPage.setRegionField(region);
        Assertions.assertFalse(profileCompanyPage.getRegionFieldErrorMessage().isEmpty());
    }

    @Epic(AnnotationForEpic.EPIC_2)
    @Tag(AnnotationForTag.UI)
    @Feature(value = "Профиль юр.лица")
    @Story(value = "US-2.10 Заполнение профиля ЮЛ")
    @Owner(value = "Сапожников Борис")
    @DisplayName("Валидация поля Район")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest
    @ValueSource(strings = {"Моя 1 область", "Какая область?", "В0 какая область", "-ВОТ ТАКАЯ ОБЛАСТЬ", "My Region", "Такая--то республика", "Такой-то  автономный округ", "Мой самый самый самый самый любимый регион", ""})
    public void checkDistrictFieldTest(String district) {
        profileCompanyPage.setDistrictField(district);
        Assertions.assertFalse(profileCompanyPage.getDistrictFieldErrorMessage().isEmpty());
    }

    @Epic(AnnotationForEpic.EPIC_2)
    @Tag(AnnotationForTag.UI)
    @Feature(value = "Профиль юр.лица")
    @Story(value = "US-2.10 Заполнение профиля ЮЛ")
    @Owner(value = "Сапожников Борис")
    @DisplayName("Валидация поля Город")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest
    @ValueSource(strings = {"Моя 1 область", "Какая область?", "В0 какая область", "-ВОТ ТАКАЯ ОБЛАСТЬ", "My Region", "Такая--то республика", "Такой-то  автономный округ", "Мой самый самый самый самый любимый регион", ""})
    public void checkCityFieldTest(String city) {
        profileCompanyPage.setCityField(city);
        Assertions.assertFalse(profileCompanyPage.getCityFieldErrorMessage().isEmpty());
    }

    @Epic(AnnotationForEpic.EPIC_2)
    @Tag(AnnotationForTag.UI)
    @Feature(value = "Профиль юр.лица")
    @Story(value = "US-2.10 Заполнение профиля ЮЛ")
    @Owner(value = "Сапожников Борис")
    @Severity(SeverityLevel.NORMAL)
    @DisplayName("Валидация поля Улица")
    @ParameterizedTest
    @ValueSource(strings = {"Моя 1(-я) улица", "Какая улица?", "ВО какая улицa", "ВОТ ТАКАЯ улица", "My Region", "Такая--то улица", "Такая-то  улица", "Моя самая самая самая самая любимая улица", ""})
    public void checkStreetFieldTest(String street) {
        profileCompanyPage.setStreetField(street);
        Assertions.assertFalse(profileCompanyPage.getStreetFieldErrorMessage().isEmpty());
    }

    @Epic(AnnotationForEpic.EPIC_2)
    @Tag(AnnotationForTag.UI)
    @Feature(value = "Профиль юр.лица")
    @Story(value = "US-2.10 Заполнение профиля ЮЛ")
    @Owner(value = "Сапожников Борис")
    @DisplayName("Валидация поля Номер дома")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest
    @ValueSource(strings = {"12345678910", "12?4", "A", "12/4", "12-4", " ", ""})
    public void checkHouseNumberFieldTest(String houseNumber) {
        profileCompanyPage.setHouseNumberField(houseNumber);
        Assertions.assertFalse(profileCompanyPage.getHouseNumberFieldErrorMessage().isEmpty());
    }

    @Epic(AnnotationForEpic.EPIC_2)
    @Tag(AnnotationForTag.UI)
    @Feature(value = "Профиль юр.лица")
    @Story(value = "US-2.10 Заполнение профиля ЮЛ")
    @Owner(value = "Сапожников Борис")
    @DisplayName("Валидация поля Корпус")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest
    @ValueSource(strings = {"12345", "12?4", "12/4", "12-4", " ", ""})
    public void checkBuildNumberFieldTest(String buildNumber) {
        profileCompanyPage.setBuildNumberField(buildNumber);
        Assertions.assertFalse(profileCompanyPage.getBuildNumberFieldErrorMessage().isEmpty());
    }

    @Epic(AnnotationForEpic.EPIC_2)
    @Tag(AnnotationForTag.UI)
    @Feature(value = "Профиль юр.лица")
    @Story(value = "US-2.10 Заполнение профиля ЮЛ")
    @Owner(value = "Сапожников Борис")
    @DisplayName("Валидация поля Номер офиса")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest
    @ValueSource(strings = {"12345", "12?4", "A", "12/4", "12-4", " ", ""})
    public void checkApartNumberFieldTest(String apartNumber) {
        profileCompanyPage.setOfficeNumberField(apartNumber);
        Assertions.assertFalse(profileCompanyPage.getOfficeNumberFieldErrorMessage().isEmpty());
    }
    //------------------Contact--------------------------
    @Epic(AnnotationForEpic.EPIC_2)
    @Tag(AnnotationForTag.UI)
    @Feature(value = "Профиль юр.лица")
    @Story(value = "US-2.10 Заполнение профиля ЮЛ")
    @Owner(value = "Сапожников Борис")
    @DisplayName("Валидация поля Email")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest
    @ValueSource(strings = {"чтотам@mail.ru", "smth@мейл.ру", "", "smth.@mail.ru", ".smth@mail.ru", "smth@mail.ru.", "smth@mail..ru", "s@mail.ru", "smth@", "sgrjnmail.ru", "smth@m@il.ru", "wqeqwe dfsd@mail.ru", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa@aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa.ru"})
    public void checkEmailFieldTest(String email) {
        profileCompanyPage.setEmailField(email);
        Assertions.assertFalse(profileCompanyPage.getEmailFieldErrorMessage().isEmpty());
    }

    @Epic(AnnotationForEpic.EPIC_2)
    @Tag(AnnotationForTag.UI)
    @Feature(value = "Профиль юр.лица")
    @Story(value = "US-2.10 Заполнение профиля ЮЛ")
    @Owner(value = "Сапожников Борис")
    @DisplayName("Валидация полей номер телефона")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest
    @ValueSource(strings = {"12345678901", "123456789", "", "+71234567890", "123A567890", "12345?7890", "12345 7890"})
    public void checkPhoneNumberFieldTest(String phoneNumber) {
        profileCompanyPage.getAddPhoneNumberButton().click();
        profileCompanyPage.setPhoneNumberField(ProfileCompanyPage.PhoneType.FAX, phoneNumber);
        Assertions.assertFalse(profileCompanyPage.getPhoneNumberFieldErrorMessage(ProfileCompanyPage.PhoneType.FAX).isEmpty());
        profileCompanyPage.getAddPhoneNumberButton().click();
        profileCompanyPage.setPhoneNumberField(ProfileCompanyPage.PhoneType.WORK, phoneNumber);
        Assertions.assertFalse(profileCompanyPage.getPhoneNumberFieldErrorMessage(ProfileCompanyPage.PhoneType.WORK).isEmpty());
        profileCompanyPage.getAddPhoneNumberButton().click();
        profileCompanyPage.setPhoneNumberField(ProfileCompanyPage.PhoneType.HOME, phoneNumber);
        Assertions.assertFalse(profileCompanyPage.getPhoneNumberFieldErrorMessage(ProfileCompanyPage.PhoneType.HOME).isEmpty());
        profileCompanyPage.getAddPhoneNumberButton().click();
        profileCompanyPage.setPhoneNumberField(ProfileCompanyPage.PhoneType.MOB, phoneNumber);
        Assertions.assertFalse(profileCompanyPage.getPhoneNumberFieldErrorMessage(ProfileCompanyPage.PhoneType.MOB).isEmpty());
    }
}