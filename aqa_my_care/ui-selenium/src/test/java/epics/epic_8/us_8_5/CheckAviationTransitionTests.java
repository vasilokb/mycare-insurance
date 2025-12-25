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
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import pages.InsuranceAviationPage;

import static dictionary.MyCareAnnotation.POSITIVE;

@Tag(AnnotationForTag.UI)
@TypeOfTest(POSITIVE)
@Epic(AnnotationForEpic.EPIC_8)
@Feature(value = "Оформление полиса")
@Story(value = "US-8.5 Оформление полиса по страхованию авиаций")
@Owner(value = "Сергеева Анастасия")
@DisplayName(value = "Проверка перехода на форму - Оформление полиса по страхованию авиации")
@Link(value = "MYCR-1931", url = "https://jira.astondevs.ru/browse/MYCR-1931")
public class CheckAviationTransitionTests extends BaseTests {

    private InsuranceAviationPage insuranceAviationPage = new InsuranceAviationPage();

    @Test
    public void checkTransitionTest() {
        String expectedUrl = "http://172.17.1.36/insurance/aviation/filling";
        insuranceAviationPage.clickButtonExecution();
        Assertions.assertEquals(expectedUrl, insuranceAviationPage.getInsuranceAviationFormUrl(), "URL не соответствует ожидаемому");
    }
}