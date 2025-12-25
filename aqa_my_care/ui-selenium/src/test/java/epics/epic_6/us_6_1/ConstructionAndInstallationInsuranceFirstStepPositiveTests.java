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
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import pages.InsuranceFormPage;

import static dictionary.MyCareAnnotation.POSITIVE;

@Tag(AnnotationForTag.UI)
@TypeOfTest(POSITIVE)
@Epic(AnnotationForEpic.EPIC_6)
@Feature(value = "Оформление полиса СМР")
@Story(value = "US-6.1 Создание заявки на страхование строительно-монтажных работ")
@Owner(value = "Белейченко Иван")
@Link(value = "MYCR-1309", url = "https://jira.astondevs.ru/browse/MYCR-1309")
@TmsLink(value = "https://testrailaston.testrail.io/index.php?/suites/view/3&group_by=cases:section_id&group_order=asc&display_deleted_cases=0&group_id=6024")
@Severity(SeverityLevel.NORMAL)
@DisplayName("Позитивные тесты этапа расчёта полиса СМР ")
public class ConstructionAndInstallationInsuranceFirstStepPositiveTests extends BaseTests {

    private InsuranceFormPage formPage = new InsuranceFormPage();

    @Test
    @DisplayName("Проверка заполнения этапа расчёта и успешный переход к этапу оформления полиса СМР")
    public void validConstructionInsuranceFormStepOneTest() {
        formPage.setValidDataForFirstStep("Москва","200", "1500000.00", "Базовый", "раз в 12 месяцев");
        formPage.clickCheckoutButton();
        Assertions.assertEquals("CheckCircleIcon", formPage.getIconStepOne(), "Переход ко 2 этапу оформления не произведен");
    }
}