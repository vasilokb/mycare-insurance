package epics.epic_8.us_8_5;

import core.BaseTests;
import dictionary.AnnotationForEpic;
import dictionary.AnnotationForTag;
import dictionary.TypeOfTest;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Link;
import io.qameta.allure.Owner;
import io.qameta.allure.Story;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.openqa.selenium.WebElement;
import pages.InsuranceAviationFormPage;

import java.util.List;

import static dictionary.MyCareAnnotation.NEGATIVE;

@Tag(AnnotationForTag.UI)
@TypeOfTest(NEGATIVE)
@Epic(AnnotationForEpic.EPIC_8)
@Feature(value = "Оформление полиса")
@Story(value = "US-8.5 Оформление полиса по страхованию авиаций")
@Owner(value = "Сергеева Анастасия")
@DisplayName(value = "Негативные тесты третьего шага формы - Оформление полиса по страхованию авиаций")
@Link(value = "MYCR-1933", url = "https://jira.astondevs.ru/browse/MYCR-1933")
public class CheckFormAviationThirdStepNegativeTests extends BaseTests {

    private InsuranceAviationFormPage insuranceAviationFormPage;

    @BeforeEach
    public void precondition() {
        insuranceAviationFormPage = new InsuranceAviationFormPage();
        insuranceAviationFormPage.fillValidInsuranceDatesWithoutExtras();
        insuranceAviationFormPage.clickToStepTwoButton();
        insuranceAviationFormPage.clickGoToStepThreeButton();
    }

    @ParameterizedTest
    @ValueSource (strings = {"АРрпоалвы", "$#@_^&*%"})
    @DisplayName(value = "Проверка заполнения поля 'Бортовой номер' кириллицой, спецсимволами кроме '-'")
    public void invalidCharactersInAircraftRegistrationNumberTest(String invalidValue) {
        insuranceAviationFormPage.enterAircraftRegistrationNumber(invalidValue);
        Assertions.assertEquals("Строка может содержать только латиницу,цифры, тире и пробелы", insuranceAviationFormPage.displayInputFieldErrors("Бортовой номер"), "Сообщение об ошибке при вводе кириллицы или спецсимволов кроме '-' не соответствует");
    }

    @Test
    @DisplayName(value = "Проверка заполнения поля 'Бортовой номер' недопустимым количеством символов")
    public void exceedingAircraftRegistrationNumberLengthTest() {
        insuranceAviationFormPage.enterAircraftRegistrationNumber("12345678910");
        Assertions.assertEquals("Строка не должна превышать 8 символов", insuranceAviationFormPage.displayInputFieldErrors("Бортовой номер"), "Сообщение об ошибке при вводе недопустимого кол-ва символов не соответствует");
    }

    @ParameterizedTest
    @ValueSource(strings = {"SD--123-", "--------"})
    @DisplayName(value = "Проверка ввода более одного тире в поле 'Бортовой номер'")
    public void aircraftRegistrationNumberWithHyphensTest(String invalidValue) {
        insuranceAviationFormPage.enterAircraftRegistrationNumber(invalidValue);
        insuranceAviationFormPage.enterOperatorFullName("Иванов Иван Иванович");
        insuranceAviationFormPage.enterAirworthinessCertificateNumber("А454789745");
        insuranceAviationFormPage.enterAirworthinessCertificateExpiryDate();
        insuranceAviationFormPage.clickSubmitButton();
        Assertions.assertFalse(insuranceAviationFormPage.checkSuccessMessage(), "Сообщение об успехе появилось при вводе более одного тире в поле");
    }

    @ParameterizedTest
    @ValueSource (strings = {"        ", " AS-4578", "AS-4578 "})
    @DisplayName(value = "Проверка заполнения поля 'Бортовой номер' пробелами")
    public void aircraftRegistrationNumberWithSpacesTest(String invalidValue) {
        insuranceAviationFormPage.enterAircraftRegistrationNumber(invalidValue);
        insuranceAviationFormPage.enterOperatorFullName("Иванов Иван Иванович");
        insuranceAviationFormPage.enterAirworthinessCertificateNumber("А454789745");
        insuranceAviationFormPage.enterAirworthinessCertificateExpiryDate();
        insuranceAviationFormPage.clickSubmitButton();
        Assertions.assertFalse(insuranceAviationFormPage.checkSuccessMessage(), "Сообщение об успехе появилось при заполнении поля c пробелом");
    }

    @Test
    @DisplayName(value = "Проверка заполнения поля 'ФИО эксплуатанта' более 255 символами")
    public void operatorFullNameExceedingLengthTest() {
        String longFullName = "И".repeat(256);
        insuranceAviationFormPage.enterOperatorFullName(longFullName);
        Assertions.assertTrue(insuranceAviationFormPage.checkFieldFullNameError(), "Сообщение об ошибке отсутствует при заполнении поля более 255 символами");
    }

    @ParameterizedTest
    @ValueSource (strings = {"Иванов4", "88888888", "Иванов*", "#$%^"})
    @DisplayName(value = "Проверка заполнения поля 'ФИО эксплуатанта' цифрами и спецсимволами")
    public void operatorFullNameWithInvalidCharactersTest(String invalidValue) {
        insuranceAviationFormPage.enterOperatorFullName(invalidValue);
        Assertions.assertEquals("Строка может содержать только латиницу и кириллицу", insuranceAviationFormPage.displayInputFieldErrors("ФИО эксплуатанта"), "Сообщение об ошибке не соответствует при вводе цифр или спецсимволов");
    }

