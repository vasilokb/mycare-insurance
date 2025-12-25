package epics.epic_6.us_6_0_0;

import core.BaseTests;
import pages.InsuranceCommerceHomePage;
import dictionary.AnnotationForEpic;
import dictionary.AnnotationForTag;
import dictionary.MyCareAnnotation;
import io.qameta.allure.Epic;
import io.qameta.allure.Owner;
import io.qameta.allure.Severity;
import io.qameta.allure.Feature;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import io.qameta.allure.Link;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.util.List;

@DisplayName("Проверка основной информации на стартовой странице страхования для оформления страхования коммерческой недвижимости юридических лиц")
public class CheckInsuranceCommerceHomePageInfoTests extends BaseTests {

    private  InsuranceCommerceHomePage homePage = new InsuranceCommerceHomePage();

    private  List<String> infoList = List.of("Что можно страховать?\n" + "Здания, отделку, коммуникации (сети,инженерное оборудование)\n" +
            "Различные видыстанков, машин, оборудования\n" + "Компьютеры и оргтехнику\n" + "Мебель\n" + "Различные виды товарно-материальных ценностей(включая сырье и готовую продукцию)\n" + "Землю и благоустройство\n" +
            "От чего может быть застраховано имущество?\n" + "Огонь,пожар,удар молнии,взрыва газа, употребляемого для бытовых и промышленных нужд\n" + "Опасных природных явлений (наводнение, землетрясение, оползень, ураган и др. стихийные опасности)\n" +
            "Прорыв труб\n" + "Наезд автомобилей\n" + "Падение деревьев, опор, линий электропередач и др. объектов, включая падение летательных аппаратов\n" + "Бой стекол, зеркал и витрин\n" + "Террористические акты, диверсии");

    @Tag(MyCareAnnotation.POSITIVE)
    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_6)
    @Feature(value = "PROPERTY SERVICE")
    @Severity(SeverityLevel.NORMAL)
    @Owner(value = "Коченок Сергей")
    @Story(value = "US-6.0.0 Стартовая страница для оформления страхования коммерческой недвижимости юридических лиц")
    @DisplayName("Проверка содержания вкладки 'Информация'")
    @Link(value = "MYCR-1983", url = "https://jira.astondevs.ru/browse/MYCR-1983")
    @Test
    public void checkInfoTest() {
        homePage.clickTabPositions(0);
        Assertions.assertEquals(infoList, homePage.getInfo(), "Текст не идентичен");
    }
}