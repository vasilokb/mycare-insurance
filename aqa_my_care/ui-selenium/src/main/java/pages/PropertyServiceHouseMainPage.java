package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import java.util.List;

public class PropertyServiceHouseMainPage extends BasePage {

    // Constants
    public static final String advertisingBlockPath = "/*[contains(@class, 'css-edkgrn')]";
    public static final List<String> advertisingBlockTexts = List.of(
            "Лучшее вложение для вас",
            "Легко оформить",
            "Оптимальная защита",
            "На все случаи жизни"
    );

    public static final String submitButtonPath = "//a[contains(text(), 'Оформить')]";
    public static final String registrationLinkPath = "//p[contains(text(), 'Регистрация в личном кабинете')]";
    public static final String infoButtonsPath = "//button[@role='tab']";
    public static final List<String> expectedInfoButtonTexts = List.of(
            "ИНФОРМАЦИЯ",
            "УСЛОВИЯ",
            "ЧАСТЫЕ ВОПРОСЫ"
    );

    public static final String selectedInfoButtonPath = "//button[@aria-selected='true']";
    public static final String insuranceCasesPath = "//div[contains(@class, 'PbzTXHW1')]/h6/ul/li";
    public static final List<String> insuranceCasesTexts = List.of(
            "Пожар, (включая поджог или удар молнией);",
            "Взрыв газа;",
            "Затопление водой или жидкостью из водопроводных, канализационных, отопительных систем и систем пожаротушения;",
            "Стихийные бедствия;",
            "Кража со взломом (противоправные действия третьих лиц);"
    );

    public static final String insuranceExceptionsCasesPath = "//div[contains(@class, 'dKaC5Rxx')]/h6/ul/li";
    public static final List<String> insuranceExceptionsCasesTexts = List.of(
            "Жилье, расположенное за пределами Российской Федерации.",
            "Деревянные бараки с отдельно расположенным туалетом и строения барачного типа.",
            "Имущество, на которое наложен арест, взыскания и другие ограничения.",
            "Легковоспламеняющиеся и взрывчатые вещества.",
            "Домашние и сельскохозяйственные животные.",
            "Предметы ежедневного обихода: лекарства, косметика, бытовая химия, прочие расходные материалы.",
            "Продукты питания."
    );

    public static final String infoInsurancePath = "//h4[contains(text(), 'Как оформить полис')]";
    public static final String infoInsuranceTexts = "Как оформить полис";
    public static final String conditionsButtonPath = "//button[contains(text(), 'Условия')]";
    public static final String conditionsCasesPath = "//div[@class='MuiBox-root css-0']/ul/li//span";
    public static final List<String> conditionsCasesTexts = List.of(
            "1. Выполнить расчет стоимости страхового полиса и покрытия, заполнив информацию о доме и выбрав программу страхования.",
            "2. Заполнить свои личные данные и отправить заявку на страхование дома.",
            "3. После подтверждения данных менеджером договор страхования будет отправлен на e-mail, " +
                    "указанный Вами при оформлении договора, для ознакомления и оплаты."
    );

    public static final String infoConditionsPath = "//div[contains(@class, 'jUrrCk8D')]//h6";
    public static final List<String> infoConditionsTexts = List.of(
            "Лимит возмещения:",
            "До 5 000 000 ₽",
            "Оформление полиса:",
            "5 минут",
            "Минимальный период страхования:",
            "1 день"
    );

    public static final String frequentQuestionsButtonPath = "//button[contains(text(), 'Частые вопросы')]";
    public static final String frequentQuestionsPath = "//div[@class='nlxDcwyp']//div//div//h6";
    public static final List<String> frequentQuestionsTexts = List.of(
            "Как определяется размер ущерба?",
            "Что такое страховая сумма? Разве полис не покроет всю стоимость ремонта?",
            "Что включают в себя восстановительные расходы?",
            "Что делать при наступлении страхового случая?"
    );

    public static final String questionPath = "//div[@id='panel1-header']";
    public static final String answerToQuestionPath = "//p[contains(text(), 'Размер ущерба')]";
    public static final String answerToQuestionText = "Размер ущерба определяется в соответствии с условиями договора страхования (полиса) " +
            "при этом стоимость работ и материалов рассчитывается исходя из среднерыночных цен на работы и материалы.";

