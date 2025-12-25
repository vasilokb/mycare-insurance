package epics.epic_2.US_2_3;

import dictionary.AnnotationForEpic;
import dictionary.AnnotationForTag;
import core.BaseTests;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Owner;
import io.qameta.allure.Story;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import pages.ProfileIndividualPage;

@DisplayName("Проверка индивидуального профиля")
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class ChangeIndividualProfileInfoInvalidTests extends BaseTests {

    static ProfileIndividualPage profileIndividualPage;

    @BeforeAll
    public static void preconditions() {
        profileIndividualPage = new ProfileIndividualPage();
        profileIndividualPage.setValidData();
    }

    //------------------Personal--------------------------
    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_2)
    @Feature(value = "Профиль физ.лица")
    @Story(value = "US-2.3 Изменение данных профиля физ. лица")
    @Owner(value = "Сапожников Борис")
    @DisplayName("Валидация поля Имя")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest
    @ValueSource(strings = {"Жене4ка", "Жене?ка", "ЖЕнечка", "ЖЕНЕЧКА", "Genexka", "кто-то", "Кто--То", "Кто  то", "Еееееееееееееееееееееееееееееееееееееееее", ""})
    public void checkFirstNameFieldTest(String firstName) {

        profileIndividualPage.setFirstNameField(firstName);
        Assertions.assertFalse(profileIndividualPage.getFirstNameFieldErrorMessage().isEmpty());
        /*1. Опционально проверять что значение поля совпадает с вводимым значением (прояверяем что поле не запрещает ввод каких-либо символов)
        Assertions.assertEquals(name, profilePage.getFirstName());*/
        /*2. Опционально проверять активность кнопки отправки (disabled) - нужна обработка исключений от Assertion
        Assertions.assertFalse(profilePage.checkSendButtonIsEnabled());
        profilePage.setFirstName("Гомер");*/
        /*3. Опционально проверять соответствие текста сообщения об ошибке ожидаемому
        Assertions.assertFalse(profilePage.getFirstNameErrorMessage().equals("Сообщение"));*/
    }

    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_2)
    @Feature(value = "Профиль физ.лица")
    @Story(value = "US-2.3 Изменение данных профиля физ. лица")
    @Owner(value = "Сапожников Борис")
    @DisplayName("Валидация поля Фамилия")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest
    @ValueSource(strings = {"Жене4ка", "Жене?ка", "ЖЕнечка", "ЖЕНЕЧКА", "Genexka", "кто-то", "Кто--То", "Кто  то", "Еееееееееееееееееееееееееееееееееееееееее", ""})
    public void checkLastNameFieldTest(String lastName) {
        profileIndividualPage.setLastNameField(lastName);
        Assertions.assertFalse(profileIndividualPage.getLastNameFieldErrorMessage().isEmpty());
    }

    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_2)
    @Feature(value = "Профиль физ.лица")
    @Story(value = "US-2.3 Изменение данных профиля физ. лица")
    @Owner(value = "Сапожников Борис")
    @DisplayName("Валидация поля Отчество")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest
    @ValueSource(strings = {"Жене4ка", "Жене?ка", "ЖЕнечка", "ЖЕНЕЧКА", "Genexka", "кто-то", "Кто--То", "Кто  то", "Еееееееееееееееееееееееееееееееееееееееее"})
    public void checkMiddleNameFieldTest(String middleName) {
        profileIndividualPage.setMiddleNameField(middleName);
        Assertions.assertFalse(profileIndividualPage.getMiddleNameFieldErrorMessage().isEmpty());
    }

    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_2)
    @Feature(value = "Профиль физ.лица")
    @Story(value = "US-2.3 Изменение данных профиля физ. лица")
    @Owner(value = "Сапожников Борис")
    @DisplayName("Валидация поля Дата рождения")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest
    @ValueSource(strings = {"01.01.1843", "01.01.2023", "01.01.2077", "", "01.01.к077", "01.01.2?77", "31.02.2001"})
    public void checkBirthDateFieldTest(String birthDate) {
        profileIndividualPage.setDateOfBirthField(birthDate);
        Assertions.assertFalse(profileIndividualPage.getDateOfBirthFieldErrorMessage().isEmpty());
    }
    //------------------Passport--------------------------

    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_2)
    @Feature(value = "Профиль физ.лица")
    @Story(value = "US-2.3 Изменение данных профиля физ. лица")
    @Owner(value = "Сапожников Борис")
    @DisplayName("Валидация поля Серия паспорта")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest
    @ValueSource(strings = {"Abcd", "12345678901", "12?4", "123A567890", "123/567890", " ", ""})
    public void checkDocumentSeriesFieldTest(String documentNum) {
        profileIndividualPage.setDocumentSeriesField(documentNum);
        Assertions.assertFalse(profileIndividualPage.getDocumentSeriesFieldErrorMessage().isEmpty());
    }

    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_2)
    @Feature(value = "Профиль физ.лица")
    @Story(value = "US-2.3 Изменение данных профиля физ. лица")
    @Owner(value = "Сапожников Борис")
    @DisplayName("Валидация поля Номер паспорта")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest
    @ValueSource(strings = {"123456789", "12345678901", "12?4", "123A567890", "123/567890", " ", ""})
    public void checkDocumentNumberFieldTest(String documentNum) {
        profileIndividualPage.setDocumentNumberField(documentNum);
        Assertions.assertFalse(profileIndividualPage.getDocumentNumberFieldErrorMessage().isEmpty());
    }

    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_2)
    @Feature(value = "Профиль физ.лица")
    @Story(value = "US-2.3 Изменение данных профиля физ. лица")
    @Owner(value = "Сапожников Борис")
    @DisplayName("Валидация поля Дата выдачи")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest
    @ValueSource(strings = {"01.01.1200", "30.09.1997", "01.01.2025", "", "01.01.к077", "01.01.2?77"})
    public void checkDateIssuedDocumentTest(String dateIssuedDocument) {
        profileIndividualPage.setIssuedDateField(dateIssuedDocument);
        Assertions.assertFalse(profileIndividualPage.getIssuedDateFieldErrorMessage().isEmpty());
    }

    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_2)
    @Feature(value = "Профиль физ.лица")
    @Story(value = "US-2.3 Изменение данных профиля физ. лица")
    @Owner(value = "Сапожников Борис")
    @DisplayName("Валидация поля Кем выдан")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest
    @ValueSource(strings = {"GU MVD of Russia", "", "ГУ МВД чего??", "ГУ МВД России ГУ МВД России ГУ МВД России ГУ МВД России ГУ МВД России ГУ МВД России ГУ МВД России ГУ "})
    public void checkNameFacilityIssuedTest(String nameFacilityIssued) {
        profileIndividualPage.setIssuedByField(nameFacilityIssued);
        Assertions.assertFalse(profileIndividualPage.getIssuedByFieldErrorMessage().isEmpty());
        //Опционально проверять что текст переводится в верхний регистр
    }

    //------------------Address--------------------------
    //Требования к полям не определены в документации, поэтому непонятно как тестировать
    /*@Order(9)
    @Owner(value = "Сапожников Борис")
    @DisplayName("Валидация поля Адрес регистрации")
    @ParameterizedTest
    @ValueSource(strings = {"Моя 1 область", "Какая область?", "ВО какая область", "ВОТ ТАКАЯ ОБЛАСТЬ", "My Region", "Такая--то республика", "Такой-то  автономный округ", "Мой самый самый самый самый любимый регион", ""})
    public void checkRegionField(String region){
        profilePage.setAddressRegisterField(region);
        Assertions.assertFalse(profilePage.getAddressRegisterFieldErrorMessage().isEmpty());
    }
    @Order(10)
    @Owner(value = "Сапожников Борис")
    @DisplayName("Валидация поля Адрес проживания")
    @ParameterizedTest
    @ValueSource(strings = {"Мой 1 город", "Какой город?", "ВО какой город", "ВОТ ТАКОЙ ГОРОД", "My City", "Какой--то город", "Такой-то  город", "Мой самый самый самый самый любимый город", ""})
    public void checkCityField(String city){
        profilePage.setAddressLivingField(city);
        Assertions.assertFalse(profilePage.getAddressLivingFieldErrorMessage().isEmpty());
    }*/
    //------------------Contact--------------------------

    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_2)
    @Feature(value = "Профиль физ.лица")
    @Story(value = "US-2.3 Изменение данных профиля физ. лица")
    @Owner(value = "Сапожников Борис")
    @DisplayName("Валидация поля Email")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest
    @ValueSource(strings = {"чтотам@mail.ru", "smth@мейл.ру", "", "smth.@mail.ru", ".smth@mail.ru", "smth@mail.ru.", "smth@mail..ru", "s@mail.ru", "smth@", "sgrjnmail.ru", "smth@m@il.ru", "wqeqwe dfsd@mail.ru", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa@aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa.ru"})
    public void checkEmailFieldTest(String email) {
        profileIndividualPage.setEmailField(email);
        Assertions.assertFalse(profileIndividualPage.getEmailFieldErrorMessage().isEmpty());
    }

    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_2)
    @Feature(value = "Профиль физ.лица")
    @Story(value = "US-2.3 Изменение данных профиля физ. лица")
    @Owner(value = "Сапожников Борис")
    @DisplayName("Валидация поля номер телефона")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest
    @ValueSource(strings = {"12345678901", "123456789", "", "+71234567890", "123A567890", "12345?7890", "12345 7890"})
    public void checkPhoneNumberFieldTest(String phoneNumber) {
        profileIndividualPage.getAddPhoneNumberButton().click();
        profileIndividualPage.setPhoneNumberField(0, phoneNumber);
        Assertions.assertFalse(profileIndividualPage.getPhoneNumberFieldErrorMessage(0).isEmpty());
    }
}