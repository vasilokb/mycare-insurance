package epics.epic_6.us_6_0_0;

import core.BaseTests;
import dictionary.AnnotationForEpic;
import dictionary.AnnotationForTag;
import dictionary.MyCareAnnotation;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Link;
import io.qameta.allure.Owner;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import pages.InsuranceCommerceHomePage;

import java.util.List;

public class CheckInsuranceCommerceHomePageTermsTests extends BaseTests {

    private  InsuranceCommerceHomePage homePage = new InsuranceCommerceHomePage();

    private  List<String> infoList = List.of("Страхование дома в «MyCare» позволит защитить отделку, домашнее имущество в квартире на случай пожара, затопления, кражи со взломом, " + "воздействия стихийных бедствий. " +
                    "Вы можете оформить полис страхования квартиры онлайн всего за несколько минут.\n" + "Вы можете оформить полис страхования коммерческой недвижимости онлайн всего за несколько минут.\n"+
                    "Для страхования коммерческой недвижимости Вашей компании достаточно:\n" + "1. Выполнить расчет стоимости страхового полиса и покрытия, заполнив информацию о недвижимости и выбрав покрываемые риски.\n"+
                    "2. Заполнить свои данные и отправить заявку на страхование имущества.\n" + "3. После подтверждения данных менеджером договор страхования будет отправлен на e-mail, указанный Вами при оформлении договора, для ознакомления и оплаты.\n"+
                    "Сумма страховой защиты:\n" + "от 20 000 ₽ до 500 000 000 ₽\n" + "Срок страхования:\n" + "от 1 месяца до года" );

    @Tag(MyCareAnnotation.POSITIVE)
    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_6)
    @Feature(value = "PROPERTY SERVICE")
    @Severity(SeverityLevel.NORMAL)
    @Owner(value = "Коченок Сергей")
    @Story(value = "US-6.0.0 Стартовая страница для оформления страхования коммерческой недвижимости юридических лиц")
    @DisplayName("Проверка содержания вкладки 'Условия'")
    @Link(value = "MYCR-1983", url = "https://jira.astondevs.ru/browse/MYCR-1983")
    @Test
    public void checkTermsTest() {
        homePage.clickTabPositions(1);
        Assertions.assertEquals(infoList, homePage.getTitle(), "Текст не идентичен");
    }
}
