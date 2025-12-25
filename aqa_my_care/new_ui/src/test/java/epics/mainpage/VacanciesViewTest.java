package epics.mainpage;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.WebDriverRunner;
import constants.Constants;
import core.BaseTest;
import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;


public class VacanciesViewTest extends BaseTest {

  @AfterEach
 public void postConditions() {
     WebDriverRunner.closeWindow();
  }

    @DisplayName("Просмотр вакансий")
    @Test
    public void checkAllVacanciesHavePhoneEmail() {

        open(Constants.BASE_URI + "vacancies");


        List<WebElement> podrobneeButtons = Selenide.webdriver().object().findElements(By.xpath("//button[contains(., 'Подробнее')]"));

        SelenideElement svernut = $x(".//button[contains(., 'Свернуть')]");
        SelenideElement mail = $x(".//a[contains(@href, 'mailto:')]");
        SelenideElement tel = $x(".//p[./strong[contains(text(), 'Телефон: ')]]/a[contains(@href, 'tel:')]");

        for (WebElement button : podrobneeButtons) {
            button.click();

            svernut.shouldBe(visible);
            mail.shouldBe(visible);
            tel.shouldBe(visible);
            svernut.click();

            mail.shouldNotBe(visible);
            tel.shouldNotBe(visible);
            svernut.shouldNotBe(visible);

        }

    }
}


