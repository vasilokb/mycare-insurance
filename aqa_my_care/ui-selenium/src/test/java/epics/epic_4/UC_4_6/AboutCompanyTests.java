package epics.epic_4.UC_4_6;

import dictionary.AnnotationForEpic;
import dictionary.AnnotationForTag;
import core.BaseTests;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Owner;
import io.qameta.allure.Story;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.TestMethodOrder;
import pages.AboutCompanyPage;
import java.util.ArrayList;
import java.util.List;

@DisplayName("Тестирование скачивания пдф")
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class AboutCompanyTests extends BaseTests {

    private static AboutCompanyPage aboutCompanyPage;

    @BeforeAll
    public static void preconditions() {
        aboutCompanyPage = new AboutCompanyPage();
    }

    @AfterAll
    public static void tearDown() {
        driver.close();
        driver.quit();
    }

    @AfterEach
    public void returnToStart() {
        List<String> tabs = new ArrayList<>(driver.getWindowHandles());

        driver.close();
        driver.switchTo().window(tabs.get(0));
    }

    @Epic(AnnotationForEpic.EPIC_4)
    @Tag(AnnotationForTag.UI)
    @Feature(value = "Главная страница")
    @Story(value = "US-4.6 Просмотр страницы О компании")
    @Owner(value = "Морозов Илья")
    @DisplayName("Тестирование скачивания пдф")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void downloadPdfTestOneTest() {
        aboutCompanyPage.getDownloadPdfButtonFirst().click();
        List<String> tabs = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabs.get(1));
        Assertions.assertEquals("http://172.17.1.36/ce7cc27d3a397f9eff87.pdf", driver.getCurrentUrl());
    }

    @Epic(AnnotationForEpic.EPIC_4)
    @Tag(AnnotationForTag.UI)
    @Feature(value = "Главная страница")
    @Story(value = "US-4.6 Просмотр страницы О компании")
    @Owner(value = "Морозов Илья")
    @DisplayName("Тестирование скачивания пдф")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void downloadPdfTestTwoTest() {
        aboutCompanyPage.getDownloadPdfButtonSecond().click();
        List<String> tabs = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabs.get(1));
        Assertions.assertEquals("http://172.17.1.36/a9e591a8ce5a1422f1d9.pdf", driver.getCurrentUrl());
    }

    @Epic(AnnotationForEpic.EPIC_4)
    @Tag(AnnotationForTag.UI)
    @Feature(value = "Главная страница")
    @Story(value = "US-4.6 Просмотр страницы О компании")
    @Owner(value = "Морозов Илья")
    @DisplayName("Тестирование скачивания пдф")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void downloadPdfTestThreeTest() {
        aboutCompanyPage.getDownloadPdfButtonThird().click();
        List<String> tabs = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabs.get(1));
        Assertions.assertEquals("http://172.17.1.36/923cd52caf9020897ac1.pdf", driver.getCurrentUrl(), "документ Базовый стандарт не скачен");
    }

    @Epic(AnnotationForEpic.EPIC_4)
    @Tag(AnnotationForTag.UI)
    @Feature(value = "Главная страница")
    @Story(value = "US-4.6 Просмотр страницы О компании")
    @Owner(value = "Морозов Илья")
    @DisplayName("Тестирование скачивания пдф")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void downloadPdfTestFourTest() {
        aboutCompanyPage.getDownloadPdfButtonFourth().click();
        List<String> tabs = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabs.get(1));
        Assertions.assertEquals("http://172.17.1.36/cc84a814f8f9fe5e48f6.pdf", driver.getCurrentUrl(), "документ Политика организации в отношении обработки персональных данных -  не скачен");
    }
}