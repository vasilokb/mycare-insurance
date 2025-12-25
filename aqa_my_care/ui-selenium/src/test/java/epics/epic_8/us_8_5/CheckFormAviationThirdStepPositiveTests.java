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
import pages.InsuranceAviationFormPage;

import static dictionary.MyCareAnnotation.POSITIVE;

@Tag(AnnotationForTag.UI)
@TypeOfTest(POSITIVE)
@Epic(AnnotationForEpic.EPIC_8)
@Feature(value = "Оформление полиса")
@Story(value = "US-8.5 Оформление полиса по страхованию авиаций")
@Owner(value = "Сергеева Анастасия")
@DisplayName(value = "Позитивные тесты третьего шага формы - Оформление полиса по страхованию авиаций")
@Link(value = "MYCR-1932", url = "https://jira.astondevs.ru/browse/MYCR-1932")
public class CheckFormAviationThirdStepPositiveTests extends BaseTests {

    private InsuranceAviationFormPage insuranceAviationFormPage;

    @BeforeEach
    public void precondition() {
        insuranceAviationFormPage = new InsuranceAviationFormPage();
    }

    @Test
    @DisplayName(value = "Проверка заполнения полей валидными данными и получения сообщения об успехе")
    public void verifyCorrectFieldsTest() {
        insuranceAviationFormPage.fillValidInsuranceDatesWithoutExtras();
        insuranceAviationFormPage.clickToStepTwoButton();
        insuranceAviationFormPage.clickGoToStepThreeButton();
        insuranceAviationFormPage.enterAircraftRegistrationNumber("ACR78987");
        insuranceAviationFormPage.enterOperatorFullName("Иванов Иван Иванович");
        insuranceAviationFormPage.enterAirworthinessCertificateNumber("А454789745");
        insuranceAviationFormPage.enterAirworthinessCertificateExpiryDate();
        insuranceAviationFormPage.clickSubmitButton();
        Assertions.assertTrue(insuranceAviationFormPage.checkSuccessMessage(), "Сообщение об успехе не появилось");
    }

    @Test
    @DisplayName(value = "Проверка возможности вернуться на шаг назад")
    public void ReturnToPreviousStepTest() {
        insuranceAviationFormPage.fillValidInsuranceDatesWithoutExtras();
        insuranceAviationFormPage.clickToStepTwoButton();
        insuranceAviationFormPage.clickGoToStepThreeButton();
        insuranceAviationFormPage.clickGoToBackButton();
        Assertions.assertNotEquals("CheckCircleIcon", insuranceAviationFormPage.getIconStepTwo(), "Переход ко 2 этапу оформления не произведен");
    }

    @Test
    @DisplayName(value = "Проверка наличия плейсхолдеров в полях")
    public void verifyPlaceholderPresenceInFieldsTest() {
        insuranceAviationFormPage.fillValidInsuranceDatesWithoutExtras();
        insuranceAviationFormPage.clickToStepTwoButton();
        insuranceAviationFormPage.clickGoToStepThreeButton();
        Assertions.assertAll("Проверка полей на наличие плейсхолдеров",
                () -> Assertions.assertNotNull(insuranceAviationFormPage.getPlaceholderForThirdStep("Бортовой номер"), "Поле 'Бортовой номер' не содержит плейсхолдер"),
                () -> Assertions.assertNotNull(insuranceAviationFormPage.getPlaceholderForThirdStep("ФИО эксплуатанта"), "Поле 'ФИО эксплуатанта' не содержит плейсхолдер"),
                () -> Assertions.assertNotNull(insuranceAviationFormPage.getPlaceholderForThirdStep("Номер сертификата летной годности"), "Поле 'Номер сертификата летной годности' не содержит плейсхолдер"),
                () -> Assertions.assertNotNull(insuranceAviationFormPage.getPlaceholderForThirdStep("Дата окончания действия сертификата летной годности"), "Поле 'Дата окончания действия сертификата летной годности' не содержит плейсхолдер")
        );
    }

    @Test
    @DisplayName(value = "Проверка полей на отсутствие значений перед заполнением формы")
    public void checkAmountSelectionFieldsAreEmptyTest() {
        Assertions.assertAll("Проверка полей на отсутствие значений",
                () -> Assertions.assertTrue(insuranceAviationFormPage.checkAmountSelectionFieldsForThirdStep("Бортовой номер"), "Поле Бортовой номер' не пустое"),
                () -> Assertions.assertTrue(insuranceAviationFormPage.checkAmountSelectionFieldsForThirdStep("ФИО эксплуатанта"), "Поле 'ФИО эксплуатанта' не пустое"),
                () -> Assertions.assertTrue(insuranceAviationFormPage.checkAmountSelectionFieldsForThirdStep("Номер сертификата летной годности"), "Поле 'Номер сертификата летной годности' не пустое"),
                () -> Assertions.assertTrue(insuranceAviationFormPage.checkAmountSelectionFieldsForThirdStep("Дата окончания действия сертификата летной годности"), "Поле 'Дата окончания действия сертификата летной годности' не пустое")
        );
    }
}