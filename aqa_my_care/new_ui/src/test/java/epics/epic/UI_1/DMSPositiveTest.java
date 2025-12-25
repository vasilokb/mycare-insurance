

package epics.epic.UI_1;


import com.codeborne.selenide.WebDriverRunner;
import com.github.javafaker.Faker;
import core.BaseTest;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;
import pages.DMSPage;


import static com.codeborne.selenide.Condition.visible;


@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class DMSPositiveTest extends BaseTest {
    private DMSPage dmsPage;


    @BeforeEach
    public void preconditions() {
        dmsPage = new DMSPage();
    }


    @AfterEach
    public void postConditions() {
        WebDriverRunner.closeWindow();
    }


    @DisplayName("При заполнении всех полей валидными значениями заявка на ДМС отправится")
    @Test
    public void checkAllValidFields() {
        dmsPage.setAllValidFields();
        dmsPage.getAgreementCheckbox().click();
        dmsPage.getSendButton().click();
        dmsPage.getH2("Заявка на оформление ДМС подана").shouldBe(visible);
    }

    @DisplayName("При заполнении поля 'Имя (страхователя)' валидными значениями заявка на ДМС отправится")
    @ParameterizedTest
    @MethodSource("utils.DataGenerator#getValid1to40CyrillicTextWithSpacesAndHyphen")
    public void checkValidNameField(String name) {
        dmsPage.setAllValidFields();
        dmsPage.setName(name);
        dmsPage.getAgreementCheckbox().click();
        dmsPage.getSendButton().click();
        dmsPage.getErrorField(dmsPage.getFirstName()).shouldNotBe(visible);
        dmsPage.getH2("Заявка на оформление ДМС подана").shouldBe(visible);
    }


    @DisplayName("При заполнении поля 'Фамилия (страхователя)' валидными значениями заявка на ДМС отправится")
    @ParameterizedTest
    @MethodSource("utils.DataGenerator#getValid1to40CyrillicTextWithSpacesAndHyphen")
    public void checkValidLastNameField(String lastname) {
        dmsPage.setAllValidFields();
        dmsPage.setLastName(lastname);
        dmsPage.getAgreementCheckbox().click();
        dmsPage.getSendButton().click();
        dmsPage.getErrorField(dmsPage.getLastName()).shouldNotBe(visible);
        dmsPage.getH2("Заявка на оформление ДМС подана").shouldBe(visible);


    }


    @DisplayName("При заполнении поля 'Отчество (страхователя)' валидными значениями заявка на ДМС отправится")
    @ParameterizedTest
    @ValueSource(strings = {"С", "", "СергеевичСергеевичСергеевичСергеевичСерг", "СергеевичСергеевичСергеевичСергеевичСер", "Серг-Серг", "Серг серг"})
    public void checkValidMiddleNameOfInsurerField(String string) {
        dmsPage.setAllValidFields();
        dmsPage.setMiddleName(string);
        dmsPage.getAgreementCheckbox().click();
        dmsPage.getSendButton().click();
        dmsPage.getErrorField(dmsPage.getMiddleName()).shouldNotBe(visible);
        dmsPage.getH2("Заявка на оформление ДМС подана").shouldBe(visible);


    }


    @DisplayName("При заполнении поля 'Имя (застрахованного)' валидными значениями заявка на ДМС отправится")
    @ParameterizedTest
    @MethodSource("utils.DataGenerator#getValid1to40CyrillicTextWithSpacesAndHyphen")
    public void checkValidNameOfInsuredField(String nameOfInsured) {
        dmsPage.setAllValidFields();
        dmsPage.setNameOfInsured(nameOfInsured);
        dmsPage.getAgreementCheckbox().click();
        dmsPage.getSendButton().click();
        dmsPage.getErrorField(dmsPage.getFirstNameOfInsured()).shouldNotBe(visible);
        dmsPage.getH2("Заявка на оформление ДМС подана").shouldBe(visible);
    }


    @DisplayName("При заполнении поля 'Фамилия (застрахованного)' валидными значениями заявка на ДМС отправится")
    @ParameterizedTest
    @MethodSource("utils.DataGenerator#getValid1to40CyrillicTextWithSpacesAndHyphen")
    public void checkValidLastNameOfInsured(String lastname) {
        dmsPage.setAllValidFields();
        dmsPage.getLastName().setValue(lastname);
        dmsPage.getAgreementCheckbox().click();
        dmsPage.getSendButton().click();
        dmsPage.getErrorField(dmsPage.getLastName()).shouldNotBe(visible);
        dmsPage.getH2("Заявка на оформление ДМС подана").shouldBe(visible);
    }


    @DisplayName("При заполнении поля 'Отчество (застрахованного)' валидными значениями заявка на ДМС отправится")
    @ParameterizedTest
    @ValueSource(strings = {"С", "", "СергеевичСергеевичСергеевичСергеевичСерг", "СергеевичСергеевичСергеевичСергеевичСер", "Серг-Серг", "Серг серг"})
    public void checkValidMiddleNameOfInsuredField(String string) {
        dmsPage.setAllValidFields();
        dmsPage.setMiddleNameOfInsured(string);
        dmsPage.getAgreementCheckbox().click();
        dmsPage.getSendButton().click();
        dmsPage.getErrorField(dmsPage.getMiddleNameOfInsured()).shouldNotBe(visible);
        dmsPage.getH2("Заявка на оформление ДМС подана").shouldBe(visible);
    }


    @DisplayName("При заполнении поля 'Регион' валидными значениями заявка на ДМС отправится")
    @ParameterizedTest
    @MethodSource("utils.DataGenerator#getValid1to40CyrillicTextWithSpacesAndHyphen")
    public void checkValidRegion(String region) {
        dmsPage.setAllValidFields();
        dmsPage.setRegion(region);
        dmsPage.getAgreementCheckbox().click();
        dmsPage.getSendButton().click();
        dmsPage.getErrorField(dmsPage.getRegion()).shouldNotBe(visible);
        dmsPage.getH2("Заявка на оформление ДМС подана").shouldBe(visible);
    }


    @DisplayName("При заполнении поля 'Город' валидными значениями заявка на ДМС отправится")
    @ParameterizedTest
    @MethodSource("utils.DataGenerator#getValid1to40CyrillicTextWithSpacesAndHyphen")
    public void checkValidCity(String city) {
        dmsPage.setAllValidFields();
        dmsPage.setCityOfInsured(city);
        dmsPage.getAgreementCheckbox().click();
        dmsPage.getSendButton().click();
        dmsPage.getErrorField(dmsPage.getCityOfInsured()).shouldNotBe(visible);
        dmsPage.getH2("Заявка на оформление ДМС подана").shouldBe(visible);
    }


    @DisplayName("При заполнении поля 'Район' валидными значениями заявка на ДМС отправится")
    @ParameterizedTest
    @MethodSource("utils.DataGenerator#getValid1to40CyrillicTextWithSpacesAndHyphen")
    public void checkValidDistrict(String district) {
        dmsPage.setAllValidFields();
        dmsPage.setDistrict(district);
        dmsPage.getAgreementCheckbox().click();
        dmsPage.getSendButton().click();
        dmsPage.getErrorField(dmsPage.getDistrict()).shouldNotBe(visible);
        dmsPage.getH2("Заявка на оформление ДМС подана").shouldBe(visible);
    }


    @DisplayName("При заполнении поля 'Улица' валидными значениями заявка на ДМС отправится")
    @ParameterizedTest
    @ValueSource(strings = {"и", "Имяимяимяимяимяимяимяимяимяимяимяимяимяи", "Имяимяимяимяимяимяим", "Им", "И и", "И - и", "Имяимяимяимяимяимяимяимяимяимяимяимяимя", "абвгдеёжзийклмнопрстуфхцчшщъыьэюяАБВГДЕЁЖЗИЙКЛМНОПРСТУФХЦЧШЩЪЫЬЭЮЯ", "абвгдежзийклмнопрстуфхцчшщъыьэюя", "АБВГДЕЖЗИЙКЛМНОПРСТУФХЦЧШЩЪЫЬЭЮЯ", "А-а", "И.И.", "А'А"})
    public void checkValidStreet(String street) {
        dmsPage.setAllValidFields();
        dmsPage.setStreet(street);
        dmsPage.getAgreementCheckbox().click();
        dmsPage.getSendButton().click();
        dmsPage.getErrorField(dmsPage.getStreet()).shouldNotBe(visible);
        dmsPage.getH2("Заявка на оформление ДМС подана").shouldBe(visible);
    }


    @DisplayName("При заполнении поля 'Дом' валидными значениями заявка на ДМС отправится")
    @ParameterizedTest
    @ValueSource(strings = {"1", "1111"})
    public void checkValidHouse(String house) {
        dmsPage.setAllValidFields();
        dmsPage.setHouseNumber(house);
        dmsPage.getAgreementCheckbox().click();
        dmsPage.getSendButton().click();
        dmsPage.getErrorField(dmsPage.getHouseNumber()).shouldNotBe(visible);
        dmsPage.getH2("Заявка на оформление ДМС подана").shouldBe(visible);
    }


    @DisplayName("При заполнении поля 'Корпус' валидными значениями заявка на ДМС отправится")
    @ParameterizedTest
    @ValueSource(strings = {"", "1", "1111", "11а", "11А"})
    public void checkValidBuilding(String string) {
        dmsPage.setAllValidFields();
        dmsPage.setBuildNumber(string);
        dmsPage.getAgreementCheckbox().click();
        dmsPage.getSendButton().click();
        dmsPage.getErrorField(dmsPage.getBuildNumber()).shouldNotBe(visible);
        dmsPage.getH2("Заявка на оформление ДМС подана").shouldBe(visible);
    }


    @DisplayName("При заполнении поля 'Квартира' валидными значениями заявка на ДМС отправится")
    @ParameterizedTest
    @ValueSource(strings = {"", "1", "1111", "11а", "11А"})
    public void checkValidFlat(String string) {
        dmsPage.setAllValidFields();
        dmsPage.setApartNumber(string);
        dmsPage.getAgreementCheckbox().click();
        dmsPage.getSendButton().click();
        dmsPage.getErrorField(dmsPage.getApartNumber()).shouldNotBe(visible);
        dmsPage.getH2("Заявка на оформление ДМС подана").shouldBe(visible);
    }


    @DisplayName("При заполнении поля 'Электронная почта' валидными значениями заявка на ДМС отправится")
    @ParameterizedTest
    @ValueSource(strings = {"my@mycare.com", "mycaremycaremycaremycaremycaremycarevmycaremycaremycaremycaremyc@care.com",
            "mycare@ycaremycaremycaremycaremycaremycarevmycaremycaremycaremyca.com",
    })
    public void checkValidEmail(String string) {
        dmsPage.setAllValidFields();
        dmsPage.setEmailOfInsured(string);
        dmsPage.getAgreementCheckbox().click();
        dmsPage.getSendButton().click();
        dmsPage.getErrorField(dmsPage.getEmail()).shouldNotBe(visible);
        dmsPage.getH2("Заявка на оформление ДМС подана").shouldBe(visible);
    }


    @DisplayName("При заполнении поля 'Телефон' валидными значениями заявка на ДМС отправится")
    @Test
    public void checkValidPhone() {
        Faker faker = new Faker();
        dmsPage.setAllValidFields();
        dmsPage.setPhoneOfInsured(faker.numerify("##########"));
        dmsPage.getAgreementCheckbox().click();
        dmsPage.getSendButton().click();
        dmsPage.getErrorField(dmsPage.getPhoneNumber()).shouldNotBe(visible);
        dmsPage.getH2("Заявка на оформление ДМС подана").shouldBe(visible);
    }


    @DisplayName("При заполнении поля 'Кем выдан'(паспорт) валидными значениями заявка на ДМС отправится")
    @ParameterizedTest
    @ValueSource(strings = {"Ы", "ЫЫЫЫЫЫЫЫЫЫЫЫЫЫЫЫЫЫЫЫЫЫЫЫЫЫЫЫЫЫЫЫЫЫЫЫЫЫЫЫЫЫЫЫЫЫЫЫЫЫЫЫЫЫЫЫЫЫЫЫЫЫЫЫЫЫЫЫЫЫЫЫЫЫЫЫЫЫЫЫЫЫЫЫЫЫЫЫЫЫЫЫЫЫЫЫЫЫЫЫ"})
    public void checkValidFacilityIssued(String string) {
        dmsPage.setAllValidFields();
        dmsPage.setNameFacilityIssued(string);
        dmsPage.getAgreementCheckbox().click();
        dmsPage.getSendButton().click();
        dmsPage.getErrorField(dmsPage.getNameFacilityIssued()).shouldNotBe(visible);
        dmsPage.getH2("Заявка на оформление ДМС подана").shouldBe(visible);
    }


    @DisplayName("При заполнении поля 'Номер паспорта' валидными значениями заявка на ДМС отправится")
    @Test
    public void checkValidPassport() {
        Faker faker = new Faker();
        dmsPage.setAllValidFields();
        dmsPage.setPasswordOfInsured(faker.numerify("##########"));
        dmsPage.getAgreementCheckbox().click();
        dmsPage.getSendButton().click();
        dmsPage.getErrorField(dmsPage.getPasswordNumber()).shouldNotBe(visible);
        dmsPage.getH2("Заявка на оформление ДМС подана").shouldBe(visible);
    }


    @DisplayName("При заполнении поля 'Дата рождения' (страхующего) (1-я страница формы) валидными значениями заявка на ДМС отправится")
    @ParameterizedTest
    @MethodSource("utils.DataGenerator#getValidInsuredBirthDayDate")
    public void checkValidDateBirthOfInsurerFirstPage(String keySet) {
        dmsPage
                .openDmsPage()
                .setDateByDigitsFirstPage("Выберите параметры", "Дата рождения", keySet)
                .chooseCity("Хабаровск");
        dmsPage.getCalendarErrorField("Выберите параметры", "Дата рождения").shouldNotBe(visible);
        dmsPage.getConfirmArrangeInsuranceButton().click();
        Assertions.assertTrue(dmsPage.getPurpleCheckIcon().isDisplayed()); //смена цифры "1" в строке "Расчет" на фиолетовую галку - признак того, что мы на 2-ой странице.
    }


    @DisplayName("При заполнении поля 'Дата рождения' (страхующего) (2-я страница формы) валидными значениями заявка на ДМС отправится")
    @ParameterizedTest
    @MethodSource("utils.DataGenerator#getValidInsuredBirthDayDate")
    public void checkValidDateBirthOfInsurerSecondPage(String insurerBirthday) {
        dmsPage
                .setAllValidFields();
        dmsPage.setDateByDigits("Страхователь", "Дата рождения", insurerBirthday);
        dmsPage.getAgreementCheckbox().click();
        dmsPage.getSendButton().click();
        dmsPage.getCalendarErrorField("Страхователь", "Дата рождения").shouldNotBe(visible);
        dmsPage.getH2("Заявка на оформление ДМС подана").shouldBe(visible);
    }


    @DisplayName("При заполнении поля 'Дата рождения' (застрахованного) (2-я страница формы) валидными значениями заявка на ДМС отправится")
    @ParameterizedTest
    @MethodSource("utils.DataGenerator#getValidInsuredBirthDayDate")
    public void checkValidDateBirthOfInsuredSecondPage(String insuredBirthday) {
        dmsPage
                .setAllValidFields();
        dmsPage.setDateByDigits("Застрахованный", "Дата рождения", insuredBirthday);
        dmsPage.getAgreementCheckbox().click();
        dmsPage.getSendButton().click();
        dmsPage.getCalendarErrorField("Застрахованный", "Дата рождения").shouldNotBe(visible);
        dmsPage.getH2("Заявка на оформление ДМС подана").shouldBe(visible);
    }


    @DisplayName("При заполнении поля 'Дата выдачи' (паспорта) застрахованного валидными значениями заявка на ДМС отправится")
    @ParameterizedTest
    @MethodSource("utils.DataGenerator#getValidPassportDate")
    public void checkValidPassportReceiveDate(String ValidPassport) {
        dmsPage
                .setAllValidFields();
        dmsPage.setDateByDigits("Паспортные данные", "Дата выдачи", ValidPassport);
        dmsPage.getAgreementCheckbox().click();
        dmsPage.getSendButton().click();
        dmsPage.getCalendarErrorField("Паспортные данные", "Дата выдачи").shouldNotBe(visible);
        dmsPage.getH2("Заявка на оформление ДМС подана").shouldBe(visible);
    }


    @DisplayName("При заполнении поля 'Дата начала' (действия страховки) валидными значениями заявка на ДМС отправится")
    @ParameterizedTest
    @MethodSource("utils.DataGenerator#getValidInsuranceStartDate")
    public void checkValidInsuranceStart(String ValidStartDate) {
        dmsPage
                .setAllValidFields();
        dmsPage.setDateByDigits("Срок страхования", "Дата начала", ValidStartDate);
        dmsPage.getAgreementCheckbox().click();
        dmsPage.getSendButton().click();
        dmsPage.getCalendarErrorField("Срок страхования", "Дата начала").shouldNotBe(visible);
        dmsPage.getH2("Заявка на оформление ДМС подана").shouldBe(visible);


    }

}