    @ParameterizedTest
    @ValueSource (strings = {"----------", "          ", "АС45     ", "!@#$%^&***"})
    @DisplayName(value = "Проверка заполнения поля 'Номер сертификата лётной годности' пробелами и спецсимволами")
    public void airworthinessCertificateNumberWithSpecialCharsTest(String invalidValue) {
        insuranceAviationFormPage.enterAircraftRegistrationNumber("SD-36589");
        insuranceAviationFormPage.enterOperatorFullName("Иванов Иван Иванович");
        insuranceAviationFormPage.enterAirworthinessCertificateNumber(invalidValue);
        insuranceAviationFormPage.enterAirworthinessCertificateExpiryDate();
        insuranceAviationFormPage.clickSubmitButton();
        Assertions.assertFalse(insuranceAviationFormPage.checkSuccessMessage(), "Сообщение об успехе появилось при заполнении поля пробелом или спецсимволом");
    }

    @Test
    @DisplayName(value = "Проверка заполнения поля 'Номер сертификата лётной годности' недопустимым количеством символов")
    public void airworthinessCertificateNumberWithInvalidLengthTest() {
        insuranceAviationFormPage.enterAircraftRegistrationNumber("12345678910");
        Assertions.assertEquals("Строка не должна превышать 10 символов", insuranceAviationFormPage.displayInputFieldErrors("Бортовой номер"), "Сообщение об ошибке при вводе недопустимого кол-ва символов не соответствует");
    }

    @Test
    @DisplayName(value = "Проверка заполнения поля 'Номер сертификата лётной годности' латиницей")
    public void airworthinessCertificateNumberWithLatinCharactersTest() {
        insuranceAviationFormPage.enterAircraftRegistrationNumber("WER7894424");
        Assertions.assertFalse(insuranceAviationFormPage.checkSuccessMessage(), "Сообщение об успехе появилось при заполнении поля латиницей");
    }

    @Test
    @DisplayName(value = "Проверка заполнения поля 'Дата окончания действия сертификата лётной годности' датой меньше Даты окончания действия сертификата")
    public void airworthinessCertificateExpiryDateBeforeCurrentDateTest() {
        insuranceAviationFormPage.enterAircraftRegistrationNumber("SD-36589");
        insuranceAviationFormPage.enterOperatorFullName("Иванов Иван Иванович");
        insuranceAviationFormPage.enterAirworthinessCertificateNumber("А454789745");
        insuranceAviationFormPage.enterInvalidAirworthinessCertificateExpiryDate("01.01.2024");
        insuranceAviationFormPage.clickSubmitButton();
        Assertions.assertFalse(insuranceAviationFormPage.checkSuccessMessage(), "Сообщение об успехе появилось при заполнении c датой меньше Даты окончания действия полиса");
    }

    @ParameterizedTest
    @ValueSource(strings = {"ABC", "A.B.C", "AA.BB.DDDD", "FG.AA.GHGFH"})
    @DisplayName(value = "Проверка возможности ввода букв в поле 'Дата окончания действия сертификата лётной годности'")
    public void verifyTextInputInDateFieldsTest(String invalidValue) {
        insuranceAviationFormPage.enterAircraftRegistrationNumber("SD-36589");
        insuranceAviationFormPage.enterOperatorFullName("Иванов Иван Иванович");
        insuranceAviationFormPage.enterAirworthinessCertificateNumber("А454789745");
        insuranceAviationFormPage.enterInvalidAirworthinessCertificateExpiryDate(invalidValue);
        Assertions.assertEquals("ДД.ММ.ГГГГ", insuranceAviationFormPage.getAirworthinessCertificateExpiryDate(), "В поле 'Дата окончания действия сертификата лётной годности' присутствует возможность вводить буквы");
    }

    @ParameterizedTest
    @ValueSource(strings = {"%?@", "@././", "//.//.****"})
    @DisplayName(value = "Проверка возможности ввода спецсимволов в поле 'Дата окончания действия сертификата лётной годности'")
    public void verifySpecialCharacterInputInDateFieldsTest(String invalidValue) {
        insuranceAviationFormPage.enterAircraftRegistrationNumber("SD-36589");
        insuranceAviationFormPage.enterOperatorFullName("Иванов Иван Иванович");
        insuranceAviationFormPage.enterAirworthinessCertificateNumber("А454789745");
        insuranceAviationFormPage.enterInvalidAirworthinessCertificateExpiryDate(invalidValue);
        Assertions.assertEquals("ДД.ММ.ГГГГ", insuranceAviationFormPage.getAirworthinessCertificateExpiryDate(), "В поле 'Дата окончания действия сертификата лётной годности' присутствует возможность вводить спецсимволы");
    }

    @Test
    @DisplayName(value = "Проверка появления сообщений об ошибках без заполнения обязательных полей")
    public void verifyMandatoryFieldsAndContinueButtonStateTest() {
        insuranceAviationFormPage.clickSubmitButton();
        List<WebElement> allErrorFields = insuranceAviationFormPage.getAllEmptyFieldErrorsThirdStep();
        for (WebElement errorField : allErrorFields) {
            Assertions.assertFalse(errorField.getText().isEmpty(),
                    "Сообщение об ошибке валидации не появилось");
        }
    }
}