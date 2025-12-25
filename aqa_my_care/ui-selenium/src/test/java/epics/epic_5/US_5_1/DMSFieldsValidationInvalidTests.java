package epics.epic_5.US_5_1;

import dictionary.AnnotationForEpic;
import dictionary.AnnotationForTag;
import core.BaseTests;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Owner;
import io.qameta.allure.Story;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import pages.DMSPage;

@DisplayName("Оформление полиса ДМС физическим лицом")
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class DMSFieldsValidationInvalidTests extends BaseTests {

    static DMSPage dmsPage;

    @BeforeAll
    public static void preconditions() {
        dmsPage = new DMSPage();
        dmsPage.setValidData();
    }

    //------------------Policyholder--------------------------
    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_5)
    @Feature(value = "ДМС ФЛ")
    @Story(value = "US-5.1 Оформление полиса ДМС физическим лицом")
    @Owner(value = "Сапожников Борис")
    @DisplayName("Валидация поля Имя страхователя")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest
    @ValueSource(strings = {"Жене4ка", "Жене?ка", "ЖЕнечка", "ЖЕНЕЧКА", "Genexka", "Кто-то", "Кто--То", "Кто  то", "Еееееееееееееееееееееееееееееееееееееееее", ""})
    public void checkFirstNameFieldTest(String firstName) {
        dmsPage.setFirstName(firstName);
        Assertions.assertFalse(dmsPage.getFirstNameErrorMessage().isEmpty());
        /*1. Опционально проверять соответсвие текста сообщения об ошибке ожидаемому
        Assertions.assertFalse(dmsPage.getFirstNameErrorMessage().equals("Сообщение"));*/
        /*2. Опционально проверять активность кнопки отправки (disabled) - нужна обработка исключений от Assertion
        Assertions.assertFalse(dmsPage.checkSendButtonIsEnabled());
        dmsPage.setFirstName("Гомер");*/
        /*3. Опционально проверять что значение поля совпадает с вводимым значением (прояверяем что поле не запрещает ввод каких-либо символов)
        Assertions.assertEquals(name, dmsPage.getFirstName());*/
    }

    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_5)
    @Feature(value = "ДМС ФЛ")
    @Story(value = "US-5.1 Оформление полиса ДМС физическим лицом")
    @Owner(value = "Сапожников Борис")
    @DisplayName("Валидация поля Фамилия страхователя")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest
    @ValueSource(strings = {"Жене4ка", "Жене?ка", "ЖЕнечка", "ЖЕНЕЧКА", "Genexka", "Кто-то", "Кто--То", "Кто  то", "Еееееееееееееееееееееееееееееееееееееееее", ""})
    public void checkLastNameFieldTest(String lastName) {
        dmsPage.setLastName(lastName);
        Assertions.assertFalse(dmsPage.getLastNameErrorMessage().isEmpty());
    }

    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_5)
    @Feature(value = "ДМС ФЛ")
    @Story(value = "US-5.1 Оформление полиса ДМС физическим лицом")
    @Owner(value = "Сапожников Борис")
    @DisplayName("Валидация поля Отчество страхователя")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest
    @ValueSource(strings = {"Жене4ка", "Жене?ка", "ЖЕнечка", "ЖЕНЕЧКА", "Genexka", "Кто-то", "Кто--То", "Кто  то", "Еееееееееееееееееееееееееееееееееееееееее"})
    public void checkMiddleNameFieldTest(String middleName) {
        dmsPage.setMiddleName(middleName);
        Assertions.assertFalse(dmsPage.getMiddleNameErrorMessage().isEmpty());
    }

    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_5)
    @Feature(value = "ДМС ФЛ")
    @Story(value = "US-5.1 Оформление полиса ДМС физическим лицом")
    @Owner(value = "Сапожников Борис")
    @DisplayName("Валидация поля Дата рождения страхователя")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest
    @ValueSource(strings = {"01.01.1843", "01.01.2023", "01.01.2077", "", "01.01.к077", "01.01.2?77", "31.02.2001"})
    public void checkBirthDateFieldTest(String birthDate) {
        dmsPage.setDateOfBirth(birthDate);
        Assertions.assertFalse(dmsPage.getDateOfBirthErrorMessage().isEmpty());
    }

    //------------------Insured person--------------------------
    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_5)
    @Feature(value = "ДМС ФЛ")
    @Story(value = "US-5.1 Оформление полиса ДМС физическим лицом")
    @Owner(value = "Сапожников Борис")
    @DisplayName("Валидация поля Имя страхуемого")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest
    @ValueSource(strings = {"Жене4ка", "Жене?ка", "ЖЕнечка", "ЖЕНЕЧКА", "Genexka", "Кто-то", "Кто--То", "Кто  то", "Еееееееееееееееееееееееееееееееееееееееее", ""})
    public void checkFirstNameOfInsuredFieldTest(String firstNameOfInsured) {
        dmsPage.setFirstNameOfInsured(firstNameOfInsured);
        Assertions.assertFalse(dmsPage.getFirstNameOfInsuredErrorMessage().isEmpty());
    }

    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_5)
    @Feature(value = "ДМС ФЛ")
    @Story(value = "US-5.1 Оформление полиса ДМС физическим лицом")
    @Owner(value = "Сапожников Борис")
    @DisplayName("Валидация поля Фамилия страхуемого")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest
    @ValueSource(strings = {"Жене4ка", "Жене?ка", "ЖЕнечка", "ЖЕНЕЧКА", "Genexka", "Кто-то", "Кто--То", "Кто  то", "Еееееееееееееееееееееееееееееееееееееееее", ""})
    public void checkLastNameOfInsuredFieldTest(String lastNameOfInsured) {
        dmsPage.setLastNameOfInsured(lastNameOfInsured);
        Assertions.assertFalse(dmsPage.getLastNameOfInsuredErrorMessage().isEmpty());
    }

    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_5)
    @Feature(value = "ДМС ФЛ")
    @Story(value = "US-5.1 Оформление полиса ДМС физическим лицом")
    @Owner(value = "Сапожников Борис")
    @DisplayName("Валидация поля Отчество страхуемого")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest
    @ValueSource(strings = {"Жене4ка", "Жене?ка", "ЖЕнечка", "ЖЕНЕЧКА", "Genexka", "Кто-то", "Кто--То", "Кто  то", "Еееееееееееееееееееееееееееееееееееееееее"})
    public void checkMiddleNameOfInsuredFieldTest(String middleNameOfInsured) {
        dmsPage.setMiddleNameOfInsured(middleNameOfInsured);
        Assertions.assertFalse(dmsPage.getMiddleNameOfInsuredErrorMessage().isEmpty());
    }

    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_5)
    @Feature(value = "ДМС ФЛ")
    @Story(value = "US-5.1 Оформление полиса ДМС физическим лицом")
    @Owner(value = "Сапожников Борис")
    @DisplayName("Валидация поля Дата рождения страхуемого")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest
    @ValueSource(strings = {"01.01.1843", "01.01.2023", "01.01.2077", "", "01.01.к077", "01.01.2?77", "31.02.2001"})
    public void checkBirthDateOfInsuredField2Test(String birthDateOfInsured) {
        dmsPage.setDateOfBirthOfInsured2(birthDateOfInsured);
        Assertions.assertFalse(dmsPage.getDateOfBirthOfInsured2ErrorMessage().isEmpty());
    }

    //------------------Address--------------------------
    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_5)
    @Feature(value = "ДМС ФЛ")
    @Story(value = "US-5.1 Оформление полиса ДМС физическим лицом")
    @Owner(value = "Сапожников Борис")
    @DisplayName("Валидация поля Регион")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest
    @ValueSource(strings = {"Моя 1 область", "Какая область?", "ВО какая область", "ВОТ ТАКАЯ ОБЛАСТЬ", "My Region", "Такая--то республика", "Такой-то  автономный округ", "Мой самый самый самый самый любимый регион", ""})
    public void checkRegionFieldTest(String region) {
        dmsPage.setRegion(region);
        Assertions.assertFalse(dmsPage.getFirstNameOfInsuredErrorMessage().isEmpty());
    }

    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_5)
    @Feature(value = "ДМС ФЛ")
    @Story(value = "US-5.1 Оформление полиса ДМС физическим лицом")
    @Owner(value = "Сапожников Борис")
    @DisplayName("Валидация поля Город")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest
    @ValueSource(strings = {"Мой 1 город", "Какой город?", "ВО какой город", "ВОТ ТАКОЙ ГОРОД", "My City", "Какой--то город", "Такой-то  город", "Мой самый самый самый самый любимый город", ""})
    public void checkCityFieldTest(String city) {
        dmsPage.setCity(city);
        Assertions.assertFalse(dmsPage.getCityErrorMessage().isEmpty());
    }

    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_5)
    @Feature(value = "ДМС ФЛ")
    @Story(value = "US-5.1 Оформление полиса ДМС физическим лицом")
    @Owner(value = "Сапожников Борис")
    @DisplayName("Валидация поля Район")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest
    @ValueSource(strings = {"Мой 1 район", "Какой район?", "ВО какой район", "ВОТ ТАКОЙ район", "My District", "Какой--то район", "Такой-то  район", "Мой самый самый самый самый любимый район"})
    public void checkDistrictFieldTest(String district) {
        dmsPage.setDistrict(district);
        Assertions.assertFalse(dmsPage.getDistrictErrorMessage().isEmpty());
    }

    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_5)
    @Feature(value = "ДМС ФЛ")
    @Story(value = "US-5.1 Оформление полиса ДМС физическим лицом")
    @Owner(value = "Сапожников Борис")
    @DisplayName("Валидация поля Улица")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest
    @ValueSource(strings = {"Моя 1 улица", "Какая улица?", "ВО какая улица", "ВОТ ТАКАЯ улица", "My Region", "Такая--то улица", "Такая-то  улица", "Моя самая самая самая самая любимая улица", ""})
    public void checkStreetFieldTest(String street) {
        dmsPage.setStreet(street);
        Assertions.assertFalse(dmsPage.getStreetErrorMessage().isEmpty());
    }

    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_5)
    @Feature(value = "ДМС ФЛ")
    @Story(value = "US-5.1 Оформление полиса ДМС физическим лицом")
    @Owner(value = "Сапожников Борис")
    @DisplayName("Валидация поля Номер дома")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest
    @ValueSource(strings = {"12345", "12?4", "A", "12/4", "12-4", " ", ""})
    public void checkHouseNumberFieldTest(String houseNumber) {
        dmsPage.setHouseNumber(houseNumber);
        Assertions.assertFalse(dmsPage.getHouseNumberErrorMessage().isEmpty());
    }

    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_5)
    @Feature(value = "ДМС ФЛ")
    @Story(value = "US-5.1 Оформление полиса ДМС физическим лицом")
    @Owner(value = "Сапожников Борис")
    @DisplayName("Валидация поля Корпус")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest
    @ValueSource(strings = {"12345", "12?4", "12/4", "12-4", " ", ""})
    public void checkBuildNumberFieldTest(String buildNumber) {
        dmsPage.setBuildNumber(buildNumber);
        Assertions.assertFalse(dmsPage.getBuildNumberErrorMessage().isEmpty());
    }

    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_5)
    @Feature(value = "ДМС ФЛ")
    @Story(value = "US-5.1 Оформление полиса ДМС физическим лицом")
    @Owner(value = "Сапожников Борис")
    @DisplayName("Валидация поля Квартира")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest
    @ValueSource(strings = {"12345", "12?4", "A", "12/4", "12-4", " ", ""})
    public void checkApartNumberFieldTest(String apartNumber) {
        dmsPage.setApartNumber(apartNumber);
        Assertions.assertFalse(dmsPage.getApartNumberErrorMessage().isEmpty());
    }
    //------------------Contact--------------------------
    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_5)
    @Feature(value = "ДМС ФЛ")
    @Story(value = "US-5.1 Оформление полиса ДМС физическим лицом")
    @Owner(value = "Сапожников Борис")
    @DisplayName("Валидация поля Email")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest
    @ValueSource(strings = {"чтотам@mail.ru", "smth@мейл.ру", "", "smth.@mail.ru", ".smth@mail.ru", "smth@mail.ru.", "smth@mail..ru", "s@mail.ru", "smth@", "sgrjnmail.ru", "smth@m@il.ru", "wqeqwe dfsd@mail.ru", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa@aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa.ru"})
    public void checkEmailFieldTest(String email) {
        dmsPage.setEmail(email);
        Assertions.assertFalse(dmsPage.getEmailErrorMessage().isEmpty());
    }

    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_5)
    @Feature(value = "ДМС ФЛ")
    @Story(value = "US-5.1 Оформление полиса ДМС физическим лицом")
    @Owner(value = "Сапожников Борис")
    @DisplayName("Валидация поля номер телефона")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest
    @ValueSource(strings = {"12345678901", "123456789", "", "+71234567890", "123A567890", "12345?7890", "12345 7890"})
    public void checkPhoneNumberFieldTest(String phoneNumber) {
        dmsPage.setPhoneNumber(phoneNumber);
        Assertions.assertFalse(dmsPage.getPhoneNumberErrorMessage().isEmpty());
    }
    //------------------Document--------------------------
    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_5)
    @Feature(value = "ДМС ФЛ")
    @Story(value = "US-5.1 Оформление полиса ДМС физическим лицом")
    @Owner(value = "Сапожников Борис")
    @DisplayName("Валидация поля Кем выдан")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest
    @ValueSource(strings = {"GU MVD of Russia", "", "ГУ МВД чего??", "ГУ МВД России ГУ МВД России ГУ МВД России ГУ МВД России ГУ МВД России ГУ МВД России ГУ МВД России ГУ "})
    public void checkNameFacilityIssuedTest(String nameFacilityIssued) {
        dmsPage.setNameFacilityIssued(nameFacilityIssued);
        Assertions.assertFalse(dmsPage.getNameFacilityIssuedErrorMessage().isEmpty());
        //Опционально проверять что текст переводится в верхний регистр
    }

    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_5)
    @Feature(value = "ДМС ФЛ")
    @Story(value = "US-5.1 Оформление полиса ДМС физическим лицом")
    @Owner(value = "Сапожников Борис")
    @DisplayName("Валидация поля Номер паспорта")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest
    @ValueSource(strings = {"123456789", "12345678901", "12?4", "123A567890", "123/567890", " ", ""})
    public void checkDocumentNumTest(String documentNum) {
        dmsPage.setDocumentNum(documentNum);
        Assertions.assertFalse(dmsPage.getDocumentNumErrorMessage().isEmpty());
    }

    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_5)
    @Feature(value = "ДМС ФЛ")
    @Story(value = "US-5.1 Оформление полиса ДМС физическим лицом")
    @Owner(value = "Сапожников Борис")
    @DisplayName("Валидация поля Дата выдачи")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest
    @ValueSource(strings = {"01.01.1200", "30.09.1997", "01.01.2025", "", "01.01.к077", "01.01.2?77"})
    public void checkDateIssuedDocumentTest(String dateIssuedDocument) {
        dmsPage.setDateIssuedDocument(dateIssuedDocument);
        Assertions.assertFalse(dmsPage.getDateIssuedDocumentErrorMessage().isEmpty());
    }

    //------------------Dates--------------------------
    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_5)
    @Feature(value = "ДМС ФЛ")
    @Story(value = "US-5.1 Оформление полиса ДМС физическим лицом")
    @Owner(value = "Сапожников Борис")
    @DisplayName("Валидация поля Дата начала срока страхования")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest
    @ValueSource(strings = {"01.01.1200", "14.07.2024", "", "01.01.к077", "01.01.2?77"})
    public void checkInsuranceStartDateTest(String insuranceStartDate) {
        dmsPage.setInsuranceStartDate(insuranceStartDate);
        Assertions.assertFalse(dmsPage.getInsuranceStartDateErrorMessage().isEmpty());
    }

    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_5)
    @Feature(value = "ДМС ФЛ")
    @Story(value = "US-5.1 Оформление полиса ДМС физическим лицом")
    @Owner(value = "Сапожников Борис")
    @DisplayName("Валидация чекбокса согласия на обработку персональных данных")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkAgreementTest() {
        dmsPage.checkAgreementCheckbox();
        dmsPage.uncheckAgreementCheckbox();
        Assertions.assertFalse(dmsPage.getAgreementCheckboxErrorMessage().isEmpty());
    }
}