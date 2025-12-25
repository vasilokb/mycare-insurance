package epics.epic_8.US_8_1;

import static dictionary.MyCareAnnotation.NEGATIVE;
import static org.junit.jupiter.api.Assertions.assertEquals;

import core.BaseTests;
import dictionary.AnnotationForEpic;
import dictionary.AnnotationForTag;
import dictionary.TypeOfTest;
import io.qameta.allure.*;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import pages.InsuranceTravelFormPage;

@Tag(AnnotationForTag.UI)
@TypeOfTest(NEGATIVE)
@Epic(AnnotationForEpic.EPIC_8)
@Feature(value = "Оформление полиса")
@Story(value = "US-8.1 Оформление полиса по страхованию путешествий")
@Owner(value = "Морозова Александра")
@DisplayName(value = "Негативные тесты - Оформление полиса по страхованию путешествий")
@Link(value = "MYCR-2184", url = "https://jira.astondevs.ru/browse/MYCR-2184")

    public class CheckFormTravelNegativeTests extends BaseTests {

    private InsuranceTravelFormPage insuranceTravelFormPage;

    @BeforeEach
    public void precondition() {
        insuranceTravelFormPage = new InsuranceTravelFormPage();
    }

    @ParameterizedTest
    @ValueSource(strings = {"ABC", "A.B.C", "AA.BB.CCCC", "CC.AA.BBBBB"})
    @DisplayName(value = "Проверка возможности ввода букв в поля 'Дата рождения застрахованного', 'Начало поездки' и 'Конец поездки'")
    public void enterLettersInInsuredBirthDateTest(String invalidValue) {
        insuranceTravelFormPage.enterInsuredBirthDate(invalidValue);
        Assertions.assertEquals("ДД.ММ.ГГГГ", insuranceTravelFormPage.getInsuredBirthDate(), "В поле 'Дата рождения застрахованного' можно вводить буквы");
        insuranceTravelFormPage.enterVisitStartDate(invalidValue);
        Assertions.assertEquals("ДД.ММ.ГГГГ", insuranceTravelFormPage.getVisitStartDate(), "В поле 'Начало поездки' можно вводить буквы");
        insuranceTravelFormPage.enterVisitEndDate(invalidValue);
        Assertions.assertEquals("ДД.ММ.ГГГГ", insuranceTravelFormPage.getVisitEndDate(), "В поле 'Конец поездки' можно вводить буквы");
    }

    @ParameterizedTest
    @ValueSource(strings = {"@%!", "/././", "$$.##.&&&&", "^^.**.&|&|&"})
    @DisplayName(value = "Проверка возможности ввода символов в поля 'Дата рождения застрахованного', 'Начало поездки' и 'Конец поездки'")
    public void enterSymbolsInInsuredBirthDateTest(String invalidValue) {
        insuranceTravelFormPage.enterInsuredBirthDate(invalidValue);
        Assertions.assertEquals("ДД.ММ.ГГГГ", insuranceTravelFormPage.getInsuredBirthDate(), "В поле 'Дата рождения застрахованного' можно вводить буквы");
        insuranceTravelFormPage.enterVisitStartDate(invalidValue);
        Assertions.assertEquals("ДД.ММ.ГГГГ", insuranceTravelFormPage.getVisitStartDate(), "В поле 'Начало поездки' можно вводить буквы");
        insuranceTravelFormPage.enterVisitEndDate(invalidValue);
        Assertions.assertEquals("ДД.ММ.ГГГГ", insuranceTravelFormPage.getVisitEndDate(), "В поле 'Конец поездки' можно вводить буквы");
    }

    @Test
    @DisplayName(value = "Проверка появления сообщений об ошибках без заполнения обязательных полей")
    public void verifyErrorMessagesTest() {
        insuranceTravelFormPage.clickButtonSubmitAnApplication();
        String errorMessages = insuranceTravelFormPage.getTextErrorMessages();

        String[] expectedErrors = {
                "Пожалуйста, заполните поле",
                "Пожалуйста, заполните поле",
                "Пожалуйста, заполните поле",
                "Пожалуйста, заполните поле",
                "Пожалуйста, заполните поле"
        };

        String[] actualErrors = errorMessages.split("\n");

        for (int i = 0; i < expectedErrors.length; i++) {
            assertEquals(expectedErrors[i], actualErrors[i], "Ошибка в сообщении об ошибке на позиции " + i);
        }
    }

    @Test
    @DisplayName(value = "Заполнение поля 'Дата рождения застрахованного' некорректной датой")
    public void verifyErrorMessageInInsuredBirthDateTest() {
        insuranceTravelFormPage.fillInvalidValuesInInsuredBirthDate();
        Assertions.assertEquals("Для вашего возраста страхование не предоставляется", insuranceTravelFormPage.getTextErrorMessageInvalidInsuredBirthDate(),
                "Текст сообщения об ошибке для поля 'Дата рождения застрахованного' не соответствует ожидаемому");
    }

    @Test
    @DisplayName(value = "Заполнение поля 'Начало поездки' некорректной датой")
    public void verifyErrorMessageInVisitStartDateTest() {
        insuranceTravelFormPage.fillInvalidValuesInVisitStartDate();
        Assertions.assertEquals("Некорректная дата", insuranceTravelFormPage.getTextErrorMessageInvalidVisitStartDate(),
                "Текст сообщения об ошибке для поля 'Начало поездки' не соответствует ожидаемому");
    }

    @Test
    @DisplayName(value = "Заполнение поля 'Конец поездки' невалидной датой")
    public void verifyErrorMessageInVisitEndDateTest() {
        insuranceTravelFormPage.fillInvalidValuesInVisitEndDate();
        Assertions.assertEquals("Дата окончания поездки не может быть раньше даты начала поездки",
                insuranceTravelFormPage.getTextErrorMessageInvalidVisitEndDate(),
                "Текст сообщения об ошибке для поля 'Конец поездки' не соответствует ожидаемому");
    }
    }

