package epics.epic_5.UI_5;

import core.BaseTestsNew;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.MainPageNew;
import pages.ReviewsPage;

public class ReviewsPageTests extends BaseTestsNew {

    private ReviewsPage reviewsPage;

    @Test
    @DisplayName("Проверка переключения между вкладками отзывов")
    public void testSwitchBetweenTabs() {
        MainPageNew mainPage = new MainPageNew();
        reviewsPage = mainPage.clickToReviewsButton();

        reviewsPage.switchToTab(2);
        reviewsPage.switchToTab(3);
        reviewsPage.switchToTab(2);
        reviewsPage.switchToTab(1);
    }

    @Test
    @DisplayName("Проверка навигации стрелками между вкладками")
    public void testAllNavigationMethods() {
        MainPageNew mainPage = new MainPageNew();
        reviewsPage = mainPage.clickToReviewsButton();

        reviewsPage.switchToTab(2);
        reviewsPage.goToPreviousTab();
        reviewsPage.goToNextTab();
        reviewsPage.goToNextTab();
        reviewsPage.goToPreviousTab();
    }
}

