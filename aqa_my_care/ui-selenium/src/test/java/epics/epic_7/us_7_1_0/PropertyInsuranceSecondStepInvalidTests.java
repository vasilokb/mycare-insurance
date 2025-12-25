package epics.epic_7.us_7_1_0;

import core.BaseTests;
import dictionary.TypeOfTest;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Link;
import io.qameta.allure.Owner;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import pages.PropertyInsurancePage;
import static io.qameta.allure.Allure.step;
import static dictionary.MyCareAnnotation.NEGATIVE;

@TypeOfTest(NEGATIVE)
@Severity(SeverityLevel.NORMAL)
@Epic(value = "UI")
@Feature(value = "PROPERTY SERVICE")
@Story(value = "US-7.1.0")
@Owner(value = "Фигурина Наташа")
@Link(value = "MYCR-1748", url = "https://jira.astondevs.ru/browse/MYCR-1748")
public class PropertyInsuranceSecondStepInvalidTests extends BaseTests {

    private static PropertyInsurancePage propertyInsurancePage;

    @BeforeAll

        public static void setUp() {
            // Обеспечьте правильную инициализацию драйвера, если это необходимо
            propertyInsurancePage = new PropertyInsurancePage();
        propertyInsurancePage.setCalculatorValidData();
        propertyInsurancePage.getSubmitButton().click();
    }

    @Description("Проверка отправки заявки с пустыми полями на этапе РАСЧЕТ")
    @Test
    public void checkEmptyFieldsSecondStepsTest() {
        propertyInsurancePage.getButtonSend().click();
        step("Проверка на отправку заявки с пустыми полями", () -> {
            Assertions.assertTrue(!propertyInsurancePage.getMessageError().isEmpty(), "Сообщение об ошибке 'Необходимо заполнить форму' не отображается");
        });
    }

    @Description("Проверка валидации поля ИМЯ")
    @ParameterizedTest
    @ValueSource(strings = {"fghj", "1", "-5fgh", "На--таша", "П"})
    public void checkFieldFirstNameInvalidValueTest(String firstNameValue) {
        propertyInsurancePage.setFieldValue(propertyInsurancePage.getFirstName(), firstNameValue);

        step("Проверка валидации поля ИМЯ", () -> {
            Assertions.assertTrue(!propertyInsurancePage.getMessageErrorForValidate().isEmpty(), "Отсутствует валидация по полю ИМЯ");
        });
    }

    @Description("Проверка валидации поля ФАМИЛИЯ")
    @ParameterizedTest
    @ValueSource(strings = {"333", "ppppз", "-5jlopen", "Фи--гурина", "ЕE"})
    public void checkSecondNameInvalidValueTest(String secondNameValue) {
        propertyInsurancePage.setFieldValue(propertyInsurancePage.getLastName(), secondNameValue);

        step("Проверка валидации поля ФАМИЛИЯ", () -> {
            Assertions.assertTrue(!propertyInsurancePage.getMessageErrorForValidate().isEmpty(), "Отсутствует валидация по полю ФАМИЛИЯ");
        });
    }

    @Description("Проверка валидации поля ОТЧЕСТВО")
    @ParameterizedTest
    @ValueSource(strings = {"333", "pppp", "-5jlopen", "Фи--гурина", "ЕE"})
    public void checkMiddleNameInvalidValueTest(String middleNameValue) {
        propertyInsurancePage.setFieldValue(propertyInsurancePage.getMiddleName(), middleNameValue);

        step("Проверка валидации поля ОТЧЕСТВО", () -> {
            Assertions.assertTrue(!propertyInsurancePage.getMessageErrorForValidate().isEmpty(), "Отсутствует валидация по полю ОТЧЕСТВО");
        });
    }

    @Description("Проверка валидации поля СЕРИЯ ПАСПОРТА")
    @ParameterizedTest
    @ValueSource(strings = {"3", "33", "-55", "666", "455У", "455R"})
    public void checkSeriesPassportInvalidValueTest(String seriesPassportValue) {
        propertyInsurancePage.setFieldValue(propertyInsurancePage.getSeriesPassport(), seriesPassportValue);

        step("Проверка валидации поля СЕРИЯ ПАСПОРТА", () -> {
            Assertions.assertTrue(!propertyInsurancePage.getMessageErrorForValidate().isEmpty(), "Отсутствует валидация по полю СЕРИЯ ПАСПОРТА");
        });
    }

    @Description("Проверка валидации поля НОМЕР ПАСПОРТА")
    @ParameterizedTest
    @ValueSource(strings = {"1", "22", "-333", "4444", "55555", "12345R","12345б", "12345!"})
    public void checkNumberPassportInvalidValueTest(String numberPassportValue) {
        propertyInsurancePage.setFieldValue(propertyInsurancePage.getNumberPassport(), numberPassportValue);

        step("Проверка валидации поля НОМЕР ПАСПОРТА", () -> {
            Assertions.assertTrue(!propertyInsurancePage.getMessageErrorForValidate().isEmpty(), "Отсутствует валидация по полю НОМЕР ПАСПОРТА");
        });
    }

    @Description("Проверка валидации поля КЕМ ВЫДАН")
    @ParameterizedTest
    @ValueSource(strings = {"rR", "МИ-М ЛО1", "МИ-", "МосковскийМосковскийМосковскийМосковскийМосковскийМосковскийМосковскийМосковскийМосковскийМосковскийМосковскийМосковский"})
    public void checkNameFacilityIssuedInvalidValueTest(String nameFacilityIssuedValue) {
        propertyInsurancePage.setFieldValue(propertyInsurancePage.getNameFacilityIssued(), nameFacilityIssuedValue);

        step("Проверка валидации поля КЕМ ВЫДАН", () -> {
            Assertions.assertTrue(!propertyInsurancePage.getMessageErrorForValidate().isEmpty(), "Отсутствует валидация по полю КЕМ ВЫДАН");
        });
    }

    @Description("Проверка валидации поля EMAIL")
    @ParameterizedTest
    @ValueSource(strings = {"R", "tyu@mail,ru", "@mail.ru", "иванов@mail.ru"})
    public void checkEmailInvalidValueTest(String emailIssuedValue) {
        propertyInsurancePage.setFieldValue(propertyInsurancePage.getEmail(), emailIssuedValue);

        step("Проверка валидации поля EMAIL", () -> {
            Assertions.assertTrue(!propertyInsurancePage.getMessageErrorForValidate().isEmpty(), "Отсутствует валидация по полю EMAIL");
        });
    }
}
