package epics.epic_5.US_5_1;

import dictionary.AnnotationForEpic;
import dictionary.AnnotationForTag;
import core.BaseTests;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Owner;
import io.qameta.allure.Story;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.openqa.selenium.By;
import pages.DMSPage;

@DisplayName("Оформление ДМС с валидными данными")
public class DMSFieldsValidationValidTests extends BaseTests {
    static DMSPage dmsPage;
    @BeforeAll
    public static void preconditions() {
        dmsPage = new DMSPage();
    }

    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_5)
    @Feature( value = "DMS SERVICE")
    @Story(value = "US-5.1 Оформление полиса ДМС физическим лицом")
    @Owner(value = "Сапожников Борис")
    @DisplayName("Оформление ДМС с валидными данными")
    @Test
    public void validDataRegistrationTest(){
        dmsPage.setValidData();
        dmsPage.getSendButton().click();
        Assertions.assertFalse(driver.findElements(By.xpath("//*[contains(.,'Заявка на оформление ДМС подана')]")).isEmpty());
    }
}