package epics.epic_8.US_8_6;

import core.BaseTests;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.AdminPanelPage;

public class CreateAviationContractNegativeTest extends BaseTests {
    private AdminPanelPage adminPanelPage;

    @BeforeEach
    public void precondition() {
        adminPanelPage = new AdminPanelPage();
        performInitialSetup();
    }

    public void performInitialSetup() {
        adminPanelPage.clikOnTravelling()
                .clikOnAviation();
    }

    @Test
    @DisplayName("Проверка плейсхолдеров")
    public void checkPlaceholders(){
        adminPanelPage.checkPlaceholderApplication()
                .checkPlaceholderSorted()
                .checkClient();

    }
    @Test
    @DisplayName("Проверка корректности формата даты")
    public void checkEnd(){
        adminPanelPage.clikOnConsideration()
                .checkDataFormat();
    }

}
