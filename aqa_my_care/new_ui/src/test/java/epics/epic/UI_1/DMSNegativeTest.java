package epics.epic.UI_1;


import com.codeborne.selenide.WebDriverRunner;
import core.BaseTest;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;
import pages.DMSPage;


import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.webdriver;
import static com.codeborne.selenide.WebDriverConditions.url;


@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class DMSNegativeTest extends BaseTest {
    private DMSPage dmsPage;


    @BeforeEach
    public void preConditions() {
        dmsPage = new DMSPage();
    }


    @AfterEach
    public void postConditions() {
        WebDriverRunner.closeWindow();
    }


    @DisplayName("При заполнении поля 'Имя (страхователя)' невалидными значениями заявка на ДМС не отправится")
    @ParameterizedTest
    @ValueSource(strings = {"5", "#", "Danila", "ДанилаДанилаДанилаДанилаДанилаДанилаДанил", ""})
    public void checkInvalidNameField(String name) {
        dmsPage.setAllValidFields();
        dmsPage.setName(name);
        dmsPage.getAgreementCheckbox().click();
        dmsPage.getSendButton().click();
        dmsPage.getErrorField(dmsPage.getFirstName()).shouldNotBe(empty);
        dmsPage.getH2("Заявка на оформление ДМС подана").shouldNotBe(visible);


    }


    @DisplayName("При заполнении поля 'Фамилия (страхователя)' невалидными значениями заявка на ДМС не отправится")
    @ParameterizedTest
    @ValueSource(strings = {"5", "#", "-", "Popov", "ПоповПоповПоповПоповПоповПоповПоповПоповП", ""})
    public void checkInvalidLastNameField(String lastname) {
        dmsPage.setAllValidFields();
        dmsPage.setLastName(lastname);
        dmsPage.getAgreementCheckbox().click();
        dmsPage.getSendButton().click();
        dmsPage.getErrorField(dmsPage.getLastName()).shouldNotBe(empty);
        dmsPage.getH2("Заявка на оформление ДМС подана").shouldNotBe(visible);
    }


    @DisplayName("При заполнении поля 'Отчество (страхователя)' невалидными значениями заявка на ДМС не отправится")
    @ParameterizedTest
    @ValueSource(strings = {"5", "#", "Sergeevich", "СергеевичСергеевичСергеевичСергеевичСерге"})
    public void checkInvalidMiddleNameOfInsurerField(String middleName) {
        dmsPage.setAllValidFields();
        dmsPage.setMiddleName(middleName);
        dmsPage.getAgreementCheckbox().click();
        dmsPage.getSendButton().click();
        dmsPage.getErrorField(dmsPage.getMiddleName()).shouldNotBe(empty);
        dmsPage.getH2("Заявка на оформление ДМС подана").shouldNotBe(visible);
    }


    @DisplayName("При заполнении поля 'Имя (застрахованного)' невалидными значениями заявка на ДМС не отправится")
    @ParameterizedTest
    @ValueSource(strings = {"5", "#", "Danila", "ДанилаДанилаДанилаДанилаДанилаДанилаДанил"})
    public void checkInvalidNameOfInsuredField(String nameOfInsured) {
        dmsPage.setAllValidFields();
        dmsPage.setNameOfInsured(nameOfInsured);
        dmsPage.getAgreementCheckbox().click();
        dmsPage.getSendButton().click();
        dmsPage.getErrorField(dmsPage.getFirstNameOfInsured()).shouldNotBe(empty);
        dmsPage.getH2("Заявка на оформление ДМС подана").shouldNotBe(visible);
    }


    @DisplayName("При заполнении поля 'Фамилия (застрахованного)' невалидными значениями заявка на ДМС не отправится")
    @ParameterizedTest
    @ValueSource(strings = {"5", "#", "-", "Popov", "ПоповПоповПоповПоповПоповПоповПоповПоповП"})
    public void checkInvalidLastNameOfInsured(String lastname) {
        dmsPage.setAllValidFields();
        dmsPage.setLastNameOfInsured(lastname);
        dmsPage.getAgreementCheckbox().click();
        dmsPage.getSendButton().click();
        dmsPage.getErrorField(dmsPage.getLastNameOfInsured()).shouldNotBe(empty);
        dmsPage.getH2("Заявка на оформление ДМС подана").shouldNotBe(visible);
    }


    @DisplayName("При заполнении поля 'Отчество (застрахованного)' невалидными значениями заявка на ДМС не отправится")
    @ParameterizedTest
    @ValueSource(strings = {"5", "#", "Sergeevich", "СергеевичСергеевичСергеевичСергеевичСерге"})
    public void checkInvalidMiddleNameOfInsuredField(String middleNameOfInsured) {
        dmsPage.setAllValidFields();
        dmsPage.setMiddleNameOfInsured(middleNameOfInsured);
        dmsPage.getAgreementCheckbox().click();
        dmsPage.getSendButton().click();
        dmsPage.getErrorField(dmsPage.getMiddleNameOfInsured()).shouldNotBe(empty);
        dmsPage.getH2("Заявка на оформление ДМС подана").shouldNotBe(visible);
    }


    @DisplayName("При заполнении поля 'Регион' невалидными значениями заявка на ДМС не отправится")
    @ParameterizedTest
    @ValueSource(strings = {"5", "#", "Presnenskiy", "ПресненскийПресненскийПресненскийПресненс", ""})
    public void checkInvalidRegion(String region) {
        dmsPage.setAllValidFields();
        dmsPage.setRegion(region);
        dmsPage.getAgreementCheckbox().click();
        dmsPage.getSendButton().click();
        dmsPage.getErrorField(dmsPage.getRegion()).shouldNotBe(empty);
        dmsPage.getH2("Заявка на оформление ДМС подана").shouldNotBe(visible);
    }


    @DisplayName("При заполнении поля 'Город' невалидными значениями заявка на ДМС не отправится")
    @ParameterizedTest
    @ValueSource(strings = {"5", "#", "City", "СитиСитиСитиСитиСитиСитиСитиСитиСитиСитиС", ""})
    public void checkInvalidCity(String city) {
        dmsPage.setAllValidFields();
        dmsPage.setCityOfInsured(city);
        dmsPage.getAgreementCheckbox().click();
        dmsPage.getSendButton().click();
        dmsPage.getErrorField(dmsPage.getCityOfInsured()).shouldNotBe(empty);
        dmsPage.getH2("Заявка на оформление ДМС подана").shouldNotBe(visible);
    }


    @DisplayName("При заполнении поля 'Район' невалидными значениями заявка на ДМС не отправится")
    @ParameterizedTest
    @ValueSource(strings = {"5", "#", "Presnensky", "ПресненскийПресненскийПресненскийПресненс", ""})
    public void checkInvalidDistrict(String district) {
        dmsPage.setAllValidFields();
        dmsPage.setDistrict(district);
        dmsPage.getAgreementCheckbox().click();
        dmsPage.getSendButton().click();
        dmsPage.getErrorField(dmsPage.getDistrict()).shouldNotBe(empty);
        dmsPage.getH2("Заявка на оформление ДМС подана").shouldNotBe(visible);
    }


    @DisplayName("При заполнении поля 'Улица' невалидными значениями заявка на ДМС не отправится")
    @ParameterizedTest
    @ValueSource(strings = {"#", "Presnenskaya", "Пресненская набережнаяПресненская набережна", ""})
    public void checkInvalidStreet(String street) {
        dmsPage.setAllValidFields();
        dmsPage.setStreet(street);
        dmsPage.getAgreementCheckbox().click();
        dmsPage.getSendButton().click();
        dmsPage.getErrorField(dmsPage.getStreet()).shouldNotBe(empty);
        dmsPage.getH2("Заявка на оформление ДМС подана").shouldNotBe(visible);
    }


    @DisplayName("При заполнении поля 'Дом' невалидными значениями заявка на ДМС не отправится")
    @ParameterizedTest
    @ValueSource(strings = {"Пятый", "11111", ""})
    public void checkInvalidHouse(String house) {
        dmsPage.setAllValidFields();
        dmsPage.setHouseNumber(house);
        dmsPage.getAgreementCheckbox().click();
        dmsPage.getSendButton().click();
        dmsPage.getErrorField(dmsPage.getHouseNumber()).shouldNotBe(empty);
        dmsPage.getH2("Заявка на оформление ДМС подана").shouldNotBe(visible);
    }


    @DisplayName("При заполнении поля 'Корпус' невалидными значениями заявка на ДМС не отправится")
    @ParameterizedTest
    @ValueSource(strings = {"11111", "ААААА"})
    public void checkInvalidBuilding(String building) {
        dmsPage.setAllValidFields();
        dmsPage.setBuildNumber(building);
        dmsPage.getAgreementCheckbox().click();
        dmsPage.getSendButton().click();
        dmsPage.getErrorField(dmsPage.getBuildNumber()).shouldNotBe(empty);
        dmsPage.getH2("Заявка на оформление ДМС подана").shouldNotBe(visible);
    }


    @DisplayName("При заполнении поля 'Квартира' невалидными значениями заявка на ДМС не отправится")
    @ParameterizedTest
    @ValueSource(strings = {"11111", ""})
    public void checkInvalidFlat(String flat) {
        dmsPage.setAllValidFields();
        dmsPage.setApartNumber(flat);
        dmsPage.getAgreementCheckbox().click();
        dmsPage.getSendButton().click();
        dmsPage.getErrorField(dmsPage.getApartNumber()).shouldNotBe(empty);
        dmsPage.getH2("Заявка на оформление ДМС подана").shouldNotBe(visible);
    }


    @DisplayName("При заполнении поля 'Электронная почта' невалидными значениями заявка на ДМС не отправится")
    @ParameterizedTest
    @ValueSource(strings = {
            "mycare@mycarecom", "m@mycare.com",
            "mycaremycaremycare@mycaremycaremycaremycaremycaremycaremycaremycaremycaremycaremycaremycaremycaremycaremycaremycaremycmmmare.com",
            "mycaremycaremycaremycaremycaremycaremycaremycaremycaremycaremycam@mycare.com",
            "mycaremycare.com", "майкер@майкер.ком", "mycare@m",
            ".mycare@mycare.com", "mycare@mycare.com.", ""
    })
    public void checkInvalidEmail(String email) {
        dmsPage.setAllValidFields();
        dmsPage.setEmailOfInsured(email);
        dmsPage.getAgreementCheckbox().click();
        dmsPage.getSendButton().click();
        dmsPage.getErrorField(dmsPage.getEmail()).shouldNotBe(empty);
        dmsPage.getH2("Заявка на оформление ДМС подана").shouldNotBe(visible);
    }


    @DisplayName("При заполнении поля 'Телефон' невалидными значениями заявка на ДМС не отправится")
    @ParameterizedTest
    @ValueSource(strings = {"", "ааааааа", "916765874"})
    public void checkInvalidPhone(String phone) {
        dmsPage.setAllValidFields();
        dmsPage.setPhoneOfInsured(phone);
        dmsPage.getAgreementCheckbox().click();
        dmsPage.getSendButton().click();
        dmsPage.getErrorField(dmsPage.getPhoneNumber()).shouldNotBe(empty);
        dmsPage.getH2("Заявка на оформление ДМС подана").shouldNotBe(visible);
    }


    @DisplayName("При заполнении поля 'Кем выдан'(паспорт) невалидными значениями заявка на ДМС не отправится")
    @ParameterizedTest
    @ValueSource(strings = {"", "уфмсуфмсуфмсуфмсуфмсуфмсуфмсуфмсуфмсуфмсуфмсуфмсуфмсуфмсуфмсуфмсуфмсуфмсуфмсуфмсуфмсуфмсуфмсуфмсуфмсу"})
    public void checkInvalidFacilityIssued(String facilityIssued) {
        dmsPage.setAllValidFields();
        dmsPage.setNameFacilityIssued(facilityIssued);
        dmsPage.getAgreementCheckbox().click();
        dmsPage.getSendButton().click();
        dmsPage.getErrorField(dmsPage.getNameFacilityIssued()).shouldNotBe(empty);
        dmsPage.getH2("Заявка на оформление ДМС подана").shouldNotBe(visible);
    }


    @DisplayName("При заполнении поля 'Номер паспорта' невалидными значениями заявка на ДМС не отправится")
    @ParameterizedTest
    @ValueSource(strings = {"", "22222222222", "уфмсуфмсуфмсуфмсуфмсуфмсуфмсуфмсуфмсуфмсуфмсуфмсуфмсуфмсуфмсуфмсуфмсуфмсуфмсуфмсуфмсуфмсуфмсуфмсуфмсу"})
    public void checkInvalidPassport(String passportNumber) {
        dmsPage.setAllValidFields();
        dmsPage.setPasswordOfInsured(passportNumber);
        dmsPage.getAgreementCheckbox().click();
        dmsPage.getSendButton().click();
        dmsPage.getErrorField(dmsPage.getPasswordNumber()).shouldNotBe(empty);
        dmsPage.getH2("Заявка на оформление ДМС подана").shouldNotBe(visible);
    }


    @DisplayName("При заполнении поля 'Дата рождения' (страхующего) (1-я страница формы) невалидными значениями заявка на ДМС не отправится")
    @ParameterizedTest
    @MethodSource("utils.DataGenerator#getInvalidInsuredBirthDayDate")
    public void checkInvalidDateBirthOfInsurerFirstPage(String keySet) {
        dmsPage
                .openDmsPage()
                .setDateByDigitsFirstPage("Выберите параметры", "Дата рождения", keySet)
                .chooseCity("Хабаровск");
        dmsPage.getConfirmArrangeInsuranceButton().click();
                dmsPage.getCalendarErrorField("Выберите параметры", "Дата рождения").shouldBe(visible);
        webdriver().shouldHave(url("http://172.17.1.83/insurance/dms/application-filling"));
    }




    @DisplayName("При заполнении поля 'Дата рождения' (страхующего) (2-я страница формы) невалидными значениями заявка на ДМС не отправится")
    @ParameterizedTest
    @MethodSource("utils.DataGenerator#getInvalidInsuredBirthDayDate")
    public void checkInvalidDateBirthOfInsurerSecondPage(String insurerBirthday) {
        dmsPage
                .setAllValidFields();
        dmsPage.setDateByDigits("Страхователь", "Дата рождения", insurerBirthday);
        dmsPage.getAgreementCheckbox().click();
        dmsPage.getSendButton().click();
        dmsPage.getCalendarErrorField("Страхователь", "Дата рождения").shouldBe(visible);
        dmsPage.getH2("Заявка на оформление ДМС подана").shouldNotBe(visible);
    }


    @DisplayName("При заполнении поля 'Дата рождения' (застрахованного) (2-я страница формы) невалидными значениями заявка на ДМС не отправится")
    @ParameterizedTest
    @MethodSource("utils.DataGenerator#getInvalidInsuredBirthDayDate")
    public void checkInvalidDateBirthOfInsuredSecondPage(String insuredBirthday) {
        dmsPage
                .setAllValidFields();
        dmsPage.setDateByDigits("Застрахованный", "Дата рождения", insuredBirthday);
        dmsPage.getAgreementCheckbox().click();
        dmsPage.getSendButton().click();
        dmsPage.getCalendarErrorField("Застрахованный", "Дата рождения").shouldBe(visible);
        dmsPage.getH2("Заявка на оформление ДМС подана").shouldNotBe(visible);
    }


    @DisplayName("При заполнении поля 'Дата выдачи' (паспорта) застрахованного невалидными значениями заявка на ДМС не отправится")
    @ParameterizedTest
    @MethodSource("utils.DataGenerator#getInvalidPassportDate")
    public void checkInvalidPassportReceiveDate(String invalidPassport) {
        dmsPage
                .setAllValidFields();
        dmsPage.setDateByDigits("Паспортные данные", "Дата выдачи", invalidPassport);
        dmsPage.getAgreementCheckbox().click();
        dmsPage.getSendButton().click();
        dmsPage.getCalendarErrorField("Паспортные данные", "Дата выдачи").shouldBe(visible);
        dmsPage.getH2("Заявка на оформление ДМС подана").shouldNotBe(visible);
    }


    @DisplayName("При заполнении поля 'Дата начала' (действия страховки) невалидными значениями заявка на ДМС не отправится")
    @ParameterizedTest
    @MethodSource("utils.DataGenerator#getInvalidInsuranceStartDate")
    public void checkInvalidInsuranceStart(String invalidStartDate) {
        dmsPage
                .setAllValidFields();
        dmsPage.setDateByDigits("Срок страхования", "Дата начала", invalidStartDate);
        dmsPage.getAgreementCheckbox().click();
        dmsPage.getSendButton().click();
        dmsPage.getCalendarErrorField("Срок страхования", "Дата начала").shouldBe(visible);
        dmsPage.getH2("Заявка на оформление ДМС подана").shouldNotBe(visible);


    }
}















