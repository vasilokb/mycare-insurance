package epics.epic_6.us_6_1;

import core.BaseTests;
import dictionary.AnnotationForEpic;
import dictionary.AnnotationForTag;
import dictionary.TypeOfTest;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Link;
import io.qameta.allure.Owner;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import io.qameta.allure.TmsLink;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.openqa.selenium.WebElement;
import pages.InsuranceFormPage;

import java.util.List;

import static dictionary.MyCareAnnotation.NEGATIVE;
import static org.junit.jupiter.api.Assertions.assertAll;

@Tag(AnnotationForTag.UI)
@TypeOfTest(NEGATIVE)
@Epic(AnnotationForEpic.EPIC_6)
@Feature(value = "Оформление полиса СМР")
@Story(value = "US-6.1 Создание заявки на страхование строительно-монтажных работ")
@Owner(value = "Сергеева Анастасия")
@Link(value = "MYCR-1935", url = "https://jira.astondevs.ru/browse/MYCR-1935")
@TmsLink(value = "https://testrailaston.testrail.io/index.php?/suites/view/3&group_by=cases:section_id&group_order=asc&display_deleted_cases=0&group_id=6049")
@Severity(SeverityLevel.NORMAL)
@DisplayName("Негативные тесты этапа расчёта полиса СМР")
public class ConstructionAndInstallationInsuranceFirstStepNegativeTests extends BaseTests {

    private InsuranceFormPage formPage;

    @BeforeEach
    public void preconditions() {
        formPage = new InsuranceFormPage();
    }

    @Test
    @DisplayName("Проверка появления сообщений об ошибках при переходе к этапу оформления без заполнения данными этапа расчета")
    public void validConstructionInsuranceFormTest() {
        formPage.clickCheckoutButton();
        List<WebElement> allErrorFields = formPage.getAllEmptyFieldErrorsFirstStep();
        for (WebElement errorField : allErrorFields) {
            Assertions.assertFalse(errorField.getText().isEmpty(),
                    "Сообщение об ошибке валидации не появилось");
        }
    }

    @ParameterizedTest
    @ValueSource(strings = {"aaaaaaaaaaa", "fdfdfdfsdfs", "!@#$%^&*"})
    @DisplayName("Проверка возможности ввода букв и спецсимволов в поля 'Страховая сумма объекта' и 'Площадь помещения'")
    public void invalidCharactersInSumInsuredFieldTest(String invalidValue) {
        formPage.setValidDataForFirstStep("Москва", invalidValue, invalidValue, "Базовый", "раз в 12 месяцев");
        assertAll("Проверка полей на ввод недопустимых символов",
                () -> Assertions.assertEquals("", formPage.getValueSumInsured(), "В поле 'Страховая сумма объекта' присутствует возможность вводить буквы и спецсимволы"),
                () -> Assertions.assertEquals("", formPage.getRoomAreaField(), "В поле 'Площадь помещения' присутствует возможность вводить буквы и спецсимволы")
        );
    }

    @ParameterizedTest
    @ValueSource(strings = {"04555", "0"})
    @DisplayName("Проверка ввода нуля в поле 'Страховая сумма объекта'")
    public void leadingZeroInSumInsuredFieldTest(String invalidValue) {
        formPage.setValidDataForFirstStep("Москва", invalidValue, invalidValue, "Базовый", "раз в 12 месяцев");
        assertAll("Проверка полей на ввод нуля",
                () -> Assertions.assertEquals("Значение не может начинаться с 0", formPage.checkErrorInRoomAreaField(), "В поле 'Площадь помещения' не появилось сообщение 'Значение не может начинаться с 0'"),
                () -> Assertions.assertEquals("Значение не может начинаться с 0", formPage.checkErrorInSumInsuredField(), "В поле 'Страховая сумма объекта' не появилось сообщение 'Значение не может начинаться с 0'")
        );
    }

    @Test
    @DisplayName("Проверка ввода более 13 символов в поле 'Страховая сумма объекта'")
    public void insuranceAmountExceedsTenCharactersTest() {
        formPage.setValidDataForFirstStep("Москва","200", "1000000000000,00", "Базовый", "раз в 12 месяцев");
        formPage.clickCheckoutButton();
        Assertions.assertNotEquals("CheckCircleIcon", formPage.getIconStepOne(), "Переход ко 2 этапу оформления произведен");
    }

    @Test
    @DisplayName("Проверка ввода более 5 символов в поле 'Площадь помещения'")
    public void roomAreaExceedsFiveCharactersTest() {
        formPage.setValidDataForFirstStep("Москва","200000", "10000", "Базовый", "раз в 12 месяцев");
        formPage.clickCheckoutButton();
        Assertions.assertNotEquals("CheckCircleIcon", formPage.getIconStepOne(), "Переход ко 2 этапу оформления произведен");
    }
}