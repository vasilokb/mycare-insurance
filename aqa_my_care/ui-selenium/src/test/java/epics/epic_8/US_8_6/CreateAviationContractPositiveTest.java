package epics.epic_8.US_8_6;

import core.BaseTests;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.AdminPanelPage;

public class CreateAviationContractPositiveTest extends BaseTests {

    private AdminPanelPage adminPanelPage;

    @BeforeEach
    public void precondition() {
        adminPanelPage = new AdminPanelPage();
        performInitialSetup();
    }

    public void performInitialSetup() {
        adminPanelPage.clikOnTravelling()
        .clikOnAviation()
        .clikOnConsideration();
    }

    @Test
    @DisplayName("Проверка полей 'Данные пользователя'")
    public void checkData() {
        adminPanelPage.checkSurname()
        .checkName()
        .checkPatronymic()
        .checkDateOfBirth();
    }

    @Test
    @DisplayName("Проверка полей 'Паспортные данные'")
    public void checkPassportData() {
        adminPanelPage.checkSeries()
        .checkNumber()
        .checkDateOfIssue()
        .checkIssuedBy();
    }

    @Test
    @DisplayName("Проверка полей 'Адрес регистрации'")
    public void checkRegistrationAddress() {
        adminPanelPage.checkCountry()
        .checkRegion()
        .checkCity()
        .checkStreet()
        .checkHouseNumber()
        .checkBuildingNumber()
        .checkApartmentNumber();
    }

    @Test
    @DisplayName("Проверка полей 'Контактные данные'")
    public void checkContactInformation() {
        adminPanelPage.checkEmail()
        .checkPhoneNumber();
    }

    @Test
    @DisplayName("Проверка полей 'Срок действия полиса'")
    public void checkPolicyValidityPeriod() {
        adminPanelPage.checkValidityPeriod()
        .checkCalculatedCost();
    }

    @Test
    @DisplayName("Проверка модального окна после нажатия кнопки 'Одобрено'")
    public void checkButtonApprove() {
        adminPanelPage.clickOnApproveButton()
                        .checkModalElements(1)
                                .bdIdAssert();
        adminPanelPage.checkIdApprove();
        adminPanelPage.clickCloseButton();
    }

    @Test
    @DisplayName("Проверка кнопки 'К списку заявок'")
    public void checkButtonListApplications(){
        adminPanelPage.clickListApplications()
        .checkButtonFinance();
    }
}