    public static final String corporateClientsButtonPath = "//button[contains(text(), 'Корпоративным клиентам')]";
    public static final String corporateClientsPageButtonsPath = "//button[contains(@class, 'FDp5TytX')]";
    public static final List<String> corporateClientsButtonsTexts = List.of(
            "Финансы",
            "Здоровье",
            "Риски",
            "Недвижимость",
            "Авиация"
    );

    public static final String financeButtonPath = "//button[contains(text(), 'Финансы')]";
    public static final String serviceListPath = "//button[contains(text(), 'Финансы')]//ul//li//a//p";
    public static final List<String> serviceListTexts = List.of(
            "Страхование кредитов",
            "Финансовые риски"
    );

    public static final String insuranceButtonPath = "//a[contains(text(), 'Оформить')]";
    public static final String registrationPageLinkPath = "//p[contains(text(), 'Регистрация в личном кабинете*')]";
    public static final String registrationPageLink = "http://172.17.1.61/auth";
    public static final String insuranceHousePageLink = "http://172.17.1.61/insurance/house";
    public static final String insuranceHouseIssuancePageLink ="http://172.17.1.61/insurance/house/filling";

    // Methods
    public PropertyServiceHouseMainPage() {
        PageFactory.initElements(driver, this);
        open(insuranceHousePageLink);
    }

    public List<WebElement> getAdvertisingBlock() {
        return driver.findElements(By.xpath(advertisingBlockPath));
    }

    public WebElement getSubmitButton() {
        return driver.findElement(By.xpath(submitButtonPath));
    }

    public WebElement getRegistrationLink() {
        return driver.findElement(By.xpath(registrationLinkPath));
    }

    public List<WebElement> getInfoButtons() {
        return driver.findElements(By.xpath(infoButtonsPath));
    }

    public WebElement getSelectedInfoButton() {
        return driver.findElement(By.xpath(selectedInfoButtonPath));
    }

    public List<WebElement> getInsuranceCases() {
        return driver.findElements(By.xpath(insuranceCasesPath));
    }

    public List<WebElement> getExceptionsInsuranceCases() {
        return driver.findElements(By.xpath(insuranceExceptionsCasesPath));
    }

    public WebElement getInfoInsuranceButton() {
        return driver.findElement(By.xpath(infoInsurancePath));
    }

    public WebElement getConditionsButton() {
        return driver.findElement(By.xpath(conditionsButtonPath));
    }

    public List<WebElement> getConditionsCases() {
        return driver.findElements(By.xpath(conditionsCasesPath));
    }

    public List<WebElement> getInfoConditions() {
        return driver.findElements(By.xpath(infoConditionsPath));
    }

    public WebElement getFrequentQuestionsButton() {
        return driver.findElement(By.xpath(frequentQuestionsButtonPath));
    }

    public List<WebElement> getFrequentQuestions() {
        return driver.findElements(By.xpath(frequentQuestionsPath));
    }

    public WebElement getQuestion() {
        return driver.findElement(By.xpath(questionPath));
    }

    public WebElement getAnswerToQuestion() {
        return driver.findElement(By.xpath(answerToQuestionPath));
    }

    public WebElement getCorporateClientsButton() {
        return driver.findElement(By.xpath(corporateClientsButtonPath));
    }

    public List<WebElement> getCorporateClientsPageButtons() {
        return driver.findElements(By.xpath(corporateClientsPageButtonsPath));
    }

    public WebElement getFinanceButton() {
        return driver.findElement(By.xpath(financeButtonPath));
    }

    public List<WebElement> getServiceList() {
        return driver.findElements(By.xpath(serviceListPath));
    }

    public WebElement getRegistrationPageLink() {
        return driver.findElement(By.xpath(registrationPageLinkPath));
    }

    public WebElement getInsuranceButton() {
        return driver.findElement(By.xpath(insuranceButtonPath));
    }

    public void back() {
        driver.navigate().back();
    }
}

