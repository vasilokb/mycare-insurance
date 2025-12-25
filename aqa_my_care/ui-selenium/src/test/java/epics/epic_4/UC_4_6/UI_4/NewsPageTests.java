package epics.epic_4.UC_4_6.UI_4;

import core.BaseTestsNew;
import org.junit.jupiter.api.Test;
import pages.MainPageNew;
import pages.NewsPage;
import org.openqa.selenium.By;
import utils.DriverSingleton;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class NewsPageTests extends BaseTestsNew {

    @Test
    public void testNewsOpenAndClose() {
        MainPageNew mainPage = new MainPageNew();

        NewsPage newsPage = mainPage.clickNewsButton();
        newsPage.verifyNewsPageOpened();
        assertTrue(newsPage.getCurrentUrl().contains("/news"),
                "URL должен содержать '/news'. Актуальный URL: " + newsPage.getCurrentUrl());
        MainPageNew mainPageAfterReturn = newsPage.clickBackButton();
        String currentUrl = DriverSingleton.getDriver().getCurrentUrl();
        assertTrue(currentUrl.equals("http://172.17.1.36/") ||
                        currentUrl.equals("http://172.17.1.36"),
                "Не удалось вернуться на главную страницу. Текущий URL: " + currentUrl);
    }
}