package pages;

import lombok.Getter;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


@Getter
public class AboutCompanyPage extends BasePage {

    @FindBy(xpath = "//a[@href='http://172.17.1.36/ce7cc27d3a397f9eff87.pdf']")
    private WebElement downloadPdfButtonFirst;

    @FindBy(xpath = "//a[@href='http://172.17.1.36/a9e591a8ce5a1422f1d9.pdf']")
    private WebElement downloadPdfButtonSecond;

    @FindBy(xpath = "//a[@href='http://172.17.1.36/923cd52caf9020897ac1.pdf']")
    private WebElement downloadPdfButtonThird;

    @FindBy(xpath = "//a[@href='http://172.17.1.36/cc84a814f8f9fe5e48f6.pdf']")
    private WebElement downloadPdfButtonFourth;

    public AboutCompanyPage() {
        PageFactory.initElements(driver, this); //инициализируем данный класс
        open("http://172.17.1.36/aboutCompany");

    }
}